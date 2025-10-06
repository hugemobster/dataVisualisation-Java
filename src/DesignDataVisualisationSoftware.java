import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtilities;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.labels.StandardPieSectionLabelGenerator;
import org.jfree.chart.plot.PiePlot;
import org.jfree.data.general.DefaultPieDataset;
import org.jfree.data.xy.DefaultXYDataset;

import java.awt.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.util.Vector;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import static java.lang.Integer.parseInt;

@SuppressWarnings({"removal", "rawtypes"})
public class DesignDataVisualisationSoftware extends JFrame{
    JToolBar chartToolBar;
    JButton chartSelectBtn, makePieChart;
    JComboBox chartDropDown;
    JTextField pNumOfDataInput, pChartTitle;
    JTextField sNumOfDataInput, sChartTitle, s1NameIn, s2NameIn, xAxisIn, yAxisIn;
    JPanel dataInputPanel, pDataIn, sDataIn;
    JPanel pPanel, sPanel, tablePanel;
    CardLayout inputCards = new CardLayout();
    CardLayout outputCards = new CardLayout();
    JTable pTable, sTable;
    JDialog chartDialogbox;
    final String[] options = {"Pie Chart", "Scatter Plot"};
    Font mainFont = new Font(Font.SANS_SERIF, Font.BOLD, 15);
    int pNumOfData = 0;
    int sNumOfData = 0;
    StringBuilder pTitle, sTitle, s1Name, s2Name, xAxisName, yAxisName;
    Vector pRows = new Vector();
    Vector sRows = new Vector();
    final String[] pColumn = {"Data Name", "Value"};
    final String[] sColumn = {"Series 1 X-axis", "Series 1 Y-axis", "Series 2 X-axis", "Series 2 Y-axis"};
    DefaultTableModel pieModel;
    DefaultTableModel scatterModel;
    final int pHeight = 640;
    final int pWidth = 480;
    final int sHeight = 400;
    final int sWidth = 800;

