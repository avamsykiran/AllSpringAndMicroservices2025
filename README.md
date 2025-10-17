Lab SetUp
-----------------------------------------------------------

    Base Line
        JDK 17 or above
        Spring Framework 5 or above
        Spring Boot 3.5.x

    IDE
        Spring Tool Suite  

Java SE 8
---------------------------------------------------------------------------

    Exceptions      CHECKED vs UN_CHECKED

                    CHECKED exceptions are handled because they can not be avoided.
                    UN_CHECKED exceptions are never handled but avoided through dfensive programming.

                        public class EmployeeServiceImpl {                            

                            public String getSkillAt(int skillIndex,Employee emp) {
                                
                                if(emp!=null){ //avoiding NullPointerException (need not handling it)
                                    if(emp.getSkills()!=null) { //avoiding NullPointerException 
                                        //avoiding ArrayIndexOutOfBoundsException
                                        if(emp.getSkills().length > skillIndex && skillImdex > -1) {
                                            return emp.getSkills()[skillIndex];
                                        }
                                    }
                                }

                                return null;
                            }
                        }

    Generics 
                    public class Swapper<T> {
                        public void doSwap(T a,T b){
                            T temp = a;
                            a = b;
                            b= temp;
                        }
                    }

                    WildCards in Generics ??

                        ? extends Employee         Upper Bound      allows Employee and all of it's sub-types
                        ? super String             Lower Bound      allows String and all of it's super-types
                        ?                          UnBounded        allows anything.

    
Dependency Injection
-------------------------------------------------------

    Dependency      if a an objects's method needs to invoke method of another to complete a task, then the 
                    first is said to be dependent on the second. 

                    Controllers need to invoke Services
                    Services need to invoke Repositories ..etc.,

                    Controllers depend on Service and Services depend on Repositories.

                    interface EmployeeRepo{
                        Employee save(Emplopyee emp);
                    }

                    class EmployeeRepoJdbcImpl implements EmployeeRepo {
                        public Employee save(Emplopyee emp){
                            //..using jdbc api...
                        }
                    }

                    class EmployeeRepoJpaImpl implements EmployeeRepo {
                        public Employee save(Emplopyee emp){
                            //..using jpa api...
                        }
                    }

                    interface EmployeeService{
                        Employee validateAndSave(Emplopyee emp);
                    }

                    class EmployeeServiceImpl implements EmployeeSerive {

                        private EmployeeRepo repo;

                        public EmployeeServiceImpl(){
                            //this.repo = new EmployeeRepoJdbcImpl();
                            this.repo = new EmployeeRepoJpaImpl();
                        }

                        public Employee save(Emplopyee emp){
                            //code for validation
                            return repo.save(emp);
                        }
                    }

    Injection   is about providing the dependencies into a class from outside.

                    class EmployeeServiceImpl implements EmployeeSerive {

                        private EmployeeRepo repo;

                        public EmployeeServiceImpl(){
                            
                        }
                        
                        public EmployeeServiceImpl(EmployeeRepo repo){                            
                            this.repo = repo;
                        }

                        public void setRepo(EmployeeRepo repo){
                            this.repo = repo;
                        }

                        public Employee save(Emplopyee emp){
                            //code for validation
                            return repo.save(emp);
                        }
                    }

                    if the dependency provided through constructor - constructor injection
                    if the dependency provided through setter - setter injection
                    if the dependency provided through field - field injection

    Inversion of Control

        is a technique where the application will outsource the responsibility
        of managing objects and their dependency injection to another piece of software.

        Containers      a contianer is the one that create and manages the lifecycle of
                        objects and their dependency injections.

        Components      any class whose objects are being managed by the container is called
                        a component

        Beans           an object that being created and managed by container is called a bean.

Spring Framework
------------------------------------------------------------------------------------------------------

    is a nut-shell of a lot of modules each designed to support a specefic feature of an Enterprise Level
    Application (distributed applications like web-apps, rest-api ...etc)

    Modules
        Spring Core             it is a basic minimum support for all other spring modules.

        Spring Beans            offers BeanFactory - a container for IoC
        Spring Context          offers ApplicationContext - a better container for IoC
        Spring EL               Spring Expression Language - used to handle bean injection expressions
        
        Spring Boot             offers auot-config, and rapid application developmnet.
        
        Spring Data JDBC        offers dynamically aupot-implemented jdbc based repositories
        Spring Data JPA         offers dynamically aupot-implemented jpa based repositories
        Spring Data Redis ..etc offers dynamically aupot-implemented no-sql based repositories for Radis

        Spring Web              offers support for dynamic web applications and rest-api

        Spring Test             offers support for automated testing of any spring based application

        Spring Security         offers support for Authentication and Autherization        

        Spring Batch            offers support for batch-processing of jobs

        Spring AOP              offers aspect oriented programming

