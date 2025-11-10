# EmployeePMS (prototype)

This is a small prototype Employee Performance Management System using JSF + JPA (Hibernate) + CDI.

Features included:
- Multi-page JSF navigation: Login → Dashboard → Add Employee → Performance Review
- JPA entities for Employee and PerformanceReview
- Hibernate as JPA provider (in-memory H2 DB for development)
- JSF Converters (salary, role) and Validators (rating)
- CDI event fired when a review is submitted; NotificationService observes it
- Search/filter sample using Criteria API in `EmployeeRepository`

How to run (development):
1. Build WAR:

```powershell
mvn clean package
```

2. Run with Jetty (maven plugin included in pom):

```powershell
mvn jetty:run
```

Open http://localhost:8080/EmployeePMS/

Notes:
- This is a minimal prototype to demonstrate integration patterns. For production, wire up proper security, use a persistent DB, improve error handling, and integrate front-end components (PrimeFaces, Bootstrap) for better UI.

Database (connecting to external SQL)
-----------------------------------
By default the project uses an in-memory H2 DB (convenient for development). To connect to a real SQL database (MySQL), follow these steps.

1) Add the JDBC driver dependency to `pom.xml` (example for MySQL):

```xml
<dependency>
	<groupId>mysql</groupId>
	<artifactId>mysql-connector-java</artifactId>
	<version>8.0.33</version>
</dependency>
```

2) Update `src/main/resources/META-INF/persistence.xml` to point to your MySQL DB and set the dialect. Example snippet for MySQL 8:

```xml
<property name="javax.persistence.jdbc.driver" value="com.mysql.cj.jdbc.Driver"/>
<property name="javax.persistence.jdbc.url" value="jdbc:mysql://localhost:3306/employeepms?useSSL=false&serverTimezone=UTC"/>
<property name="javax.persistence.jdbc.user" value="dbuser"/>
<property name="javax.persistence.jdbc.password" value="s3cret"/>

<property name="hibernate.dialect" value="org.hibernate.dialect.MySQL8Dialect"/>
<!-- Use 'update' for development; use 'validate' or remove for production -->
<property name="hibernate.hbm2ddl.auto" value="update"/>
```

3) Create the database in MySQL and set proper charset/collation:

```sql
CREATE DATABASE employeepms CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

4) Restart the application. With `hibernate.hbm2ddl.auto=update` Hibernate will create/update tables automatically during development.

Security note: do not keep DB credentials in VCS; use environment variables, an external config file or a secrets manager for production.

Recommended: read DB settings from environment variables and inject into `persistence.xml` or construct `EntityManagerFactory` programmatically so credentials aren't stored in source. If you want, I can:

- Add the `mysql-connector-java` dependency to `pom.xml` (opt-in).
- Add a tiny `DbConfig` utility to read connection info from environment variables and programmatically build the persistence properties.

