# Selenium Java Hybrid Framework - Login to Checkout Flow

## 📌 Project Overview
This project is a Selenium WebDriver-based **Hybrid Test Automation Framework** implemented in Java using **TestNG** and **Maven**.  
It automates the complete flow from **Login → Product Sorting → Cart → Checkout**.

The framework is designed for **scalability, maintainability, and reusability**.  
It supports **Data-Driven Testing** (Excel), **Page Object Model (POM)** with **PageFactory**, and **log4j2** for logging.

---

## 📂 Project Structure
```
saucedemoAutomationFramework/
│── src/main/java/
│   ├── com.PageObjects/        # Base classes and driver setup
│   ├── com.testBase/       # Page Object Model classes
│   ├── com.utilites/       # Utility classes (ConfigReader, LoggerLoad, ExcelUtils)
│── src/main/resources/
│   ├── config.properties          # Project configuration file
│   ├── log4j2.xml                  # Log4j2 logging configuration
│── src/test/java/
│   ├── com.testcases/       # Test classes
│── master.xml                     # TestNG suite file
│── pom.xml                        # Maven dependencies
│── README.md                      # Project documentation
```

---

## ⚙️ Prerequisites
Before running the project, ensure you have the following installed:
- **Java JDK 23** (or compatible version)
- **Apache Maven** (Latest version)
- **Eclipse IDE** (or any preferred IDE)
- **Google Chrome** (latest)
- **ChromeDriver** (compatible with Chrome version)

---

## 🔧 Configuration
Edit the `config.properties` file to set up your environment:
```properties
baseUrl=https://www.saucedemo.com/
browser=chrome
userName=standard_user
password=secret_sauce

```

---

## 🚀 How to Run
### **From IDE**
1. Import the project as a **Maven Project** into Eclipse/IntelliJ.
2. Update Maven dependencies (`mvn clean install`).
3. Open `master.xml/testng.xml` and run it as **TestNG Suite**.

### **From Command Line**
```sh
mvn clean test
```

---

## 🧪 Test Data
- Test data is stored in **Excel** for Data-Driven Testing (`loginData.xlsx`).
- Sample credentials for [SauceDemo](https://www.saucedemo.com/):
  - **Username:** `standard_user`
  - **Password:** `secret_sauce`

---

## 📜 Logging
- Logs are configured in `log4j2.xml`.
- Execution logs are saved in `logs/` folder.

---

## 📊 Reports
- TestNG HTML Reports will be generated in:
```
/test-output/index.html
```
- You can open this file in a browser after test execution.

---

## 🛠 Framework Features
✅ **Hybrid Framework (Data-Driven + POM)**  
✅ **PageFactory Implementation**  
✅ **Cross-Browser Support** (configurable)  
✅ **Log4j2 Logging**  
✅ **Excel-based Data Provider**  
✅ **TestNG Reports**  
✅ **Reusable Utility Classes**  

---

## 📄 Author
**Vikas M. Khandelote**  
📧 Email: [khandelote.vikas95@gmail.com](mailto:khandelote.vikas95@gmail.com)  
🔗 LinkedIn: [Vikas M Khandelote](https://www.linkedin.com/in/vikas-khandelote-505471268)

---

## 📥 Clone & Run
```sh
git clone https://github.com/vikas-workspace/saucedemoAutomationFrameWork.git
cd <your-repo-name>
mvn clean test
```