    public DesignDataVisualisationSoftware(){
        setTitle("Data Visualisation Software");
        var contentPane = getContentPane();
        contentPane.setLayout(new BorderLayout());

        //Toolbar Creation and Manipulation
        {
            chartToolBar = new JToolBar();
            chartToolBar.setBorder(BorderFactory.createLineBorder(Color.lightGray));
            chartToolBar.setSize(screenDimensions().width, 30);

            //Combo box or dropdown menu for chart selection
            chartToolBar.addSeparator();
            chartDropDown = new JComboBox(options);
            chartToolBar.add(chartDropDown);
            chartToolBar.addSeparator();

            //Button for Chart Selection
            chartSelectBtn = new JButton("Select Chart Type");
            chartSelectBtn.addActionListener(e -> chartSelectBtnActionPerformed(e));
            chartToolBar.add(chartSelectBtn);
            chartToolBar.addSeparator();

        }
        contentPane.add(chartToolBar, BorderLayout.NORTH);

        //Data input panel which is based on the chart type selected
        {
            dataInputPanel = new JPanel();
            dataInputPanel.setLayout(inputCards);
            dataInputPanel.setBounds(0, 30, 300, screenDimensions().height-30);

            //Pie Chart Input Panel
            {
                pDataIn = new JPanel();
                pDataIn.setLayout(null);
                pDataIn.setBackground(Color.LIGHT_GRAY);

                JLabel dataPrompt = new JLabel("Input number of values you have");
                dataPrompt.setFont(mainFont);
                dataPrompt.setBounds(20, 20, 300, 30);

                pNumOfDataInput = new JTextField();
                pNumOfDataInput.setBounds(20, 60, 100, 40);

                JLabel pChartTitlePrompt = new JLabel("Set the Chart Title");
                pChartTitlePrompt.setFont(mainFont);
                pChartTitlePrompt.setBounds(20, 110, 300, 30);

                pChartTitle = new JTextField();
                pChartTitle.setBounds(20, 150, 210, 40);

                JButton pSetData = new JButton("Enter data above");
                pSetData.setBounds(20, 210, 210, 40);
                pSetData.addActionListener(e -> pSetDataActionPerformed(e));

                makePieChart = new JButton("Make Pie Chart");
                makePieChart.setBounds(20, 270, 210, 40);
                makePieChart.addActionListener(f -> makePieChartActionPerformed(f));

                pDataIn.add(makePieChart);
                pDataIn.add(dataPrompt);
                pDataIn.add(pNumOfDataInput);
                pDataIn.add(makePieChart);
                pDataIn.add(pChartTitle);
                pDataIn.add(pChartTitlePrompt);
                pDataIn.add(pSetData);

            }
            dataInputPanel.add(pDataIn, "1");

            //Scatter Plot Input Panel
            {
                sDataIn = new JPanel();
                sDataIn.setLayout(null);
                sDataIn.setBackground(Color.LIGHT_GRAY);

                JLabel disclaimer = new JLabel("Only 2 series allowed currently");
                disclaimer.setFont(mainFont);
                disclaimer.setBounds(20, 20, 300, 30);

                JLabel dataPrompt = new JLabel("Input number of values below");
                dataPrompt.setFont(mainFont);
                dataPrompt.setBounds(20, 50, 300, 30);

                sNumOfDataInput = new JTextField();
                sNumOfDataInput.setBounds(20, 90, 100, 40);

                JLabel sChartTitlePrompt = new JLabel("Input Title of Chart Below");
                sChartTitlePrompt.setFont(mainFont);
                sChartTitlePrompt.setBounds(20, 140, 300, 30);

                sChartTitle = new JTextField();
                sChartTitle.setBounds(20, 180, 210, 40);

                JLabel series1Name = new JLabel("Input Series 1 name");
                series1Name.setFont(mainFont);
                series1Name.setBounds(20, 230, 300, 40);

                s1NameIn = new JTextField();
                s1NameIn.setBounds(20, 280, 210, 40);

                JLabel series2Name = new JLabel("Input Series 2 name");
                series2Name.setFont(mainFont);
                series2Name.setBounds(20, 330, 300, 40);

                s2NameIn = new JTextField();
                s2NameIn.setBounds(20, 380, 210, 40);

                JLabel xAxisName = new JLabel("Input X-Axis name");
                xAxisName.setFont(mainFont);
                xAxisName.setBounds(20, 430, 300, 40);

                xAxisIn = new JTextField();
                xAxisIn.setBounds(20, 480, 210, 40);

                JLabel yAxisName = new JLabel("Input Y-Axis name");
                yAxisName.setFont(mainFont);
                yAxisName.setBounds(20, 530, 300, 40);

                yAxisIn = new JTextField();
                yAxisIn.setBounds(20, 580, 210, 40);

                JButton sSetData = new JButton("Enter data above");
                sSetData.setBounds(20, 630, 210, 40);
                sSetData.addActionListener(a-> sSetDataActionPerformed(a));

                JButton makeScatterChart = new JButton("Make Scatter Plot");
                makeScatterChart.setBounds(20, 680, 210, 40);
                makeScatterChart.addActionListener(b -> makeScatterChartActionPerformed(b));

                sDataIn.add(disclaimer);
                sDataIn.add(dataPrompt);
                sDataIn.add(sNumOfDataInput);
                sDataIn.add(sChartTitlePrompt);
                sDataIn.add(sChartTitle);
                sDataIn.add(series1Name);
                sDataIn.add(s1NameIn);
                sDataIn.add(series2Name);
                sDataIn.add(s2NameIn);
                sDataIn.add(xAxisName);
                sDataIn.add(xAxisIn);
                sDataIn.add(yAxisName);
                sDataIn.add(yAxisIn);
                sDataIn.add(sSetData);
                sDataIn.add(makeScatterChart);

            }
            dataInputPanel.add(sDataIn, "2");

        }
        contentPane.add(dataInputPanel, BorderLayout.WEST);

        //table output panel creation
        {
            tablePanel = new JPanel();
            tablePanel.setLayout(outputCards);
            tablePanel.setBounds(330,30,screenDimensions().width-350, screenDimensions().height-30);

            //Pie chart table creation and manipulation
            {
                pPanel = new JPanel(null);
                pPanel.setBackground(Color.LIGHT_GRAY);
                JLabel pTablePrompt = new JLabel("Directly edit the " +
                        "table for the pie chart values, Left column is data name, Right column is data value");
                pTablePrompt.setFont(mainFont);
                pTablePrompt.setBounds(20, 20, 1000,30);
                pPanel.add(pTablePrompt);
                pTable = new JTable();

            }
            tablePanel.add(pPanel, "1");

            //Scatter Plot table creation and manipulation
            {
                sPanel = new JPanel(null);
                sPanel.setBackground(Color.LIGHT_GRAY);
                JLabel sTablePrompt = new JLabel("Directly edit table to add data");
                sTablePrompt.setFont(mainFont);
                sTablePrompt.setBounds(20, 10, 1000, 30);
                sPanel.add(sTablePrompt);

                JLabel series1X = new JLabel("Series 1 X-Axis");
                series1X.setFont(mainFont);
                series1X.setBounds(20, 40, 150, 30);
                sPanel.add(series1X);

                JLabel series1Y = new JLabel("Series 1 Y-Axis");
                series1Y.setFont(mainFont);
                series1Y.setBounds(280, 40, 150, 30);
                sPanel.add(series1Y);

                JLabel series2X = new JLabel("Series 2 X-Axis");
                series2X.setFont(mainFont);
                series2X.setBounds(550, 40, 150, 30);
                sPanel.add(series2X);

                JLabel series2Y = new JLabel("Series 2 Y-Axis");
                series2Y.setFont(mainFont);
                series2Y.setBounds(820, 40, 150, 30);
                sPanel.add(series2Y);

                sTable = new JTable();
            }
            tablePanel.add(sPanel, "2");

        }
        contentPane.add(tablePanel, BorderLayout.CENTER);

        contentPane.setVisible(true);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(screenDimensions().width, screenDimensions().height);
        setLayout(null);
        setVisible(true);

    }


