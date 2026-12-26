import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.border.MatteBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.ByteArrayOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintStream;
import java.text.SimpleDateFormat;
import java.util.Date;

// Refined Swing interface for the Restaurant Order Management System (Creativity Extension)
public class RestaurantGUI extends JFrame {
    private RestaurantSystem system;

    private JTabbedPane tabbedPane;
    private DefaultTableModel activeModel;
    private DefaultTableModel queueModel;
    private DefaultTableModel historyModel;
    private JTable activeTable;

    // Order form fields
    private JTextField idField;
    private JTextField customerField;
    private JSpinner tableSpinner;
    private JSpinner itemSpinner;
    private JTextField searchField;

    // Header summary & bottom status
    private JLabel kitchenLoadLabel;
    private JLabel statusLabel;
    private int nextOrderId = 501;

    // Warm Espresso & Ivory Restaurant Theme
    private final Color HEADER_BG = new Color(36, 41, 47);
    private final Color BG_MAIN = new Color(245, 243, 239);
    private final Color BG_PANEL = Color.WHITE;
    private final Color ROW_ALT = new Color(250, 249, 247);
    private final Color BORDER_COLOR = new Color(218, 214, 206);
    private final Color TEXT_DARK = new Color(36, 41, 47);
    private final Color TEXT_MUTED = new Color(110, 118, 129);
    private final Color ACCENT_PRIMARY = new Color(45, 85, 125);
    private final Color ACCENT_WARM = new Color(180, 83, 9);
    private final Color ACCENT_DANGER = new Color(185, 28, 28);

