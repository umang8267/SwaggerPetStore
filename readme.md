# PetStore API Automation Framework 🐾

This project is an **API Automation Framework** built using **Java, RestAssured, and TestNG** for testing the [Swagger PetStore API](https://petstore.swagger.io/).  
It follows a **clean Page Object Model (POM)** structure and uses a `config.properties` file for managing environment variables and test data.

---

## **Features**
- ✅ REST API automation using **RestAssured**  
- ✅ Clean **POM structure** for scalability and readability  
- ✅ `config.properties` for externalized test data and URLs  
- ✅ Separate test suites for **Pet APIs** and **Store APIs**  
  
- ✅ Simple assertions using **TestNG**  
- ✅ Ready to run with `mvn test` or TestNG suite file  

---

## **Project Structure**
PetStore-API-Automation/
│
├── src
│   ├── main
│   │   ├── java
│   │   │   │
│   │   │   ├── BaseFile
│   │   │   │   └── Base.java                # Base setup (RestAssured configuration, Base URI, etc.)
│   │   │   │
│   │   │   ├── ApiRequest
│   │   │   │   ├── PetAPI.java              # Contains methods for Pet endpoints (Add, Update, Delete, etc.)
│   │   │   │   └── StoreAPI.java            # Contains methods for Store endpoints (Create, Fetch, etc.)
│   │   │   │
│   │   │   ├── Utils
│   │   │   │   └── ConfigReader.java        # Reads values from config.properties
│   │   │   │
│   │   │   └── Pojo
│   │   │       ├── Pet.java                 # POJO class for Pet data model
│   │   │       └── Store.java               # POJO class for Store data model
│   │   │
│   │   └── resources
│   │       └── config.properties            # URLs, API keys, and default test data
│   │
│   └── test
│       └── java
│           └── tests
│               ├── PetTests.java            # Test cases for Pet APIs using PetAPI methods
│               └── StoreTests.java          # Test cases for Store APIs using StoreAPI methods
│
├── pom.xml                                  # Maven dependencies and build configuration
├── testng.xml                               # TestNG suite configuration file
└── README.md                                # Project documentation


