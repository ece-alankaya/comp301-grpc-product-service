# COMP301 – gRPC Product Service (Student Starter)
## Student Information

- **Name:** Ece Alankaya
- **Student ID:20241604014
- **Course:** COMP301 
- **Assignment:** Building a gRPC-Based Product Service

## Project Overview

This project implements a gRPC-based Product Service using Java 21 and Protocol Buffers. It includes an in-memory product repository, unary RPC calls, server-streaming RPCs, error handling, deadline management, serialization and schema evolution.


This repository is the starter project for the COMP301 gRPC / Protocol Buffers laboratory.
**Important:** The `product.proto` contract and Java implementations have been completed according to the laboratory handout.

## Technology baseline 

- Java 21
- Maven 3.9.x (or a compatible later Maven 3.x release)
- gRPC Java `1.86.0`
- Protocol Buffers Java / `protoc` `3.25.9`
- `protobuf-maven-plugin` `0.6.1`
- `os-maven-plugin` `1.7.1`

The gRPC and Protobuf versions are pinned in `pom.xml` so all students build against the same dependency set. The gRPC version and Maven code-generation configuration follow the gRPC Java project's published Maven example. See the official references linked below.

## Before you start

1. Install a JDK 21 distribution.
2. Install Maven 3.9.x and check `java -version` and `mvn -version`.
3. Open this directory as a Maven project in IntelliJ IDEA or another Java IDE.
4. Read the assignment handout.

## Implementation order

1. Complete `src/main/proto/product.proto`.
   - Declare `syntax = "proto3"`.
   - Choose the protobuf package and Java package options. Use `com.example.product` as the Java package so the provided source skeletons match.
   - Enable separate Java files for generated messages.
   - Define `Product`, `ProductRequest`, `ProductListRequest` and `ProductListResponse`.
   - Define `ProductService` with `GetProduct`, `GetAvailableProducts` and server-streaming `StreamProducts`.
   - Choose appropriate field types and unique field numbers based on the handout.
2. Implement `ProductRepository`.
3. Update `ProductServiceImpl` to extend the generated service base class and implement all RPC methods.
4. Implement `ProductServer` on port `9090`.
5. Implement `ProductClient` and test all required calls.
6. Complete serialization and schema-evolution tasks from the handout.

## Build and generate Java sources

After completing the `.proto` contract, run:

```bash
mvn clean compile
```

The Maven lifecycle runs the Protobuf compiler and gRPC Java code generator. Generated files are placed under `target/generated-sources/`; do not edit or commit them. If you change the `.proto` contract, rerun `mvn clean compile`.

## Run the application

Open two terminals in the project root. After implementing the main classes:

**Terminal 1 – server**

```bash
mvn exec:java -Dexec.mainClass="com.example.product.server.ProductServer"
```

**Terminal 2 – client**

```bash
mvn exec:java -Dexec.mainClass="com.example.product.client.ProductClient"
```

The client should connect to `localhost:9090`. If you change the host or port, update both the code and this README.

## Required repository contents at submission

- Completed `src/main/proto/product.proto`
- Implemented repository, server and client source files
- `pom.xml`
- This README updated with your name(s), student number(s), exact run instructions and any incomplete features

Do not commit `target/`, generated code, passwords, tokens or private keys. Use meaningful commit messages. If your repository is private, grant the instructor access before submitting the URL.

## Useful Maven commands

```bash
mvn clean                 # Remove generated/compiled build output
mvn generate-sources      # Generate Protobuf and gRPC sources
mvn clean compile         # Generate sources and compile the application
mvn package               # Build the project JAR
```

## Notes
- All required implementation tasks have been completed.
- The project can be compiled using `mvn clean compile`.
- No database, Spring Boot or Docker is required for this laboratory.
- Do not edit generated Java source files manually.

## Completed Implementation

- Completed the `product.proto` contract using proto3.
- Implemented an in-memory repository containing eight products.
- Implemented four product categories: Electronics, Books, Home and Accessories.
- Implemented the gRPC server and client.
- Implemented unary and server-streaming RPCs.
- Implemented NOT_FOUND and DEADLINE_EXCEEDED handling.
- Implemented graceful channel shutdown.
- Completed Protobuf serialization and deserialization.
- Extended the Product message with a rating field.

## RPC Operations

| Operation | RPC Type | Description |
|---|---|---|
| GetProduct | Unary | Returns a product by ID. |
| GetAvailableProducts | Unary | Returns all available products. |
| StreamProducts | Server Streaming | Sends available products individually. |

## Server Configuration

- **Host:** localhost
- **Port:** 9090

## Test Results

| Test | Result |
|---|---|
| GetProduct | Successfully retrieved products 101, 103 and 105. |
| GetAvailableProducts | Successfully retrieved six available products. |
| NOT_FOUND | Successfully handled unknown product ID 999. |
| Normal Deadline | Response received within two seconds. |
| DEADLINE_EXCEEDED | Successfully handled deadline expiration. |
| Server Streaming | Successfully received six individual products. |
| Channel Shutdown | Successfully completed. |

### Error Handling Output

```text
NOT_FOUND: Product not found: 999
```

### Deadline Test Output

```text
DEADLINE_EXCEEDED: Server did not respond within 2 seconds.
```

A temporary three-second server delay was used to test deadline expiration. The artificial delay was removed after successful testing.

### Server Streaming Output

```text
Total available products: 6
Streaming completed.
Channel shutdown completed.
```

## Protocol Buffers Serialization and Deserialization

A ProductRequest object with productId 150 was serialized using `toByteArray()` and deserialized using `ProductRequest.parseFrom()`.

Run the serialization demonstration:

```bash
mvn exec:java -Dexec.mainClass="com.example.product.demo.SerializationDemo"
```

Serialization result:

```text
Original Product ID: 150
Serialized bytes (Hex): 08 96 01
Deserialized Product ID: 150
```

## Schema Evolution

The Product message was extended with the following field:

```text
float rating = 7;
```

Existing field numbers were preserved. Java classes were regenerated using Maven. Product ratings were added to the repository and displayed by the client.

## Incomplete Features

None.

## Official technical references

- [gRPC Java – official repository and Maven code-generation example](https://github.com/grpc/grpc-java)
- [gRPC Java – generated code guide](https://grpc.io/docs/languages/java/generated-code/)
- [Protocol Buffers – proto3 language guide](https://protobuf.dev/programming-guides/proto3/)