S.O.L.I.D Principles
------------------------------------------------------------------------------------------------------

    Single Responsibility Principle
        Each component is expected to host only one type of a task. So that
        it will have onlhy one reason to change.

        Multi-Layer arch is to promote 'S'.
                                
                                Single Resposibility
        Repositories / DAO      persistence logic
        Service                 bussiness logic (like computations and validations)
        Controller              flow logic  (handling reqs and resps)

    Open-Closed Principle
        Each component msut be closed for modifiaftion and msut be open for extension. Component
        msut allow new features to be added without allowing modification to the exizting working code.

        Ver 1.0 basic impl
            interface EmployeeService {
                Employee save(Employee emp);
            }

            class EmployeeServiceImpl implements EmployeeService {
                private EmployeeRepo repo;

                public EmployeeServiceImpl(EmployeeRepo repo){
                    this.repo=repo;
                }

                public Employee save(Employee emp){
                    return repo.save(emp);
                }
            }

        Ver 2.0 add validations
            
            class EmployeeServiceValidationsImpl extends EmployeeServiceImpl {
                
                public EmployeeServiceValidationsImpl(EmployeeRepo repo){
                    super(repo);
                }

                private boolena isValid(Employee emp){
                    boolena allOk = true;
                    //valdiation algorithm goes here
                    return allOk;
                }

                public Employee save(Employee emp){
                    if(isValid(emp)) {
                        super.save(emp);
                    }
                    return null;
                }
            }

    Liskov Substitution Principle
        An object of a component must be replacable by the object of its sub-class. All
        features offered by a componnet must be offered by any of its sub-class in addition to
        its added-features.

        In java, this is a default behaviour

    Interface Segregation Principle
        A client should never be forced to depend on interfaces that they do not use.
        'client' refers to a class that implements an interface or a class that uses an interface.
        Rather than defining a general purpose interface , it is always recomended to create smaller client-spefici interfaces.

        interface Shape {
            double getArea();
            double getPerimeter();
            double getVolum();
        }

        class Rectangle implements Shape {
            //is being forced to implement 'getVolum' which is actually never used on it.
        }

        class Circle implements Shape {
            //is being forced to implement 'getVolum' which is actually never used on it.
        }

        class Cuboid implements Shape {
            //here all the functions are relavent
        }
        
        class Cylinder implements Shape {
            //here all the functions are relavent
        }

        //corrected way is 

        interface Shape2D {
            double getArea();
            double getPerimeter();        
        }

        interface Shape3D extends Shape2D {
            double getVolum();
        }

        class Rectangle implements Shape2D {
            
        }

        class Circle implements Shape2D {
            
        }

        class Cuboid implements Shape3D {
            
        }
        
        class Cylinder implements Shape3D {
            
        }

    Dependency Inversion Principle
        A high level module never should depend on a lowe-level module, instead both shall
        depend on abstraction.

        Multi-Layer Arch supports this principle

        Each dependent layer depends on the interface of the cosuming layer but not on the implementation
        class directly. 

        For example, Service layer uses the interface in the Rpo layer not he impl class of the repo layer.