    private void chartSelectBtnActionPerformed(ActionEvent e) {
        if (chartDropDown.getItemAt(chartDropDown.getSelectedIndex()).equals("Pie Chart")) {
            inputCards.show(dataInputPanel, "1");
            outputCards.show(tablePanel, "1");
        }
        else if (chartDropDown.getItemAt(chartDropDown.getSelectedIndex()).equals("Scatter Plot")){
            inputCards.show(dataInputPanel, "2");
            outputCards.show(tablePanel, "2");
        }
    }

    private void pSetDataActionPerformed(ActionEvent e) {
        pNumOfData = parseInt(pNumOfDataInput.getText());
        //Pie Chart Table Creation
        {
            pieModel = new DefaultTableModel(pRows, pColumn.length);
            pieModel.setColumnIdentifiers(pColumn);
            pieModel.setNumRows(pNumOfData);
            pTable.setModel(pieModel);
            pTable.setBackground(Color.white);
            pTable.setShowHorizontalLines(true);
            pTable.setGridColor(Color.BLACK);
            pTable.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
            pTable.setRowHeight(30);
            pTable.setForeground(Color.black);
            pTable.setBounds(10, 70, pPanel.getWidth() - 30, pPanel.getHeight() - 10);
            pPanel.add(pTable);
        }

        //Setting up chart title
        {
            pTitle = new StringBuilder(pChartTitle.getText());
            if (pTitle.length() == 0) {
                pTitle.replace(0, 0, "Pie Chart");
            }
        }
    }

