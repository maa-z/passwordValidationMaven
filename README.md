Password Validator

A Java-based password validation system built with Maven and structured following industry best practices.
The project demonstrates:
Clean package structure (config, data, exceptions, validator)
Custom exception handling
Flexible validation rules
Configurable constraints via AppConfig
Unit tests with JUnit 5

Structure 

password-validator/
│── pom.xml
│── README.md
│
└── src/
├── main/
│   └── java/
│       └── com/example/passwordValidator/
│           ├── PasswordValidatorApplication.java
│           ├── DemoRunner.java
│           ├── config/
│           │   └── AppConfig.java
│           ├── data/
│           │   └── PasswordData.java
│           ├── exceptions/
│           │   ├── PasswordNullException.java
│           │   ├── PasswordTooShortException.java
│           │   ├── PasswordUpperCaseMissingException.java
│           │   ├── PasswordLowerCaseMissingException.java
│           │   └── PasswordNumberMissingException.java
│           └── validator/
│               └── PasswordValidator.java
│
└── test/
└── java/
└── com/example/passwordValidator/
└── PasswordValidatorTest.java


Features

Validation Rules
Password cannot be null
Password must be longer than 8 characters (mandatory)
Must contain at least 1 uppercase letter
Must contain at least 1 lowercase letter
Must contain at least 1 digit

Flexible Rule Handling
At least 3 conditions must be satisfied for the password to be considered valid
The length rule is always mandatory (cannot be bypassed)

Custom Exceptions
Each rule has a dedicated exception for detailed error messages.

Configurable
Constraints are stored in AppConfig.java for easy modification.


Installation

Prerequisites
Java 17+ (or Java 11 if your project uses it)
Maven 3.6+

Testing
Unit tests are included with JUnit 5.

Clone Repository
git clone github.com/maa-z?tab=packages&repo_name=passwordValidationMaven
cd passwordValidationMaven

Build
mvn clean install

RUN 
--------------
main 
mvn Run 'main'

test
mvn Run "PasswordValidatorTest"




Design Decisions
Mandatory Length Rule: Even if other conditions pass, a short password is always rejected.
Exception-Driven Validation: Each rule failure provides a clear exception for debugging or logging.
Configurable Thresholds: AppConfig allows easy changes to minimum length or required conditions.
Extensible Structure: New rules (e.g., special characters, disallowed words) can be added in the validator package.