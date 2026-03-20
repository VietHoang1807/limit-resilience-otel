### BUCKET4J SUPPORT RATE LIMITING

```xml
<dependency>
    <groupId>com.bucket4j</groupId>
    <artifactId>bucket4j_jdk17-core</artifactId>
    <version>${bucket4j.version}</version>
</dependency>
```
---
### [OpenTelemetry makes robust, portable telemetry a built-in feature of cloud-native software.](https://github.com/open-telemetry)
- [guidle for tracking, logs and metrics](https://github.com/danvega/ot/blob/master/src/main/resources/application.yaml)
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-opentelemetry</artifactId>
</dependency>
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-opentelemetry-test</artifactId>
    <scope>test</scope>
</dependency>
<dependency>
    <groupId>io.opentelemetry.instrumentation</groupId>
    <artifactId>opentelemetry-logback-appender-1.0</artifactId>
    <version>2.21.0-alpha</version>
</dependency>
```
### Resilience Retryable
- [guidle for spring framework](https://docs.spring.io/spring-framework/reference/core/resilience.html#resilience-programmatic-retry)
```xml

<dependency>
    <groupId>org.springframework.cloud</groupId>
    <artifactId>spring-cloud-starter-circuitbreaker-resilience4j</artifactId>
</dependency>
```