    private void sSetDataActionPerformed(ActionEvent a){
        sNumOfData = parseInt(sNumOfDataInput.getText());
        //Scatter Plot table creation
        {
            scatterModel = new DefaultTableModel(sRows, sColumn.length);
            scatterModel.setColumnIdentifiers(sColumn);
            scatterModel.setNumRows(sNumOfData);
            sTable.setModel(scatterModel);
            sTable.setBackground(Color.white);
            sTable.setShowHorizontalLines(true);
            sTable.setGridColor(Color.BLACK);
            sTable.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 20));
            sTable.setRowHeight(30);
            sTable.setForeground(Color.black);
            sTable.setBounds(10, 70, pPanel.getWidth() - 30, pPanel.getHeight() - 10);
            sPanel.add(sTable);
        }

        //Setting up headers and titles
        {
            //Setting up chart title
            {
                sTitle = new StringBuilder(sChartTitle.getText());
                if (sTitle.length() == 0) {
                    sTitle.replace(0, 0, "Scatter Plot");
                }
            }
            //Setting up Series Naming
            {
                //Series 1
                s1Name = new StringBuilder(s1NameIn.getText());
                if (s1Name.length() == 0){
                    s1Name.replace(0, 0, "Series 1");
                }
                //Series 2
                s2Name = new StringBuilder(s2NameIn.getText());
                if (s2Name.length() == 0){
                    s2Name.replace(0, 0, "Series 2");
                }
            }
            //Setting up Axes Naming
            {
                xAxisName = new StringBuilder(xAxisIn.getText());
                if (xAxisName.length() == 0){
                    xAxisName.replace(0, 0, "X-Axis");
                }

                yAxisName = new StringBuilder(yAxisIn.getText());
                if (yAxisName.length() == 0){
                    yAxisName.replace(0, 0, "Y-Axis");
                }
            }
        }

    }

    private void makePieChartActionPerformed(ActionEvent f){
       //Making Pie chart based on table and storing as file
        {
            int pieRowCount = pieModel.getRowCount();
            double[] pieDataNums = new double[pieRowCount];
            String[] pieDataNames = new String[pieRowCount];

            DefaultPieDataset pieDataset = new DefaultPieDataset();

            //Data values assignment to Double array
            for (int i = 0; i < pieRowCount; i++) {
                pieDataNums[i] = Double.parseDouble(String.valueOf(pieModel.getValueAt(i, 1)));
            }

            //Data names assignment to String array
            for (int i = 0; i < pieRowCount; i++) {
                pieDataNames[i] = (String) pieModel.getValueAt(i, 0);
            }

            for (int i = 0; i < pieRowCount; i++) {
                pieDataset.setValue(pieDataNames[i], new Double(pieDataNums[i]));
            }

            JFreeChart pie_chart = ChartFactory.createPieChart(String.valueOf(pTitle), pieDataset, true, true, false);
            StandardPieSectionLabelGenerator labelGenerator = new StandardPieSectionLabelGenerator("{0} = {1} ({2})",
                    new DecimalFormat("0"), new DecimalFormat("0%"));
            ((PiePlot) pie_chart.getPlot()).setLabelGenerator(labelGenerator);


            File pieChart = new File(pTitle+".jpeg");
            try {
                ChartUtilities.saveChartAsJPEG(pieChart, pie_chart, pWidth, pHeight);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        //Pie Chart Dialog Box
        {
            chartDialogbox = new JDialog();
            chartDialogbox.setSize(400,50);

            JPanel dialogPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
            chartDialogbox.add(dialogPanel);

            JLabel dialogLabel = new JLabel("Chart has been saved to same location as java file");
            dialogLabel.setSize(200,30);
            dialogPanel.add(dialogLabel);

            chartDialogbox.setVisible(true);
        }
    }

    private void makeScatterChartActionPerformed(ActionEvent b) {
        //Making Scatter Plot and storing as a file
        {
            int scatterRowCount = scatterModel.getRowCount();
            double[] series1X = new double[scatterRowCount];
            double[] series1Y = new double[scatterRowCount];
            double[] series2X = new double[scatterRowCount];
            double[] series2Y = new double[scatterRowCount];


            DefaultXYDataset scatterDataset = new DefaultXYDataset();

            //Data to array conversion
            {
                //Series 1 X-Axis assignment
                for (int i = 0; i < scatterRowCount; i++) {
                    series1X[i] = Double.parseDouble(String.valueOf(scatterModel.getValueAt(i, 0)));
                }

                //Series 1 Y-Axis assignment
                for (int i = 0; i < scatterRowCount; i++) {
                    series1Y[i] = Double.parseDouble(String.valueOf(scatterModel.getValueAt(i, 1)));
                }

                //Series 2 X-Axis assignment
                for (int i = 0; i < scatterRowCount; i++) {
                    series2X[i] = Double.parseDouble(String.valueOf(scatterModel.getValueAt(i, 2)));
                }

                //Series 2 Y-Axis assignment
                for (int i = 0; i < scatterRowCount; i++) {
                    series2Y[i] = Double.parseDouble(String.valueOf(scatterModel.getValueAt(i, 3)));
                }

            }
            double[][] series1XY = {series1X, series1Y};
            double[][] series2XY = {series2X, series2Y};

            //Array to dataset conversion and setup
            scatterDataset.addSeries(s1Name, series1XY);

            scatterDataset.addSeries(s2Name, series2XY);

            JFreeChart scatterPlotChart = ChartFactory.createScatterPlot
                    (String.valueOf(sTitle), String.valueOf(xAxisName), String.valueOf(yAxisName), scatterDataset);

            File scatterPlot = new File(sTitle + ".jpeg");
            try {
                ChartUtilities.saveChartAsJPEG(scatterPlot, scatterPlotChart, sWidth, sHeight);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        //Scatter Plot Dialog Box
        {
            chartDialogbox = new JDialog();
            chartDialogbox.setSize(400,50);

            JPanel dialogPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
            chartDialogbox.add(dialogPanel);

            JLabel dialogLabel = new JLabel("Chart has been saved to same location as java file");
            dialogLabel.setSize(200,30);
            dialogPanel.add(dialogLabel);

            chartDialogbox.setVisible(true);
        }
    }

    private static Dimension screenDimensions(){
        return Toolkit.getDefaultToolkit().getScreenSize();
    }

    public static void main(String[] args) {
        new DesignDataVisualisationSoftware();
    }
}
