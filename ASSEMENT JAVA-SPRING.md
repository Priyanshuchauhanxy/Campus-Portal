&#x20;                                                   **ASSEMENT JAVA-SPRING**



**1.Explain the flow of a request in Spring MVC from JSP form to Controller to**

**database and back to view.**

**->**  JSP → DispatcherServlet → Controller → Service → Repository/DAO → Database → Repository → Service →

&#x20;   Controller → ViewResolver → JSP → Browser 

&#x09;

* JSP Form:-The user fills the form in a JSP page and clicks the Submit button.



* DispatcherServlet:-The request first reaches the DispatcherServlet.DispatcherServlet is the Front Controller

&#x20;of Spring MVC. It receives the request and finds the appropriate Controller method to handle it.



* Controller:-The Controller receives the request and form data.The Controller generally handles the request

&#x20;and delegates business logic to the Service layer.



* Service Layer:-The Service layer contains the business logic.



* Repository/DAO:-The Repository or DAO communicates with the database.If Spring Data JPA is used, repository.save()

&#x20;internally uses JPA/Hibernate to perform the database operation.



* Database:-The data is stored in the database.After the operation is completed, the result comes back through the 

same layers:



* Controller Returns View:-After successful processing, the Controller returns a logical view name.



* ViewResolver:-The DispatcherServlet sends the logical view name to the ViewResolver.The ViewResolver maps the logical

&#x20;name to the actual JSP file.



* JSP View:-The JSP page is rendered and converted into HTML.



* Response to Browser:-Finally, the generated HTML response is sent back to the browser, and the user sees the result.



&#x20;

**2.Explain IoC (Inversion of Control) and Dependency Injection in Spring.**

\->Ioc is a design principal in a spring framework , it manages control of object creation/manages , configuration and 

&#x20;  bean life cycle . it transferred from developer to spring framework container.



&#x20; - Dependency Injection : It help create object automatically by ioc , instead of we creating manaually.



**3. Differentiate between BeanFactory and ApplicationContext.**

**->** BeanFactory is the basic IoC container, whereas ApplicationContext is an advanced IoC container that extends 

&#x20; BeanFactory and provides additional features like events, i18n, AOP integration, and automatic bean post-processing.



4\. **Explain how JdbcTemplate simplifies JDBC operations.**

\-> It simply database operation by reducing boilet plate code , it automatically manages connection , statements , result

&#x20;  set , and exception handling.Devloper mainly need to provide sql query and required parameters.



**5. Explain the role of DispatcherServlet in Spring MVC**.

&#x20;-> It is also called front controller of spring mvc. it receives all incoming https request then it decide which controller

&#x20;   can handle each request.



**6. Explain constructor injection vs setter injection.**

\-> Contructor injection provides  by parameter , while setter injection provides dependencies by setter method.

&#x20;  Contructor injection mainly used for  mandatory dependencies cuz The object cannot be properly created without its

&#x20;  required dependencies,whereas setter injection is mainly for optional or changeable dependencies**.**



