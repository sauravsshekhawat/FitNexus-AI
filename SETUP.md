# FitNexus AI - Setup Guide

## 🚀 Environment Setup

### 1. Java Installation

**Required**: Java 17 or higher

#### Windows
1. Download OpenJDK 17 from [Adoptium](https://adoptium.net/) or [Oracle](https://www.oracle.com/java/technologies/downloads/)
2. Install and set JAVA_HOME environment variable
3. Add Java to PATH

#### macOS
```bash
# Using Homebrew
brew install openjdk@17

# Or download from Adoptium
```

#### Linux
```bash
# Ubuntu/Debian
sudo apt update
sudo apt install openjdk-17-jdk

# CentOS/RHEL
sudo yum install java-17-openjdk-devel
```

### 2. Maven Installation

**Required**: Maven 3.6+

#### Windows
1. Download Maven from [Apache Maven](https://maven.apache.org/download.cgi)
2. Extract to a directory (e.g., `C:\Program Files\Apache\maven`)
3. Set MAVEN_HOME environment variable
4. Add Maven bin directory to PATH

#### macOS
```bash
# Using Homebrew
brew install maven
```

#### Linux
```bash
# Ubuntu/Debian
sudo apt install maven

# CentOS/RHEL
sudo yum install maven
```

### 3. MySQL Installation

**Required**: MySQL 8.0+

#### Windows
1. Download MySQL Installer from [MySQL](https://dev.mysql.com/downloads/installer/)
2. Install MySQL Server and MySQL Workbench
3. Create database: `CREATE DATABASE fitnexus_ai;`

#### macOS
```bash
# Using Homebrew
brew install mysql
brew services start mysql
```

#### Linux
```bash
# Ubuntu/Debian
sudo apt install mysql-server
sudo systemctl start mysql
sudo systemctl enable mysql
```

### 4. IDE Setup

#### IntelliJ IDEA (Recommended)
1. Download [IntelliJ IDEA Community](https://www.jetbrains.com/idea/download/)
2. Import project as Maven project
3. Install Lombok plugin
4. Enable annotation processing

#### Eclipse
1. Download [Eclipse IDE for Enterprise Java Developers](https://www.eclipse.org/downloads/)
2. Import as Maven project
3. Install Lombok plugin

#### VS Code
1. Install [VS Code](https://code.visualstudio.com/)
2. Install Java Extension Pack
3. Install Lombok extension

## 🔧 Configuration

### Database Configuration
Update `src/main/resources/application.yml`:
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/fitnexus_ai?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true
    username: your_mysql_username
    password: your_mysql_password
```

### JWT Configuration
The JWT secret is already configured in `application.yml`. For production, change this to a secure random string.

## 🚀 Running the Application

### 1. Build the Project
```bash
mvn clean install
```

### 2. Run the Application
```bash
mvn spring-boot:run
```

### 3. Verify Installation
- Application starts on: `http://localhost:8080/api/v1`
- Health check: `http://localhost:8080/api/v1/health` (if implemented)

## 🧪 Testing

### Run Tests
```bash
mvn test
```

### Run with Profile
```bash
# Development profile
mvn spring-boot:run -Dspring-boot.run.profiles=dev

# Production profile
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

## 🔍 Troubleshooting

### Common Issues

#### 1. Java Version Mismatch
**Error**: `java.lang.UnsupportedClassVersionError`
**Solution**: Ensure Java 17+ is installed and JAVA_HOME is set correctly

#### 2. Maven Not Found
**Error**: `mvn: command not found`
**Solution**: Install Maven and add to PATH

#### 3. Database Connection Failed
**Error**: `Communications link failure`
**Solution**: 
- Check MySQL service is running
- Verify database credentials
- Ensure database exists

#### 4. Port Already in Use
**Error**: `Port 8080 is already in use`
**Solution**: Change port in `application.yml` or stop other services

#### 5. Lombok Issues
**Error**: `Cannot find symbol` for Lombok annotations
**Solution**: 
- Install Lombok plugin in IDE
- Enable annotation processing
- Clean and rebuild project

### Environment Variables
Set these environment variables if needed:
```bash
# Windows
set JAVA_HOME=C:\Program Files\Java\jdk-17
set MAVEN_HOME=C:\Program Files\Apache\maven
set PATH=%PATH%;%JAVA_HOME%\bin;%MAVEN_HOME%\bin

# macOS/Linux
export JAVA_HOME=/usr/lib/jvm/java-17-openjdk
export MAVEN_HOME=/usr/share/maven
export PATH=$PATH:$JAVA_HOME/bin:$MAVEN_HOME/bin
```

## 📚 Next Steps

After successful setup:
1. Test the API endpoints using Postman or similar tool
2. Review the API documentation in README.md
3. Start building the frontend application
4. Implement additional features as needed

## 🆘 Getting Help

- Check the logs in the console for detailed error messages
- Review Spring Boot documentation
- Create an issue in the repository
- Contact the development team
