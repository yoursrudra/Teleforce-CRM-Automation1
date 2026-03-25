# Teleforce CRM Automation - Dashboard Validation

This project demonstrates the automation logic for validating key performance indicators (KPIs) on the Teleforce CRM Dashboard.

### Objective
To verify that the "Open Tasks" count displayed on the dashboard matches the real-time data using Selenium WebDriver.

# Tech Stack
# Language:** Java
# Automation Tool:** Selenium WebDriver
# Browser: Google Chrome
- **Strategy:** XPath (using sibling axes for dynamic element handling)

### Logic Explained
The script navigates to the CRM URL, identifies the 'Open Tasks' widget using a text-based XPath, and fetches the numeric value to ensure dashboard integrity.

### Next Steps
This script serves as a base logic. In a full-scale environment, this would be integrated into a **Page Object Model (POM)** framework with TestNG for reporting.