Inversifon Of Control using Spring Context
------------------------------------------------------------------------------------

    Spring Context provides ApplicationContext as a container. ApplicationContext will
    create beans and mange their life cycle and also does the dependency injection.

    Bewan Configuration is about informing the Contaienr, list of
    Components and their inter-dependencies, for the Container to do IoC.

        (a) Xml Based Config
        (b) Annotation Based Config
        (c) Java Based Config

    Annotation Based Config

        We use annotation to mark the Component classes and Beans and their dependencies.

        @Configurtion           is used to mark a class as a configuration class.
                                a configuration class is used to supply config related
                                customizations or a starting-point for a Container.

                                @Configuration
                                public class MyConfig {

                                }

        @Component              is marked on a class whose objects (benas) must be created and 
                                managed by the conrtiner. This annotation has many derived annotations
                                to increase contextuality and readbility like

                                    @Repository
                                    @Controller
                                    @Service
                                    @Advice
                                    @ControllerAdvice
                                    @RestController
                                    @RestControllerAdvice
                                        ....etc.,

                                @Component annotation and all of its derived annotation take 
                                a String parameter as an id of the bean being created. if no
                                such param is supplied, the camel-case of the ClassNAme is 
                                taken as bean-id.

                                @Component
                                public class WelcomeUI {

                                }

                                @Component('menu')
                                public class MenuUI {


                                }

                                'welcomeUI' is the bean id for bean being created for 'WelcomeUI' class
                                'menu' is the bean id for bean being created for 'MenuUI' class

        @ComponentScan          annotation is applied on the configuration class and takes
                                the name of the base-package that and its sub-packages shall be 
                                scanned by the contianer to identify the components.

                                @Configuration
                                @ComponentScan("com.cts.myapp")
                                public class MyConfig {

                                }

        @Autowired              is used to perform dependency injection.

                                @Service
                                public class SomeServiceImpl {
                                    @Autowired
                                    private SomeRepo rep;   //field injection
                                }

                                @Service
                                public class SomeServiceImpl {
                                 
                                    private SomeRepo rep;   
                                    
                                    @Autowired //constructor injection
                                    public SomeServiceImpl(SomeRepo rep){
                                        this.rep=rep;
                                    }
                                }

                                @Service
                                public class SomeServiceImpl {                                    
                                    private SomeRepo rep;   

                                    @Autowired //setter injection
                                    public void setRep(SomeRepo rep){
                                        this.rep=rep;
                                    }
                                }

                                autowiring byType
                                    this is the default mechanisim
                                    the bean is wired to a field if they have the sme data-type

                                autowiring byName                                    
                                    the bean is wired to a field if they have the same name, or
                                    can be exclsively matched with @Qualifier

        @Scope                  is used to control the scope of a bean, we can set the scope to
                                    a. singleton   default, the same bean is supplied everytime it is reqeusted for
                                    b. prototype   the a new bean is supplied everytime it is reqeusted for
                                    c. reqeust     available only in WebApplicationContext, a bena is created each 
                                                   time a new req comes
                                    d. session     available only in WebApplicationContext, a bena is created each 
                                                   time a new session gets created

    
    Java Based Config

        is used to create and register beans of in-built classes or thrid party classes (that the
        developer/application do not own) into the container. Then the container will now be able to
        manage the life cycle and dependency injection.

        @Configuration
        public class BeanConfig {

            @Bean
            Scanner kbin(){
                return new Scanner(System.ion);
            }
        }
                                
    Externalized Configuration

        this is about injecting values into bean-fields from an external text file (either .properties / .yaml).

        resources/application.properties

            app.title=My First Spring Application
            app.admin.name=Vamsy
            app.admin.mobile=9999999999
            app.admin.mailId=Vamsy.Kiran@cognizant.com

        resources/application.yaml

            app:
                title: My First Spring Application
                admin:
                    name: Vamsy
                    mobile: 9999999999
                    mailId: Vamsy.Kiran@cognizant.com

        @Configuration
        @ComponentScan("com.cts.myapp")
        @PropertySource("classpath: application.properties")
        public class BeanConfig {

            @Bean
            Scanner kbin(){
                return new Scanner(System.ion);
            }
        }
        
        @Component
        public class WelcomeUI {

            @Value("${app.title}")
            private String appTitle;

            //...............
        }

        @Service
        @ConfigurationProperties(prefix = "app.admin")
        public class AdminDetailsServiceImpl {

            private String name;
            private String mobile;
            private String mailId;

            //.........
        }

AutoConfiguration using Spring Boot
---------------------------------------------------------------------------

    Spring Boot is a Spring Framework module that offers
        (a) AutoCofnig,.        the bare minimum configuration requried for each Spring Module is 
                                present already when that module is included on a psring boot application.
                                For this, Spring Boot Applications use -starter- dependencies.

        (b) Embeded Servers     All enterprise apps like Web-Apps, rest-api's ..etc need not be now hosted on
                                any application-server or web-server as the spring boot embeds a server on such
                                apps. So that these apps can be executed as stand-alone apps or 
                                server-less apps.

    A Spring Boot application orelse called Spring Starter Project can be created using
        (a) SpringInitlzer      https://start.spring.io
        (b) Spring Tool Suite
        (c) Spring Boot CLI

    The main application class of a Spring Boot App is marked with @SpringBootApplication
    @SpringBootApplication = @Configuration + @EnableAutoConfig

    @EnableAutoConfig
        1. takes the current package as base package (@ComponentScan is no more needed)
        2. takes 'application.proeprties' / 'application.yaml' / 'bootstrap.properties' / 'bootstrap.ymal'
            as the external confioguaration files (@PropertySource is no more needed)
        3. perform any other configs, recommended by the included spring-modules

    SpringApplication
        This is aSpring Boot class used to bootstrap and launch a spring application.
        it has a static method 'run' that takes the application class as an argument.
            the run method
                1. Creates the best suited ApplicationContext based on the modules included
                2. The ApplicationContext will scan for the components and beans. And AutoConfig happens.
                3. All the CommandLineRunner interface implementation class , if any, are executed
                4. The embed server, if any, is launched.