    public RestaurantGUI() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}

        system = new RestaurantSystem();
        setupWindow();
        loadInitialOrders();
        refreshTables();
    }

    private void setupWindow() {
        setTitle("Restaurant Order Manager — CENG 201");
        setSize(1080, 650);
        setMinimumSize(new Dimension(920, 560));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG_MAIN);

        // ==================== TOP BAR ====================
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(HEADER_BG);
        topBar.setBorder(new EmptyBorder(14, 22, 14, 22));

        JPanel brandBox = new JPanel(new GridLayout(2, 1, 0, 2));
        brandBox.setOpaque(false);

        JLabel appTitle = new JLabel("Restaurant Order Manager");
        appTitle.setFont(new Font("Segoe UI", Font.BOLD, 19));
        appTitle.setForeground(Color.WHITE);

        JLabel subTitle = new JLabel("CENG 201  •  Linked List, FIFO Queue, LIFO Stack & Merge Sort");
        subTitle.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subTitle.setForeground(new Color(176, 184, 196));

        brandBox.add(appTitle);
        brandBox.add(subTitle);

        JPanel topRight = new JPanel(new FlowLayout(FlowLayout.RIGHT, 14, 4));
        topRight.setOpaque(false);

        kitchenLoadLabel = new JLabel("Kitchen Load: 0 items");
        kitchenLoadLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        kitchenLoadLabel.setForeground(new Color(253, 230, 138));

        JButton exportBtn = createFlatButton("Export Summary (.txt)", new Color(64, 72, 82), Color.WHITE);
        exportBtn.addActionListener(e -> exportSummaryToFile());

        topRight.add(kitchenLoadLabel);
        topRight.add(exportBtn);

        topBar.add(brandBox, BorderLayout.WEST);
        topBar.add(topRight, BorderLayout.EAST);
        add(topBar, BorderLayout.NORTH);

        // ==================== MAIN CONTENT ====================
        JPanel mainContent = new JPanel(new BorderLayout(16, 0));
        mainContent.setBackground(BG_MAIN);
        mainContent.setBorder(new EmptyBorder(16, 18, 12, 18));

        mainContent.add(buildLeftOrderForm(), BorderLayout.WEST);
        mainContent.add(buildRightTabs(), BorderLayout.CENTER);
        add(mainContent, BorderLayout.CENTER);

        // ==================== STATUS BAR ====================
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBackground(BG_PANEL);
        statusBar.setBorder(BorderFactory.createCompoundBorder(
                new MatteBorder(1, 0, 0, 0, BORDER_COLOR),
                new EmptyBorder(7, 18, 7, 18)
        ));
        statusLabel = new JLabel("Ready.");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        statusLabel.setForeground(TEXT_MUTED);
        statusBar.add(statusLabel, BorderLayout.WEST);
        add(statusBar, BorderLayout.SOUTH);

        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel buildLeftOrderForm() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setPreferredSize(new Dimension(260, 0));
        panel.setBackground(BG_PANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(BORDER_COLOR),
                new EmptyBorder(20, 18, 20, 18)
        ));

        JLabel heading = new JLabel("New Order");
        heading.setFont(new Font("Segoe UI", Font.BOLD, 16));
        heading.setForeground(TEXT_DARK);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel sub = new JLabel("Creates active order & kitchen request");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        sub.setForeground(TEXT_MUTED);
        sub.setAlignmentX(Component.LEFT_ALIGNMENT);

        idField = new JTextField(String.valueOf(nextOrderId));
        customerField = new JTextField();
        tableSpinner = new JSpinner(new SpinnerNumberModel(1, 1, 50, 1));
        itemSpinner = new JSpinner(new SpinnerNumberModel(2, 1, 20, 1));

        JButton addButton = createFlatButton("Create Order", ACCENT_PRIMARY, Color.WHITE);
        addButton.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        addButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        addButton.addActionListener(e -> addNewOrder());

        panel.add(heading);
        panel.add(Box.createVerticalStrut(3));
        panel.add(sub);
        panel.add(Box.createVerticalStrut(18));

        panel.add(createFieldBlock("Order ID", idField));
        panel.add(Box.createVerticalStrut(12));
        panel.add(createFieldBlock("Customer Name", customerField));
        panel.add(Box.createVerticalStrut(12));
        panel.add(createFieldBlock("Table Number", tableSpinner));
        panel.add(Box.createVerticalStrut(12));
        panel.add(createFieldBlock("Item Count", itemSpinner));
        panel.add(Box.createVerticalStrut(22));
        panel.add(addButton);
        panel.add(Box.createVerticalGlue());

        return panel;
    }

    private JPanel createFieldBlock(String labelText, JComponent field) {
        JPanel block = new JPanel(new BorderLayout(0, 5));
        block.setBackground(BG_PANEL);
        block.setMaximumSize(new Dimension(Integer.MAX_VALUE, 54));
        block.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel lbl = new JLabel(labelText);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(TEXT_DARK);

        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setPreferredSize(new Dimension(0, 30));

        block.add(lbl, BorderLayout.NORTH);
        block.add(field, BorderLayout.CENTER);
        return block;
    }

    private JTabbedPane buildRightTabs() {
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 13));

        // 1. Active Orders Tab (Linked List + Merge Sort)
        JPanel activeTab = new JPanel(new BorderLayout(0, 12));
        activeTab.setBackground(BG_PANEL);
        activeTab.setBorder(new EmptyBorder(14, 14, 14, 14));

        JPanel activeToolbar = new JPanel(new BorderLayout(8, 0));
        activeToolbar.setBackground(BG_PANEL);

        JPanel searchBox = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        searchBox.setBackground(BG_PANEL);
        searchField = new JTextField(8);
        searchField.setPreferredSize(new Dimension(85, 30));
        JButton findBtn = createFlatButton("Search ID", new Color(235, 237, 240), TEXT_DARK);
        findBtn.addActionListener(e -> searchOrder());
        searchBox.add(new JLabel("Find Order:"));
        searchBox.add(searchField);
        searchBox.add(findBtn);

        JPanel activeActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        activeActions.setBackground(BG_PANEL);
        JButton sortBtn = createFlatButton("Sort by Waiting Time (Merge Sort)", ACCENT_PRIMARY, Color.WHITE);
        JButton cancelBtn = createFlatButton("Cancel Selected", ACCENT_DANGER, Color.WHITE);
        sortBtn.addActionListener(e -> sortActiveOrders());
        cancelBtn.addActionListener(e -> cancelSelectedOrder());
        activeActions.add(sortBtn);
        activeActions.add(cancelBtn);

        activeToolbar.add(searchBox, BorderLayout.WEST);
        activeToolbar.add(activeActions, BorderLayout.EAST);

        activeModel = new DefaultTableModel(
                new String[]{"Order ID", "Customer Name", "Table", "Items", "Order Time", "Waiting"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        activeTable = createStyledTable(activeModel);
        activeTab.add(activeToolbar, BorderLayout.NORTH);
        activeTab.add(new JScrollPane(activeTable), BorderLayout.CENTER);

        // 2. Kitchen Queue Tab (FIFO)
        JPanel queueTab = new JPanel(new BorderLayout(0, 12));
        queueTab.setBackground(BG_PANEL);
        queueTab.setBorder(new EmptyBorder(14, 14, 14, 14));

        JPanel queueToolbar = new JPanel(new BorderLayout());
        queueToolbar.setBackground(BG_PANEL);
        JLabel queueNote = new JLabel("Kitchen processes orders strictly in First-In, First-Out (FIFO) order.");
        queueNote.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        queueNote.setForeground(TEXT_MUTED);

        JButton processBtn = createFlatButton("Prepare Next Order (FIFO)", ACCENT_WARM, Color.WHITE);
        processBtn.addActionListener(e -> processNextInQueue());
        queueToolbar.add(queueNote, BorderLayout.WEST);
        queueToolbar.add(processBtn, BorderLayout.EAST);

        queueModel = new DefaultTableModel(new String[]{"Order ID", "Item Count", "Request Time"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable queueTable = createStyledTable(queueModel);
        queueTab.add(queueToolbar, BorderLayout.NORTH);
        queueTab.add(new JScrollPane(queueTable), BorderLayout.CENTER);

        // 3. Completed History Tab (LIFO)
        JPanel historyTab = new JPanel(new BorderLayout(0, 12));
        historyTab.setBackground(BG_PANEL);
        historyTab.setBorder(new EmptyBorder(14, 14, 14, 14));

        JPanel historyToolbar = new JPanel(new BorderLayout());
        historyToolbar.setBackground(BG_PANEL);
        JLabel historyNote = new JLabel("Most recently completed or cancelled orders appear at the top (LIFO).");
        historyNote.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        historyNote.setForeground(TEXT_MUTED);

        JPanel historyActions = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 0));
        historyActions.setBackground(BG_PANEL);
        JButton peekBtn = createFlatButton("View Latest (Peek)", new Color(235, 237, 240), TEXT_DARK);
        JButton undoBtn = createFlatButton("Remove Latest (Pop)", ACCENT_DANGER, Color.WHITE);
        peekBtn.addActionListener(e -> viewLatestCompleted());
        undoBtn.addActionListener(e -> popLatestCompleted());
        historyActions.add(peekBtn);
        historyActions.add(undoBtn);

        historyToolbar.add(historyNote, BorderLayout.WEST);
        historyToolbar.add(historyActions, BorderLayout.EAST);

        historyModel = new DefaultTableModel(new String[]{"Order ID", "Customer Name", "Completion Time"}, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable historyTable = createStyledTable(historyModel);
        historyTab.add(historyToolbar, BorderLayout.NORTH);
        historyTab.add(new JScrollPane(historyTable), BorderLayout.CENTER);

        tabbedPane.addTab("Active Orders", activeTab);
        tabbedPane.addTab("Kitchen Queue", queueTab);
        tabbedPane.addTab("Completed History", historyTab);

        return tabbedPane;
    }

    private JButton createFlatButton(String text, Color bg, Color fg) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBackground(bg);
        btn.setForeground(fg);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setBorder(new EmptyBorder(8, 14, 8, 14));

        Color hoverBg = bg.darker();
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(hoverBg); }
            public void mouseExited(MouseEvent e) { btn.setBackground(bg); }
        });
        return btn;
    }

    private JTable createStyledTable(DefaultTableModel model) {
        JTable table = new JTable(model);
        table.setRowHeight(30);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        table.setShowVerticalLines(false);
        table.setGridColor(new Color(236, 234, 230));
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        table.setSelectionBackground(new Color(219, 234, 254));
        table.setSelectionForeground(TEXT_DARK);

        JTableHeader header = table.getTableHeader();
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));
        header.setBackground(new Color(242, 240, 236));
        header.setForeground(TEXT_DARK);
        header.setPreferredSize(new Dimension(0, 32));

        // Zebra striping for readability
        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object val, boolean isSelected,
                                                           boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, val, isSelected, hasFocus, row, col);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : ROW_ALT);
                }
                setBorder(new EmptyBorder(0, 8, 0, 8));
                return c;
            }
        });
        return table;
    }

    // ==================== ACTIONS ====================

    private void loadInitialOrders() {
        long now = System.currentTimeMillis() / 1000L;
        system.addOrder(new Order(501, "Ahmet Yilmaz", 3, 2, now - 420));
        system.addOrder(new Order(502, "Ayse Demir", 5, 4, now - 960));
        system.addOrder(new Order(503, "Mehmet Kaya", 2, 1, now - 180));
        system.addOrder(new Order(504, "Zeynep Celik", 8, 3, now - 660));

        system.addFoodRequest(new FoodRequest(501, 2, now - 410));
        system.addFoodRequest(new FoodRequest(502, 4, now - 950));
        system.addFoodRequest(new FoodRequest(503, 1, now - 170));
        system.addFoodRequest(new FoodRequest(504, 3, now - 650));

        system.addCompletedOrder(new CompletedOrderRecord(500, "Ali Veli", now - 1200));

        nextOrderId = 505;
        idField.setText(String.valueOf(nextOrderId));
        setStatus("Sample restaurant data loaded.");
    }

    private void addNewOrder() {
        try {
            int id = Integer.parseInt(idField.getText().trim());
            String customer = customerField.getText().trim();
            if (customer.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please enter the customer's name.");
                return;
            }
            if (system.getActiveOrders().findOrder(id) != null) {
                JOptionPane.showMessageDialog(this, "An active order with ID " + id + " already exists.");
                return;
            }
            int table = (int) tableSpinner.getValue();
            int items = (int) itemSpinner.getValue();
            long now = System.currentTimeMillis() / 1000L;

            system.addOrder(new Order(id, customer, table, items, now));
            system.addFoodRequest(new FoodRequest(id, items, now));

            nextOrderId = id + 1;
            idField.setText(String.valueOf(nextOrderId));
            customerField.setText("");

            refreshTables();
            setStatus("Order #" + id + " (" + customer + ", Table " + table + ") created and sent to kitchen.");
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Order ID must be a valid number.");
        }
    }

    private void searchOrder() {
        try {
            int id = Integer.parseInt(searchField.getText().trim());
            Order found = system.getActiveOrders().findOrder(id);
            if (found != null) {
                for (int i = 0; i < activeModel.getRowCount(); i++) {
                    if (Integer.parseInt(activeModel.getValueAt(i, 0).toString()) == id) {
                        activeTable.setRowSelectionInterval(i, i);
                        break;
                    }
                }
                setStatus("Found Order #" + id + " — " + found.getCustomerName() + " (Table " + found.getTableNumber() + ").");
            } else {
                JOptionPane.showMessageDialog(this, "Order #" + id + " was not found in active orders.");
                setStatus("Order #" + id + " not found.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid numeric Order ID.");
        }
    }

    private void cancelSelectedOrder() {
        int row = activeTable.getSelectedRow();
        if (row < 0) {
            JOptionPane.showMessageDialog(this, "Please select an order from the table first.");
            return;
        }
        int id = Integer.parseInt(activeModel.getValueAt(row, 0).toString());
        String customer = activeModel.getValueAt(row, 1).toString();

        system.getActiveOrders().removeOrder(id);
        long now = System.currentTimeMillis() / 1000L;
        system.addCompletedOrder(new CompletedOrderRecord(id, customer + " (Cancelled)", now));

        refreshTables();
        setStatus("Order #" + id + " cancelled and moved to history.");
    }

    private void sortActiveOrders() {
        system.sortOrdersByWaitingTime();
        refreshTables();
        setStatus("Active orders sorted by waiting time (longest waiting first — Merge Sort O(n log n)).");
    }

    private void processNextInQueue() {
        if (system.getPreparationQueue().size() == 0) {
            JOptionPane.showMessageDialog(this, "There are no orders waiting in the kitchen queue.");
            return;
        }
        captureOutput(() -> system.processFoodRequest());
        refreshTables();
        setStatus("Next kitchen order prepared (FIFO) and moved to Completed History (LIFO).");
    }

    private void viewLatestCompleted() {
        CompletedOrderRecord top = system.getCompletedOrders().peek();
        if (top == null) {
            JOptionPane.showMessageDialog(this, "Completed history is empty.");
            return;
        }
        JOptionPane.showMessageDialog(this,
                "Order ID: " + top.getOrderId() +
                        "\nCustomer: " + top.getCustomerName() +
                        "\nTime: " + formatTime(top.getCompletionTime()),
                "Most Recent Record (Stack Peek)", JOptionPane.INFORMATION_MESSAGE);
    }

    private void popLatestCompleted() {
        CompletedOrderRecord popped = system.getCompletedOrders().pop();
        if (popped == null) {
            JOptionPane.showMessageDialog(this, "Completed history is empty.");
            return;
        }
        refreshTables();
        setStatus("Removed most recent history record (Order #" + popped.getOrderId() + ").");
    }

    private void exportSummaryToFile() {
        String filename = "restaurant_summary.txt";
        String report = captureOutput(() -> system.printSystemState());
        try (FileWriter writer = new FileWriter(filename)) {
            writer.write("RESTAURANT ORDER MANAGEMENT SYSTEM - STATUS SUMMARY\n");
            writer.write("Generated at: " + new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date()) + "\n");
            writer.write("====================================================\n\n");
            writer.write(report);
            setStatus("Summary exported successfully to " + filename);
            JOptionPane.showMessageDialog(this, "System summary saved to:\n" + filename,
                    "Export Complete", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Failed to export summary: " + ex.getMessage());
        }
    }

    // ==================== TABLE REFRESH ====================

    private void refreshTables() {
        activeModel.setRowCount(0);
        queueModel.setRowCount(0);
        historyModel.setRowCount(0);

        long now = System.currentTimeMillis() / 1000L;

        for (String line : captureOutput(() -> system.getActiveOrders().printList()).split("\\r?\\n")) {
            line = line.trim();
            if (line.startsWith("Order [")) {
                String[] p = line.substring(7, line.length() - 1).split(", ");
                long orderTime = Long.parseLong(p[4].split("=")[1]);
                long waitMins = Math.max(0, (now - orderTime) / 60);
                activeModel.addRow(new Object[]{
                        p[0].split("=")[1],
                        p[1].split("=")[1],
                        p[2].split("=")[1],
                        p[3].split("=")[1],
                        formatTime(orderTime),
                        waitMins + " min"
                });
            }
        }

        int totalQueueItems = 0;
        for (String line : captureOutput(() -> system.getPreparationQueue().printQueue()).split("\\r?\\n")) {
            line = line.trim();
            if (line.startsWith("FoodRequest [")) {
                String[] p = line.substring(13, line.length() - 1).split(", ");
                int items = Integer.parseInt(p[1].split("=")[1]);
                totalQueueItems += items;
                queueModel.addRow(new Object[]{
                        p[0].split("=")[1],
                        items,
                        formatTime(Long.parseLong(p[2].split("=")[1]))
                });
            }
        }

        for (String line : captureOutput(() -> system.getCompletedOrders().printStack()).split("\\r?\\n")) {
            line = line.trim();
            if (line.startsWith("CompletedOrderRecord [")) {
                String[] p = line.substring(22, line.length() - 1).split(", ");
                historyModel.addRow(new Object[]{
                        p[0].split("=")[1],
                        p[1].split("=")[1],
                        formatTime(Long.parseLong(p[2].split("=")[1]))
                });
            }
        }

        tabbedPane.setTitleAt(0, "Active Orders (" + system.getActiveOrders().getSize() + ")");
        tabbedPane.setTitleAt(1, "Kitchen Queue (" + system.getPreparationQueue().size() + ")");
        tabbedPane.setTitleAt(2, "Completed History (" + system.getCompletedOrders().size() + ")");
        kitchenLoadLabel.setText("Kitchen Load: " + totalQueueItems + " items");
    }

    private String formatTime(long epochSeconds) {
        return new SimpleDateFormat("HH:mm:ss").format(new Date(epochSeconds * 1000L));
    }

    private void setStatus(String text) {
        statusLabel.setText(text);
    }

    private String captureOutput(Runnable action) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PrintStream ps = new PrintStream(baos);
        PrintStream old = System.out;
        System.setOut(ps);
        action.run();
        System.out.flush();
        System.setOut(old);
        return baos.toString();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(RestaurantGUI::new);
    }
}