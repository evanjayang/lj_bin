# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Build and Run Commands

- **Compile**: `mvn clean compile`
- **Package**: `mvn package` (creates executable JAR in `target/`)
- **Run**: `mvn spring-boot:run` (starts application on port 8080)
- **Test**: `mvn test` (runs all unit tests)
- **Run single test**: `mvn test -Dtest=ClassName` (e.g., `mvn test -Dtest=MessageServiceTest`)
- **Install dependencies**: `mvn install`

## Architecture Overview

This is a Spring Boot 2.4.7 (Java 8) application with the following stack:

- **Web Framework**: Spring Boot Web (REST APIs)
- **ORM**: MyBatis with XML mappers
- **Database**: MySQL (local instance, see `application.yml` for connection)
- **Authentication**: JWT (JSON Web Tokens) with custom interceptor
- **Real-time communication**: Netty server (port 9090) for socket‑based messaging
- **API Documentation**: Swagger 2 (Knife4j) – UI available at `/doc.html`
- **Pagination**: PageHelper (MyBatis plugin)
- **Utilities**: Lombok, AspectJ, Jackson

## Project Structure

- `src/main/java/com/lj/bin/`
  - `BinApplication.java` – main entry point
  - `controller/` – REST endpoints (User, Bin, Message)
  - `service/` – business logic (interface + impl)
  - `mapper/` – MyBatis mapper interfaces
  - `domain/` – entity classes (`User`, `Bin`, `Message`), DTOs, VOs, constants
  - `config/` – Spring configuration (WebMvc, Netty server, etc.)
  - `interceptor/` – JWT token interceptor
  - `util/` – helper classes (`JsonResult`, `JwtUtil`, `BaseContext`)
  - `handler/` – Netty server handler
  - `netty/` – Netty server bootstrap (auto‑started via `CommandLineRunner`)
- `src/main/resources/`
  - `application.yml` – server, datasource, mybatis, jwt, netty, pagehelper settings
  - `mapper/*.xml` – MyBatis SQL mappings

## Database Schema

The MySQL database `lj_bin` contains three main tables:

1. **bin_user** – user accounts (columns: `user_id`, `user_name`, `password`, `phone_number`, plus audit fields)
2. **bin_info** – bin information (`bin_id`, `bin_type`, `status`, plus audit fields)
3. **bin_message** – messages associated with bins (`message_id`, `message_type`, `status`, `binid`, plus audit fields)

Column‑to‑property mapping is defined in the respective mapper XML files. All tables extend the audit fields (`create_by`, `create_time`, `update_by`, `update_time`, `remark`) via the `BaseEntity` class.

## JWT Authentication

- Configuration properties in `ljbin.jwt` section of `application.yml`
- Token is expected in the request header named `token` (configurable)
- Interceptor `JwtTokenUserInterceptor` protects all endpoints under `/user/**` and `/message/**`, excluding `/user/login`
- The login endpoint (`POST /user/login`) returns a token that must be included in subsequent requests

## Netty Socket Server

- Starts automatically when the Spring Boot application runs
- Listens on port **9090** (configurable via `netty.port`)
- Uses `StringDecoder`/`StringEncoder` for text‑based communication
- Handler logic is in `com.lj.bin.handler.NettyServerHandler`

## API Conventions

- Controllers return `JsonResult<T>` wrapper with HTTP status code and data
- Paginated responses use `PageInfo<T>` from PageHelper
- All REST endpoints are documented via Swagger; browse `/doc.html` for interactive API console

## Development Notes

- The project uses **Lombok** – ensure your IDE has Lombok support enabled
- MyBatis mapper XML files are located in `src/main/resources/mapper/` and are referenced by interfaces in `com.lj.bin.mapper`
- The Netty server runs in the same JVM as the web application; stopping the Spring Boot process also shuts down the socket server
- The `src/test/java/com/lj/bin/NettyStart/` directory contains example Netty server and client classes for experimentation
- Test files are placed in `src/test/java/` alongside the corresponding main classes (e.g., `MessageServiceTest` next to `MessageService`)