Assignment # 1
---------------------------------------------------------------------------------------------

    Develop a Spring Boot Starter Project that execute menu-driven CRUD operations on a Student Record.
        Group-Id:       com.cts
        Artifact-Id:    student-console-app

        com.cts.studentapp
            class StudentConsoleApp.java
        com.cts.studentapp.model
            class Student.java            studId,fullName,courseName,fee
        com.cts.studentapp.service
            interface StudentService.java   shall offer methods for adding,deleting and retriving studetn records
            class StudentServiceImpl.java   have a List<Student> that acts a hypotheical store for student records and
                                            shall implement the StudentService interface
        com.cts.studentapp.ui
            class StudentUI.java            implement CommandLineRunner
                                            and perform a menu-driven operations for adding, deleting, retrive and print ,
                                            until the user chooses to quit.

Spring Data JPA
----------------------------------------------------------------------------------------------

    ORM - Object Relational Mapping

    JPA is a ORM specification in JavaEE.

    Hibernate, EclipseORM ..etc are a few popular implementation providers of JPA

    Spring Data JPA is a dynamic JPA Repositories auto-implementor.

    CrudRepository
        |- JpaRepository<E,IDType>
            E save(E)
            boolean existsById(ID)
            void deleteById(ID)
            List<E> findAll()
            Optional<E> findById(ID)

    @Entity
    @Table(name="emps")
    public class Employee{

        @Id
        @GeneratedValue
        private Long empId;
        private String fullName;
        private Double salary;
        private String mailId;

        //constructors, getters, setters ....etc
    }

    public interface EmployeeRepo extends JpaRepository<Employee,Long> {

        List<Employee> findAllByFullName(String fullName);
        Optional<Employee>  findByMailId(String mailId);
        boolean  existsByMailId(String mailId);

        @Query("SELECT e FROM Employee WHERE e.salary BETWEEN :lowerLimit AND :upperLimit")
        List<Employee> findAllWithinSalaryRange(Double lowerLimit,Double upperLimit);

    }

    
Assignment # 2
---------------------------------------------------------------------------------------------

    Develop a Spring Boot Starter Project that execute menu-driven CRUD operations on a Student Record
    using Spring Data JPA for Repositories

        Group-Id:       com.cts
        Artifact-Id:    student-console-app

        com.cts.studentapp
            class StudentConsoleApp.java
        com.cts.studentapp.model
            class Student.java            studId,fullName,courseName,fee
        com.cts.studentapp.repos
            interface StudentRepo.java      use spring data jpa
        com.cts.studentapp.service
            interface StudentService.java   shall offer methods for adding,deleting and retriving student records
            class StudentServiceImpl.java   consume the repo for crud operations
        com.cts.studentapp.ui
            class StudentUI.java            implement CommandLineRunner
                                            and perform a menu-driven operations for 
                                            adding, deleting, retrive and print ,
                                            until the user chooses to quit.

Assignment # 3
---------------------------------------------------------------------------------------------
    To Assignment#2 , add the below features,
        (a) accept a student name and print all the records with that name
        (b) accept a courseName and print all the studetns opting that course
        (c) accept a range of fee and print all the studetns that pay a fee with in that range.

Assignment # 4
---------------------------------------------------------------------------------------------
    To develop a hr-console-app with the below assumptions
        (a) We have two entities Dept and Emp.
        (b) Dept has deptId, deptName as fields
        (c) One Dept has multiple Emps
        (d) And Emp has empId,fullName,mobileNumber,mailId and salary as fields
    The features required are
        (a) Create, Retrive And Delete Depts
        (b) Create, And Delete Emps
        (c) Retrive Employees given a deptName
        (c) Retrive Employees given a mailId

