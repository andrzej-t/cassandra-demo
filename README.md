# Cassandra Demo Application

## Overview

This application is a personal learning project created to help me practice working with an Apache Cassandra database. It serves as a practical demonstration of integrating a Spring Boot application with Cassandra, focusing on fundamental concepts of Cassandra data modeling and interaction within a Java and Spring ecosystem. By using a common use case—managing activity logs—the project shows how to leverage Spring Data Cassandra for seamless data persistence and retrieval.

## Purpose for Learning Cassandra

Apache Cassandra is a highly scalable, high-performance, distributed NoSQL database designed to handle large amounts of
data across many commodity servers, providing high availability with no single point of failure. This demo application
provides a hands-on environment to:

* **Understand Cassandra Data Modeling**: Observe how data is structured and accessed in a column-family store, which
  differs significantly from relational databases.
* **Implement Spring Data Cassandra**: Learn how to use Spring's powerful data access abstractions to simplify Cassandra
  operations.
* **Practice API Development**: Explore building RESTful services that interact with a NoSQL backend.

## How It Works

The `cassandra-demo` application provides a RESTful API for managing user activity logs. At a high level, it performs
the following:

* **Data Storage**: Uses Apache Cassandra as its primary data store.
* **Data Model**: Defines an `activity_logs_tbl` table in Cassandra, optimized for querying activity events by user and
  timestamp.
* **Persistence Layer**: Utilizes Spring Data Cassandra to abstract away direct CQL (Cassandra Query Language)
  interactions, allowing for repository-style data access.
* **API Endpoints**: Exposes standard CRUD (Create, Read, Update, Delete) operations via HTTP endpoints, allowing
  external clients to interact with the activity log data.

## Getting Started

To get this application up and running on your local machine, follow these steps:

### Prerequisites

Ensure you have the following installed:

* **Java Development Kit (JDK) 21**
* **Apache Maven** (for project build and dependency management)
* **Docker** (to run the Cassandra database locally)
* **Git** (to clone the repository)

### 1. Clone the Repository

First, clone the project to your local machine:

```bash
git clone https://github.com/andrzej-t/cassandra-demo.git cd cassandra-demo
```

### 2. Start Cassandra Database

The project includes a `docker-compose.yml` file for easily launching a local Cassandra instance:

```bash
docker-compose up -d
```

This command will start a Cassandra container in the background. You can verify it's running with `docker ps`.

### 3. Build and Run the Application

Now, build and start the Spring Boot application using Maven:

```bash
mvn clean install mvn spring-boot:run
```

The application will start on `http://localhost:8080` (or any other port configured in `application.properties`). The
application will attempt to connect to the Cassandra container and create the necessary keyspace and table on startup.

## Sample Data & API Testing

The `data-example` directory contains useful resources for testing and interacting with the application:

* **Sample CSV Data**: `activity_logs_tbl.csv`
  This file contains example activity log entries formatted for potential bulk insertion or as a reference for the data
  structure.
  [Download activity_logs_tbl.csv](data-example/activity_logs_tbl.csv)

* **Postman Collection**: `cassandra-demo.postman_collection.json`
  This Postman collection provides pre-configured HTTP requests that demonstrate how to interact with the application's
  REST API endpoints (e.g., creating new logs, fetching logs by user).
  [Download cassandra-demo.postman_collection.json](data-example/cassandra-demo.postman_collection.json)

  Import this collection into your Postman client to quickly test the application's functionality.

The application will start on `http://localhost:8080` (or any other port configured in `application.properties`). The
application will attempt to connect to the Cassandra container and create the necessary keyspace and table on startup.
