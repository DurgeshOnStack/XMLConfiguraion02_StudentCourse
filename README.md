# 🎓 Student Course Management (Spring Core Project)

A simple **Spring Core (IoC Container)** based Java application that demonstrates **Constructor Injection** using XML configuration.

---

## 🚀 Project Overview

This project showcases how to use the **Spring Framework** to manage object creation and dependency injection between classes.

* A `Student` object depends on a `Course` object
* Dependencies are injected using **Spring XML configuration**
* Demonstrates **Inversion of Control (IoC)** and **Dependency Injection (DI)**

---

## 🛠️ Technologies Used

* Java
* Spring Core Framework
* XML Configuration
* Eclipse IDE

---

## 📂 Project Structure

```
StudentCourse/
│
├── src/
│   ├── com.nit.sbeans/
│   │   ├── Student.java
│   │   └── Course.java
│   │
│   ├── com.nit.main/
│   │   └── TestStudent.java
│   │
│   └── com.nit.config/
│       └── applicationContext.xml
```

---

## ⚙️ How It Works

### 1. Course Class

Represents course details like ID and name.

📄 Reference: 

---

### 2. Student Class

Contains student details and a reference to a `Course` object.

📄 Reference: 

---

### 3. Spring Configuration (XML)

Defines beans and injects dependencies using constructor injection.

📄 Reference: 

```xml
<bean id="c" class="com.nit.sbeans.Course">
  <constructor-arg value="25"/>
  <constructor-arg value="Java Developer"/>
</bean>

<bean id="s" class="com.nit.sbeans.Student">
  <constructor-arg value="25"/>
  <constructor-arg value="Raj"/>
  <constructor-arg ref="c"/>
</bean>
```

---

### 4. Main Class

Loads the Spring container and retrieves the bean.

📄 Reference: 

```java
Student s1 = (Student) ctx.getBean("s");
System.out.println(s1.displayStudentInfo());
```

---

## ▶️ How to Run

1. Clone the repository
2. Open the project in Eclipse
3. Ensure Spring libraries are added
4. Update XML file path if needed
5. Run `TestStudent.java`

---

## ✅ Sample Output

```
Student ID: 25
Student Name: Raj
Course:--
Course Id: 25
Course Name: Java Developer
```

---

## 🎯 Key Concepts Demonstrated

* Inversion of Control (IoC)
* Dependency Injection (Constructor-based)
* Spring Bean Configuration (XML)
* Loose Coupling between classes

---

## 📌 Future Improvements

* Switch to Annotation-based configuration
* Add multiple students & courses
* Integrate with database (Spring JDBC / JPA)
* Add REST API using Spring Boot

---

## 🤝 Contributing

Feel free to fork this repo and improve it. Pull requests are welcome!

---

## 📄 License

This project is open-source and free to use.

---

⭐ If this helped you, drop a star on the repo!