REST API using Spring Web On Spring Boot
---------------------------------------------------------------------------------------------

    REST api
        REpresentational State Transfer is an light-weight more standard
        alternate for SOAP web-services.

    Web Service is a method hosted on a public platform to be invoekd from
    any remote client. Java supports two types of web-service
        (a) SOAP    that which cna be invoekd via SOAP protocol
        (b) REST    that which can be invoekd via HTTP protocol

    As REST api is consuemd on HTTP protocol, it offers
        (a) a large variety of media like json, xml, bianry ..etc., unlike SOAP that supports only XML
        (b) coems with built-in standard statuc communciation via http-status-codes
        (c) comes with built-in http-methods like get, put, post ..etc., that enable to 
            map different CRUD operations using the same urlEndPoint

                                                                StatusCode      StatusCode      StatusCode
    Operation       EndPoint            ReqBody     RespBody    OnSuccess       OnClientFailure OnServerFailure 
    ----------------------------------------------------------------------------------------------------------------------
    CREATE          /resources          res.json    res.json    201-CREATED     400-BAD REQUEST 500-INTERNAL SERVER ERROR
    UPDATE          /resources/{id}     res.josn    res.json    202-ACCEPTED    400-BAD REQUEST 500-INTERNAL SERVER ERROR
    DELETE          /resources/{id}     NA          NA          204-NO CONTENT  404-NOT FOUND   500-INTERNAL SERVER ERROR
    RETRIVE ALL     /resources          NA          res[].json  200-OK          NA              500-INTERNAL SERVER ERROR
    RETRIVE By ID   /resources/{id}     NA          res.json    200-OK          404-NOT FOUND   500-INTERNAL SERVER ERROR

    Spring Web Module

        Multi-Layer-Arch    
            |<- Model-View-Controller Arch
                    |<- Single-FrontController Arch

        Multi-Layer-Arch    

            Database    <---JDBC---> DAO <---model----> Service  <----model----> UI (UserInterface)

        Model-View-Controller Arch        

            Database <-ORM-> ORMProvider <-Entities-> Repos <-model-> Service  <--model-> Controllers <---REQ--- CLIENT
                                                                                                |                   ↑
                                                                                                |                   |
                                                                                                model               |
                                                                                                |                   |
                                                                                                ↓                   |
                                                                                                View(s) ----------> |

            Controlelrs are Servlets

        Single-FrontController Arch

        Database <-ORM-> ORMProvider <-Entities-> Repos <-model-> Service  <--model-> Controllers <--model--> FrontController <-REQ-- CLIENT
                                                                                                                    |                   ↑
                                                                                                                    |                   |
                                                                                                                    model               |
                                                                                                                    |                   |
                                                                                                                    ↓                   |
                                                                                                                    View(s) ----RESP--> |


            Controllers are POJO classes are marked with @Controller and that has action-methods mapped by @RequestMapping

            FrontController is a built-in servlet called DispatcherServlet that 
                (1) receives a req and extracts information like path, params , and req-body
                (2) invokes the action-method that is mapped to the extracted path and passes 
                    the data like req-body or params to that method
                (3) when the method returns an object of ModelAndView, it identifies a view from
                    the available VIEWS based on the viewName and shares the model with the view
                (4) the view then renders or generates html-content dynamically and shares it as a response with the client.

            
        Single-FrontController REST - Arch

        Database <-ORM-> ORMProvider <-Entities-> Repos <-model-> Service  <--model-> Controllers <--model--> FrontController <-REQ-- CLIENT
                                                                                                                    |                   ↑
                                                                                                                    |                   |
                                                                                                                    | ---RESP (model)-> |


            Controllers are POJO classes are marked with @RestController and that has action-methods mapped by @RequestMapping or
            any of its derived annotations like @GetMApping, PostMApping, @PutMapping or @DeleteMapping

            FrontController is a built-in servlet called DispatcherServlet that 
                (1) receives a req and extracts information like path, params , and req-body
                (2) invokes the action-method that is mapped to the extracted path and passes 
                    the data like req-body or params to that method
                (3) when the method returns an object of ResponseEntity (is an encapsulation of model and http-status),
                    that ResponseEntity is wrapped as body of a resposne and is sent to the client.

        Annotations 

            @RestController             =   @Controller + @ResponseBody
            @RequestMapping
                | <- @GetMapping
                | <- @PutMapping
                | <- @PostMapping
                | <- @DeleteMapping

            @PathVariable
            @RequestBody

            @RestControllerAdvice
            @ExceptionHandler
            
            @Valid

Assignment # 5
---------------------------------------------------------------------------------------------
    To develop a hr-rest-api with the below assumptions
        (a) We have two entities Dept and Emp.
        (b) Dept has deptId, deptName as fields
        (c) One Dept has multiple Emps
        (d) And Emp has empId,fullName,mobileNumber,mailId and salary as fields
    The features required are
        (a) CRUD on Depts
        (b) CRUD on Emps
        (c) Retrive Employees given a deptName
        (d) Retrive Employee given a mailId
        (e) Retrive Employees given a range of salary (eg end points)
                /employees?minSalary=5000                   shall retrive a list of employees earning 5000 or more
                /employees?maxSalary=5000                   shall retrive a list of employees not earning more than 5000
                /employees?minSalary=5000&maxSalary=20000   shall retrive a list of employees not earning between 5000 and 20000

Swagger
---------------------------------------------------------------------------------------------
    Swagger (now largely referred to in conjunction with the OpenAPI Specification) in Spring Boot provides a powerful way to document, visualize, and interact with RESTful APIs. It automates the generation of API documentation, offering a user-friendly interface (Swagger UI) for developers to understand and test API endpoints.

     <dependency>
        <groupId>org.springdoc</groupId>
        <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>    
    </dependency>

    Automatic Configuration: 
        Springdoc OpenAPI often provides automatic configuration, eliminating the need for explicit @EnableSwagger2 annotations used in older Swagger versions.

    Accessing Swagger UI: 
        After including the dependency and running your Spring Boot application, you can usually access the Swagger UI in your browser at an address like http://localhost:8080/swagger-ui.html or http://localhost:8080/swagger-ui/index.html. The exact path might vary slightly depending on the Springdoc version and any custom configurations.

    API Documentation Generation: 
        Swagger automatically scans your Spring Boot controllers and their methods, extracting information about the API endpoints, HTTP methods, request parameters, response types, and more.

    Customization and Enhancements: 
        You can enhance the generated documentation by using annotations provided by Springdoc OpenAPI (e.g., @Operation, @ApiResponse, @Parameter) on your controllers and methods to add details like descriptions, examples, and response codes. You can also configure the OpenAPI bean to customize overall API information like title, version, and license.

    Interactive Testing: 
        The Swagger UI allows you to directly interact with your API endpoints, sending requests and viewing responses within the browser, which is valuable for testing and development.

