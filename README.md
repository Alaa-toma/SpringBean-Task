# Spring Bean Lifecycle & Scope Explorer

A Spring Boot app that demonstrates bean scopes: Singleton, Prototype,
Request and Session.

## How to run

    .\mvnw.cmd spring-boot:run

Then open: http://localhost:8080/api/scope-demo
and : http://localhost:8080/api/greeting

## Project structure

- `bean/` : ApplicationInfo, UserSession, RequestTracker, UserPreferences, Ticket
- `service/` : ScopeDemoService, GreetingService
- `controller/` : ScopeDemoController, WelcomeController
- `config/` : ApplicationConfig (@Bean definitions)
- `dto/` : ScopeDemoResponse

## Observation table

| Experiment | ApplicationInfo | UserSession | RequestTracker | UserPreferences |
|---|---|---|---|---|

| Request 1 (new session) | "14c06f41-4202-44b4-be3f-26e0067d1084" | "bac8c7a7-7281-4cce-a159-1db0eebd5f06" | "dfa13063-7e30-4930-a103-f4c7372ca5f7" | "393f7dc0-22ea-43d7-91e0-77651cdf17ed" |

| Request 2 (same session) | "14c06f41-4202-44b4-be3f-26e0067d1084" (same) | "3c7c41b9-5077-4c2d-8a57-823d08fece8f" (changed) | "99146d1a-3663-492b-b04e-9bc073ded058" (changed) | "393f7dc0-22ea-43d7-91e0-77651cdf17ed" (same) |

| Request 3 (new session) | "14c06f41-4202-44b4-be3f-26e0067d1084" (same) | "32d338a5-9f20-471a-ae30-26941d127836" | "9bb4b4dc-51a2-44b9-ad16-ccc9ee12b4ee" | "21e77d21-8ff8-4d00-9272-9dbecd535d6a" (changed) |

## Screenshots

### First request
![First request](screenShots/1-first%20Request.png)

### Same session (refresh)
![Same session](screenShots/2-%20same%20Session.png)

### New session (Incognito)
![Another session](screenShots/3-%20session%20changed.png)

### @Bean with prototype scope (Ticket)
![Greeting](screenShots/4-%20greeting%20&%20ticket.png)

### Console logs
![Console logs](screenShots/5-%20console.png)

## Q1: What happens when a prototype is injected into a singleton?
The prototype bean is created only once when the singleton bean is created and injected into it, to get a new Prototype bean every time could using ObjectProvider<> with getObject() that requests a prototype bean from Spring.

## Q2: Difference between @Component and @Bean
@component it used directly in java class then Spring automatically detects this class through component scanning and creates its bean, and manage it as soring bean.

@Bean is used on a method inside a configuration class to Call this method and register the returned object as a Spring Bean 



## Bonus: Why does Spring not call @PreDestroy on prototype beans?
spring does not manage the prototype-scoped beans complete lifecycle, spring creates the bean and do the initialization then give it to the application, it will closes with application cntext.