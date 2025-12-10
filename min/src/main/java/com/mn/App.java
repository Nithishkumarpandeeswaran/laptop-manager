package com.mn;
import java.awt.BorderLayout;
import java.awt.Color;
 import
java.awt.Font;
 import
java.awt.GridLayout;
 import
java.io.File;
import java.lang.management.ManagementFactory;
import java.lang.management.OperatingSystemMXBean;
import java.util.Random;

import javax.swing.BorderFactory;
import javax.swing.JButton;
 import
javax.swing.JFrame;
 import
javax.swing.JLabel;
 import
javax.swing.JOptionPane;
 import
javax.swing.JPanel;
 import
javax.swing.JProgressBar;
 import
javax.swing.JScrollPane;
 import
javax.swing.JTextArea;
 import
javax.swing.SwingUtilities;
 import
javax.swing.border.TitledBorder;
public class App {
public static void main(String[] args) {
SwingUtilities.invokeLater(() -> new
LaptopManagerDashboard().setVisible(true));
} }
class LaptopManagerDashboard extends JFrame
{ // Simulated state for demonstration
private int storagePercent, cpuPercent, batteryPercent;
private int errorCount, warningCount;
private boolean securityRiskPresent, displayCriticalIssue;
JTextArea issueSummaryArea;
public LaptopManagerDashboard() {
setTitle("Laptop Manager Dashboard");
setDefaultCloseOperation(EXIT_ON_CLOSE); setSize(900,
700);
getContentPane().setLayout(new BorderLayout()); JPanel
dashboardPanel = buildDashboardPanel();
getContentPane().add(dashboardPanel, BorderLayout.CENTER);
getContentPane().add(buildSidebar(), BorderLayout.WEST);
}
private JPanel buildDashboardPanel() {
simulateSystemMetrics();
JPanel panel = new JPanel();
panel.setLayout(new GridLayout(3, 2, 12, 12));
panel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
panel.add(metricPanel("Storage", storagePercent, "Disk Usage", () ->
showStorageDetails())); panel.add(metricPanel("CPU", cpuPercent,
"Performance", () ->
showCPUDetails())); panel.add(metricPanel("Battery", batteryPercent,
"Battery Health", () ->

showBatteryDetails())); panel.add(metricPanel("Security", securityRiskPresent ? 80 : 20, "Scan Results", () -> showSecurityDetails())); panel.add(buildIssuePanel());
panel.add(metricPanel("Performance Booster", 0, "Boost Now", () ->
showPerformanceBooster()));
return panel;
}
private JPanel buildSidebar()
{ JPanel sidebar = new JPanel();
sidebar.setLayout(new GridLayout(10, 1, 8, 8));
sidebar.setBorder(BorderFactory.createTitledBorder("Features"));
sidebar.add(navButton("Storage Monitoring", this::showStorageDetails));
sidebar.add(navButton("CPU Metrics", this::showCPUDetails));
sidebar.add(navButton("Display Time Tracking", this::showDisplayTime));
sidebar.add(navButton("Apps Performance", this::showAppPerformance));
sidebar.add(navButton("Security Scan", this::showSecurityDetails));
sidebar.add(navButton("Battery Health", this::showBatteryDetails));
sidebar.add(navButton("Performance Booster", this::showPerformanceBooster));
sidebar.add(navButton("Data Cleanup", this::showDataCleanup));
sidebar.add(navButton("System Issues", this::showSystemIssues));
sidebar.add(navButton("Issue Resolution", this::showResolutionGuidance));
return sidebar;
}
// Metric panel with color-coded status
private JPanel metricPanel(String name, int percent, String buttonText, Runnable
detailsAction) {
JPanel panel = new JPanel(new BorderLayout());
String status;
Color color;
if (percent < 50) { status =
"Healthy"; color = new
Color(0, 180, 0);
} else if (percent < 80) { status =
"Warning"; color =
Color.YELLOW.darker();
} else {
status = "Critical";
color = Color.RED;
}
JLabel title = new JLabel(name + " (" + status + ")", JLabel.CENTER);
title.setFont(new Font("SansSerif", Font.BOLD, 16));
title.setOpaque(true); title.setBackground(color); panel.add(title,
BorderLayout.NORTH);
JProgressBar bar = new JProgressBar(); bar.setMaximum(100);
bar.setValue(percent); bar.setForeground(color);
bar.setStringPainted(true); bar.setString(percent + "%");
panel.add(bar, BorderLayout.CENTER);
JButton detailsButton = new JButton(buttonText);
detailsButton.addActionListener(e -> detailsAction.run());
panel.add(detailsButton, BorderLayout.SOUTH);
panel.setBorder(BorderFactory.createLineBorder(color));
return panel;
}
private JPanel buildIssuePanel() {
JPanel panel = new JPanel(new BorderLayout());
panel.setBorder(new TitledBorder("Issues Overview"));
issueSummaryArea = new JTextArea(7, 30);
issueSummaryArea.setFont(new Font("monospaced", Font.PLAIN, 13));
issueSummaryArea.setEditable(false); updateIssueSummary();
JScrollPane sp = new JScrollPane(issueSummaryArea); panel.add(sp,
BorderLayout.CENTER);
return panel; }
private JButton navButton(String name, Runnable action)
{ JButton btn = new JButton(name);
btn.setFont(new Font("SansSerif", Font.BOLD, 14));
btn.addActionListener(e -> action.run()); return btn;
}
// Simulate status values
private void simulateSystemMetrics()
{ Random rand = new Random();//
storagePercent = 60 + rand.nextInt(35); // 60-95% 
cpuPercent = 45 + rand.nextInt(55); // 45-100%
batteryPercent = 25 + rand.nextInt(70); //25-95%//   
errorCount = rand.nextInt(3) + 1;
warningCount = rand.nextInt(2);
securityRiskPresent = rand.nextInt(4) > 2; // 25% chance
displayCriticalIssue = cpuPercent > 85 || storagePercent > 85 || batteryPercent <
30 || securityRiskPresent;
updateIssueSummary();
}
private void updateIssueSummary()
{ StringBuilder sb = new
StringBuilder(); sb.append("Most Critical Issues:\n"); if (cpuPercent > 85)
{
sb.append("• [RED] High CPU Usage - May cause slowdowns/overheating\n");
}
if (storagePercent > 85) {
sb.append("• [RED] Low Storage Space - Risk of system errors\n");
}
if (batteryPercent < 30) {
sb.append("• [RED] Battery Low - Device may shut down soon\n");
}
if (securityRiskPresent) {
sb.append("• [RED] Security Threat Detected - Immediate scan required\n");
}
if (warningCount > 0) {
sb.append("• [YELLOW] Minor warnings - See details\n");
}
if (errorCount == 0 && warningCount == 0 && !displayCriticalIssue) {
sb.append("• [GREEN] All systems healthy\n");
}
sb.append("\nClick 'Issue Resolution' for solutions.");
if (issueSummaryArea != null) issueSummaryArea.setText(sb.toString());
}
// Feature modules - Details dialogs
private void showStorageDetails() {
long total = new File("/").getTotalSpace() / (1024 * 1024 * 1024);
long free = new File("/").getFreeSpace() / (1024 * 1024 * 1024);
long used = total - free;
JOptionPane.showMessageDialog(this, """
Storage Monitoring
Total Space: %d GB
Used Space : %d GB
Free Space : %d GB
Usage : %d%%

Recommendations:
- Remove large unused files
- Use cleanup tool for temp and duplicate files
""".formatted(total, used, free, storagePercent),
"Storage Details", JOptionPane.INFORMATION_MESSAGE);
}
private void showCPUDetails() {
	OperatingSystemMXBean osBean =
	ManagementFactory.getOperatingSystemMXBean();
	Random rand = new Random();
	int temp = 40 + rand.nextInt(40); // Simulate temperature 40-80°C
	String msg = """
		CPU Metrics
		Available processors : """ + osBean.getAvailableProcessors() + "\n"
	+ "Usage percentage : " + cpuPercent + "%\n"
	+ "Temperature : " + temp + "°C\n"
	+ "Top Processes :\n"
	+ "• VS Code - 14%\n"
	+ "• Chrome - 22%\n"
	+ "• Discord - 9%\n"
	+ (cpuPercent > 85 ?
	"Critical: High CPU detected!\nRectify:\n- Close unused apps\n- Check for malware\n- Restart system\n" : "");
	JOptionPane.showMessageDialog(this, msg, "CPU Details",
	JOptionPane.WARNING_MESSAGE);
}
private void showDisplayTime()
{ Random rand = new Random();
int hours = 3 + rand.nextInt(8); int
peakHour = 8 + rand.nextInt(5);
JOptionPane.showMessageDialog(this, """
		Display Time Tracking
		Today's screen ON time: """ + hours + " hours\n"
+ "Peak usage window : " + peakHour + ":00 - " + (peakHour+2) + ":00\n"
+ "Advice: Take regular breaks for eye health!",
"Display Time Tracking", JOptionPane.INFORMATION_MESSAGE);
}
private void showAppPerformance() {
JOptionPane.showMessageDialog(this, """
Application Performance Analysis
App | CPU | RAM | Startup
------------------------------------- VS Code | 11% | 250MB| Fast
Chrome | 27% | 950MB| Moderate
IntelliJ IDEA | 22% | 1800MB| Slow
Spotify | 7% | 120MB| Fast
Suggestion: Close heavy apps for better performance.""",
"Apps Performance", JOptionPane.INFORMATION_MESSAGE);
}
private void showSecurityDetails() {
	String msg =
	"""
	Security Scan
	Last Scan Date: 2025-10-22
	Threats Found : """ + (securityRiskPresent ? "2" : "None") + "\n"
+ "Quarantine : " + (securityRiskPresent ? "Active" : "Empty") + "\n"
+ "Recommendations:\n"
+ "- Run Full Scan\n- Update Antivirus Software"; int type =
securityRiskPresent ? JOptionPane.ERROR_MESSAGE :
JOptionPane.INFORMATION_MESSAGE;
JOptionPane.showMessageDialog(this, msg, "Security Scan", type);
}
private void showBatteryDetails() {
String msg =
"""
Battery Health & Status
Charge Level : """ + batteryPercent + "%\n"
+ "Health Percent : " + (batteryPercent < 40 ? 88 : 97) + "%\n"
+ "Estimated Runtime: " + (batteryPercent * 2 / 10) + " hours\n"
+ "Recommendations:\n"
+ "- Reduce screen brightness\n- Close background apps\n- Charge soon if under 20%";
JOptionPane.showMessageDialog(this, msg, "Battery Details", batteryPercent <
30 ? JOptionPane.WARNING_MESSAGE :
JOptionPane.INFORMATION_MESSAGE);
}
private void showPerformanceBooster()
{ Random rand = new Random(); int
gainRAM = 500 + rand.nextInt(1000);
int gainCPU = 5 + rand.nextInt(20); int
gainTime = 10 + rand.nextInt(50);

JOptionPane.showMessageDialog(this, """
Performance Booster
Estimated improvements after optimization:
- RAM freed : %d MB
- CPU usage lowered : %d%%
- Battery time added: %d min

Actions:
- Temporary files cleaned
- Unused apps closed
- Background processes reduced
""".formatted(gainRAM, gainCPU, gainTime),
"Performance Booster", JOptionPane.INFORMATION_MESSAGE);
}
private void showDataCleanup() {
JOptionPane.showMessageDialog(this, """
Data Cleanup Utility
Files detected for removal:
- Temp files: 480MB (Safe)
- Cache : 110MB (Safe)
- Duplicate files : 850MB (Review recommended)
- Unused apps : 3 (Review recommended)
Confirm before deleting to prevent loss.""",
"Data Cleanup", JOptionPane.INFORMATION_MESSAGE);
}
private void showSystemIssues()
{ StringBuilder msg = new StringBuilder();
msg.append("System Issues\n\n");
if (cpuPercent > 85) msg.append("• Critical: High CPU Usage\n"); if
(storagePercent > 85) msg.append("• Critical: Low Storage Space\n"); if
(batteryPercent < 30) msg.append("• Critical: Battery Low\n"); if
(securityRiskPresent) msg.append("• Critical: Security Threat\n");
msg.append(warningCount > 0 ? "• Warning: Minor Conflicts (drivers, apps)\n" :
"");
msg.append(errorCount == 0 && warningCount == 0 && !displayCriticalIssue ? "• Info: System Healthy\n" : "");
msg.append("\nUse 'Issue Resolution' for step-wise recovery.");
JOptionPane.showMessageDialog(this, msg.toString(), "System Issues",
JOptionPane.ERROR_MESSAGE);
}
private void showResolutionGuidance()
{ StringBuilder sb = new StringBuilder();
sb.append("Issue Resolution Guidance\n\n");
if (cpuPercent > 85) {
sb.append("High CPU Usage:\n- Close unused applications\n- Scan for malware\n- Restart laptop\n\n");
}
if (storagePercent > 85) {
	sb.append("Low Storage Space:\n- Delete large/unused files\n- Empty recycle bin\n- Use cleanup utility\n\n");
}
if (batteryPercent < 30) { 
	sb.append("Battery Low:\n- Plug in charger\n- Lower brightness\n- Close background apps\n\n");
}
if (securityRiskPresent) { 
	sb.append("Security Threat Detected:\n- Run full antivirus scan\n- Delete/quarantine threats\n- Update security software\n\n");
}
if (warningCount > 0) { 
	sb.append("Warnings/Conflicts:\n- Update drivers\n- Check for app compatibility\n\n");
}
if (sb.length() == 30) { sb.append("All systems healthy. No actions needed!\n"); }
JOptionPane.showMessageDialog(this, sb.toString(), "Issue Resolution",
JOptionPane.INFORMATION_MESSAGE);
}}