Spring Profiles
---------------------------------------------------------------------------------------------
    A profile indicates a set of beans or properties to be activated only for
    a particular phase of the project (staging / dev/ prod ...etc)

    To activate a profile
        
        (a) while executing a spring boot app jar file
            java -jar my-app.jar -Dspring.profiles.active=dev

        (b) in application.properties
                spring.profiles.active=dev

    Profile specific properties files

        application.properties          is used irrespective of a profile (default props file)
        application-prod.properties     is used when spring.profiles.active=prod
        application-dev.properties     is used when spring.profiles.active=dev

        if a property appeares both in default properties file and profile-specfic properties file,
        the profile specfic properties file will have the priority.

    Multiple Profile in the same application.proeprties file

        spring.application.name=App Name
        spring.profiles.active=dev
        #---
        spring.config.activate.on-profile=dev
        spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
        spring.datasource.url=jdbc:mysql://localhost:3306/db
        spring.datasource.username=root
        spring.datasource.password=root
        #---
        spring.config.activate.on-profile=prod
        spring.datasource.driver-class-name=org.h2.Driver
        spring.datasource.url=jdbc:h2:mem:db;DB_CLOSE_DELAY=-1
        spring.datasource.username=sa
        spring.datasource.password=sa

    @Profile annotation

        this is applied along with @Component or @Bean annotations

        @Service
        @Profile("dev")
        public class PincodeSearchServiceFileBasedImpl implements PincodeSearchService {

            public Location getLocationOf(String pincode){
                //write logic to read from a hypothical file of pincodes
                //and return the location
            }
        }

        @Service
        @Profile("prod")
        public class PincodeSearchServiceApiBasedImpl implements PincodeSearchService {

            public Location getLocationOf(String pincode){
                //write logic to call a govt postal api
                //and return the location
            }
        }

Spring Boot and Slf4j loggers
---------------------------------------------------------------------------------------------

    SLF4J (Simple Logging Facade for Java) 
        serves as a facade or abstraction layer for various logging frameworks in Java, such as Logback, Log4j, 
        and java.util.logging. In Spring Boot applications, SLF4J is the default and recommended logging facade, 
        providing a consistent API for logging without binding the application to a specific logging implementation. 

    Key Aspects of SLF4J Logging in Spring Boot:
        Abstraction Layer: 
            SLF4J provides a generic API for logging, allowing developers to write logging code that is 
            independent of the underlying logging framework. This enables easy switching between different 
            logging implementations (e.g., Logback to Log4j2) without altering the application's logging calls.

        Default Integration: 
            Spring Boot seamlessly integrates SLF4J, and by default, uses Logback as the underlying logging 
            implementation when using the Spring Boot starters. This means you typically don't need to add 
            explicit SLF4J or Logback dependencies unless you need advanced customizations or want to 
            switch to a different logging backend.

        Logger Creation: 
            You can obtain an SLF4J Logger instance in your classes using org.slf4j.LoggerFactory. A common 
            practice in Spring Boot is to use the @Slf4j annotation from Lombok, which 
            automatically generates the Logger field for you.

    Logging Levels: SLF4J supports various logging levels, including:
        logger.trace("")    TRACE: Highly granular information, often used for deep debugging.
        logger.debug("")    DEBUG: Detailed information for developers to diagnose issues.
        logger.info("")     INFO: General application progress and important events. This is the default level in Spring Boot.
        logger.warn("")     WARN: Potential problems that might not immediately cause errors but should be monitored. 
        logger.error("")    ERROR: Serious issues or failures that impact application functionality.
        
    Configuration: 
        Spring Boot provides a flexible way to configure logging, typically through 
        application.properties or application.yml. You can set the default logging 
        level for the entire application or for specific packages/classes.

        logging.level.root=INFO
        logging.level.com.example.myservice=DEBUG
        logging.file.name=my-app.log

    Structured Logging: 
        Spring Boot 3.4 and later versions offer out-of-the-box support for structured logging, allowing logs 
        to be emitted in machine-readable formats like JSON (e.g., Elastic Common Schema or Logstash format). 
        This enhances log analysis and integration with log management systems.

        logging.structured.format.console=ecs

