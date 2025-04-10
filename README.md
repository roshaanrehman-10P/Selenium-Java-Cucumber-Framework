# 🚀 Selenium-Java-Cucumber-Framework

This repository contains a robust **Web Automation Testing Framework** built using **Selenium**, **Java**, and **Cucumber**, following the principles of **Behavior-Driven Development (BDD)** and the **Page Object Model (POM)** design pattern.

It is designed for ease of scalability, maintainability, and readability, making it suitable for both small-scale projects and enterprise-grade applications.

---

## 🧰 Tech Stack & Tools

- **Java** – Programming language for test scripts.
- **Selenium 4** – Browser automation tool.
- **Cucumber 7** – For BDD-style test case development.
- **Apache Maven 3** – Build and dependency management.
- **Allure Report 2** – For generating beautiful and interactive test reports.
- **JUnit/TestNG** – (Optional) Test runners can be configured as needed.

---

## 📁 Framework Design

### ✅ Design Patterns Used
- **Behavior Driven Development (BDD)**: Enhances collaboration between QA, Devs, and non-technical stakeholders using Gherkin syntax.
- **Page Object Model (POM)**: Promotes separation of page structure and test logic, enhancing reusability and reducing duplication.

### 📂 Folder Structure
\`\`\`
Selenium-Java-Cucumber/
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── pageObjects/         # Page Object classes
│   │       └── utils/               # Utility/helper classes
│   └── test/
│       ├── java/
│       │   └── stepDefinitions/     # Step definition classes
│       │   └── runners/             # Test runner classes
│       └── resources/
│           └── features/            # Gherkin .feature files
│
├── pom.xml                         # Maven dependencies and config
├── testng.xml (optional)          # TestNG runner file (if used)
└── README.md                       # Documentation
\`\`\`

---

## 🧪 How to Run Test Cases

Make sure all dependencies are installed and your environment is set up properly.

### 🟢 Execute Tests
\`\`\`bash
mvn clean test
\`\`\`

This will:
- Compile the project
- Launch the browser
- Execute test scenarios defined in \`.feature\` files

---

## 📊 How to Generate Allure Test Report

Follow these steps to generate and view the Allure report:

1. **Navigate to the root directory:**
   \`\`\`bash
   cd Selenium-Java-Cucumber
   \`\`\`

2. **Generate Allure report:**
   \`\`\`bash
   allure generate allure-results --clean -o allure-report
   \`\`\`

3. **Open the generated report in browser:**
   \`\`\`bash
   allure open allure-report
   \`\`\`

> Make sure Allure is installed on your machine.  
> 👉 [Install Allure CLI](https://docs.qameta.io/allure/#_installing_a_commandline)

---

## 🧩 Features

- Supports cross-browser execution
- Easily scalable with new test cases and pages
- Rich reporting with screenshots on failure
- Modular and clean code with reusable components
- Easily integrable with CI/CD pipelines (Jenkins, GitHub Actions, etc.)

---

## ✅ Future Enhancements (Optional)
- Add Jenkins pipeline configuration
- Integrate with BrowserStack/Sauce Labs for cloud testing
- Extend support for API testing with RestAssured
- Add video recording of test sessions

---

## 🤝 Contributing

Want to contribute? Feel free to fork the repo, create a branch, and raise a pull request. For major changes, please open an issue first to discuss what you'd like to change.

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
