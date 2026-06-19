# spring-lb

A small Spring Cloud app that registers with Eureka and forwards requests to `spring-client` using Spring Cloud LoadBalancer and `WebClient`.

Run:

```bash
cd d:/Springboot-react/workspace/spring-lb
mvn clean install
java -jar target/spring-lb-0.0.1-SNAPSHOT.jar
```

Test:

```bash
curl http://localhost:8800/proxy/test
```