Spring Actuator
---------------------------------------------------------------------------------------------
    actuator is a Spring Boot sub-project for monitoring and managing a spring starter project (spring boot app).
    actuator is a health and metrics monitoring tool.

    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-actuator</artifactId>
    </dependency>  

    /actuator                       this gives compelte analysis and lsit of indicators
    /actuator/health                show the application health status
    /actuator/info                  show the application general info
    /actuator/metrics               show the application and system performence metrics
    /actuator/beans                 show the list of beans configured
    /actuator/env                   show the environment variables list (or environment properties)
    /actuator/mappings              show the list of @ReqeustMappings
    /actuator/threaddumps           show the application thread dump
    /actuator/shurdown              shuts down the server gracefully.

Spring Boot Testing
----------------------------------------------------------------------

    Testing is to verify if the implemented code matches the expectated requirment.

    @SpringBootTest                 applied on integration test cases
    
    @AutoConfigureMockMvc           is used to crete mock mvc environemnt object that
                                    can send req's and receive resp's

    MockMvc                         is a class whose bean can be injected due to @AutoConfigureMockMvc.
                                    this class object can send req's and receive resp's,
                                    the following are the methods from MockMvc

                                    perform(method(url))        is used to send a req, method is get/put ..etc
                                    contentType                 is used to verify the incoming content type
                                    andExpect                   is an assert function to assert the resp
                                        status()                is used verify the resp status
                                        content()               extracts the resp body

    @TestConfiguration              is used to customize the config that injects
                                    only selected beans into the test class

    @MockBean                       is used to create a mock implementd bean to assist unit testing.

    @WebMvcTest                     is an alternate for @AutoConfigureMockMvc in unit tests.

    
Microservices
------------------------------------------------------------------

    is a eco-system of inter-dependent group of isolated rest-api's.

    Miroservices are designed to meet the limitations of Monolythic Approach

    Limitations of Monolythic Approach
    - Lack of Modular Scalability
    - Lack of space to acomidate multiple-technologies (interoparability)
    - Complete View of the application is required to manage and maintain.

    Pro's of Microservices
    As each services is an isolated deployment,
        + it can be individually scalled.
        + it can be developed in any technology irrespective of the other services
        + it can be managed and maintained independently

    Challenges in Developing Microservices
        1. Decompling 
        2. Inter-Service Communication
        3. Monitor
        4. Distributed Tracing
        5. Distributed Transactions

    MicroService Design Patterns
        Decoupling Design Patterns
            Decoupling by Domain
            Decoupling by Sub-Domain        
        Database Design Patterns
            Database Per Service
            Shared Database
            Saga Design Pattern
            CQRS (Commadn Query Responsibility Saggregation) Design Pattern
        Cross Cutting Design Patterns
            Discovery Service Design Pattern
            Circuit Breaker Design Pattern
            Externalized Configuration Design Pattern
            Load Blancing Design Pattern
        Integration Design Pattern
            API Gateway Design Pattern
            Distributed Tracing Design Pattern
            Aggregator Design Pattern
            Client Side Component Design Pattern

    Decoupling by Domain
        is where the monolythic design is broken into micro-services based on the regular modularity.
        each module of a monoluythic approach happens to be a micro-service.

        Eg: e-Commerce can have
                sales-service
                delivery-service
                inventory-service
                invoice-and-payment-service
                ewallet-service

    Decoupling by Sub-Domain
        deals with God-Classes. God-Classes are thsoe that appear in multiple micro-services. Now,
        it is suggested that these classes be defined bsed on the bounded-context. Bounded-Context means
        to pick up relevent fields of an entity in regard to the current-context (service).

        Eg: e-Commerce can have (Consumer can be a god-class)
                sales-service                   Consumer - cid, ordersList
                delivery-service                Consumer - cid, mobileNumber, address
                inventory-service               
                invoice-and-payment-service     Consumer - cid, invocesList, paymentsList
                ewallet-service                 Consumer - cid, currentBalance, transactionsList

    Discovery Service Design Pattern
        suggestes to maintain a discovery-service, whose responsibility is to
            1. record the ip-address and port-number of any new instcne of any service
            2. provide the list of ip-address and ports of a all the instances of a microservice
                when asked by another microservice

    Database Per Service Design Pattern
        suggestes to have one sperate databases for each micro-service. This is the recommended pattern
        for all green-field projects.

    Shared Database Design Pattern
        is where only one single database is shared by all micro-services in an eco-system, and this
        is used only in cases of working with a brown-field project where there's already an existing databse with
        real-time data that may not be dividable without compromising on the consuer's privacy.
    
    Aggregator Design Pattern
        is designed to provide one-request-multiple-services ideology. At times the client may need to 
        send different request to different services to gather information related to one single context.
        An aggregation services is generally proposed to recive only one requ4est from the cleint and it then
        gathers info from all other microservices and the aggregated data is reponsed to the client, saving the client
        from making multiple requests.

    API Gateway Design Pattern
        suggests to create a gateway micro-service that acts as a single point-of-contact to the api-clients,
        and all requests from the client are routed through gateway so that only the api-gatway is exposed and
        the remaining services in the ecossytem lay unexposed.

    Distributed Tracing Design Pattern
        a tracing server is set-up. This server shall receive information like logs, metrics from all
        the micro-services in the eco-system each time a request is being processed. The tracing-server will
        record the received information based on the unique id assigned to each request. This information
        can be later accessed to trace, debug, monitor and manage the micro-services in the eco-system.

    Client Side Load Balancing Design Pattern
        If a microserviceB wants to talk to microserviceA, then microserviceB is a client of microserviceA.
        If multiple instances of microserviceA are active, then load-balancer on microserviceB will pick up
        one instance of microserviceA to be contacted. This pick up happens based on a algorithm like
        round-robin ...etc.,

    Circuit Breaker Design Pattern
        is to provide a fall-back logic in case a microservice is down. 
        
        When a microserviceA is to be contacted by microserviceB and if microserviceA is down at 
        that point of time, microserviceB will fallback to a alternate logic and this state is called 
        open-circuit (or broken circuit). The circuit is remains open for a pre-declared thrushold of time.

        After the thrushold time, microserviceB will re-attempt to contact microserviceA and this state is called
        half-open circuit.

        In case, microserviceA is up by then, the cirucit is reestachlished and is called closed-circuit or if
        the microserviceA remain down, the ciorcuit continuos to be open and microserviceB will continue with the
        fallback logic.

    Externalized Configuration Design Pattern
        A configuration server is set up to supply the config-files like .properties or .yaml files to
        to each micro-service at the time of the start-up of an instance. This allows us to maintian
        all the config-files at a common repository and any change to the files will be automatically
        affected on the instances at a simple restart.

