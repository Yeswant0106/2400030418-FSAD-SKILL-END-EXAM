# Transport API

[![Transport API](https://github.com/Yeswant0106/springboot-transport-api/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/Yeswant0106/springboot-transport-api/actions/workflows/ci.yml)

Transport management exercise using Spring Boot and MySQL.

## Run locally

Use Maven and a JDK compatible with the [POM](./pom.xml). Configure a local MySQL database using SPRING_DATASOURCE_URL, SPRING_DATASOURCE_USERNAME and DB_PASSWORD in your environment.

~~~sh
cd .
mvn spring-boot:run
~~~

## Routes

- POST /transport/add
- DELETE /transport/delete/{id}