CaseStudy - Microservice Design and Archetecture
------------------------------------------------------------------------------------------

    BudgetTracker 
        High Level Requirements
        1. An AccountHolder has to register himself/herself with details like nmae, mobile number, mail id
        2. Each AccountHolder should be able to feed their spendings or earnings into the app. Details like
            TransactionAmount , TransactionType (CREDIT/DEBIT), TransactionDate, Purpose ..ets must be captured.
        3. When ever a transaction is recorded or modified or deleted, the curretnBalance of the AccoutnHolder
            shall be recomputed.
        4. A statement of transaction along with the total-earnings and total-spending and balance for
            a any given period of time mus tbe generated.
    
    Decouple (by Domain)
        profiles-service        support registraion of AccountHolders
        txns-service            support CRUD operation of transactions
        statement-servie        to generate statements for a givne period of time.
    
    Decouple (by Sub-Domain)
        profiles-service        support registraion of AccountHolders

            AccountHolder       Entity
                ahId            Long
                fullName        String
                mobile          String
                mailId          String

        txns-service            support CRUD operation of transactions

            AccountHolder       Entity
                ahId            Long
                txns            Set<Txn>
                currentBalacne  Double

            TxnType             Enum
                CREDIT
                DEBIT

            Txn                 Entity
                txnId           Long
                amount          Double
                header          String
                txnDate         LocalDate
                type            TxnType
                holder          AccountHolder
            
        statement-servie        to generate statements for a givne period of time.

            AccountHolder       Model
                ahId            long                
                fullName        String
                mobile          String
                mailId          String
                currentBalacne  double

            TxnType             Enum
                CREDIT
                DEBIT

            Txn                 Model
                txnId           long
                amount          double
                header          String
                txnDate         LocalDate
                type            TxnType
                
            Statement           Model
                startDate       LocalDate
                endDate         LocalDate
                holder          AccountHolder
                txns            Set<Txn>
                totalCredit     double
                totalDebit      double
                statementBal    double
    
    Archetecture
        |
        |- Core-Services
        |   | - profiles-service
        |   | - txns-service
        |   | - statement-service
        |
        |- Infra Structure
        |   |- discovery-service               spring-cloud-netflix-eureka
        |   |- gateway-service                 spring-cloud-gateway
        |   |- tracing-service                 zipkin
        |   |- config-service                  spring-cloud-config-server
        |
        |   |- Inter-Service Communciation     Open Feign
        |   |- Observability Stack
        |       |- Performence Monitoring      Actuator, Micrometer, Sleuth
        |       |- Log Aggregation             (ELK Stack) ElasticSearch, Logstash, Kibana
        |   |- Client Side Load Balancing      spring-cloud-load-balancer
        |   |- Circuit Breaker                 Reselience4j