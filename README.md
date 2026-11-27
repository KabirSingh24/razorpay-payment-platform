# Razorpay-Inspired Payment Gateway Backend

A backend-focused payment gateway project built with **Java 21, Spring Boot and PostgreSQL** to explore how modern fintech payment systems process transactions, manage merchants, handle asynchronous events and protect sensitive payment information.

This is an independent learning and engineering project. It is not affiliated with or an official implementation of Razorpay.

## Why I Built This

Payment gateways look simple from the outside: a customer chooses a payment method, completes a payment and receives confirmation.

Behind that experience, however, there are several important engineering problems:

- How should a payment move through its lifecycle?
- How do we prevent duplicate payment processing?
- How should a system handle gateway failures and retries?
- How do merchants receive reliable payment notifications?
- How are refunds, settlements and reconciliation managed?
- How can sensitive card information be protected?

I am building this project to understand these problems through implementation, experimentation and continuous improvement.

## Project Architecture

The backend is organized into separate business modules:

| Module | Responsibility |
|---|---|
| Merchant | Merchant management, authentication and API keys |
| Payment | Orders, payments, payment processing and status transitions |
| Gateway | Gateway adapters for different payment methods |
| Vault | Card-related token and vault entities |
| Operations | Webhook events, DLQ events and settlement records |
| Common | Shared entities, enums, exceptions and utilities |

### High-Level Payment Flow

1. A merchant authenticates with the backend.
2. The merchant creates an order.
3. The payment is initiated for that order.
4. A payment processor selects the appropriate processing strategy.
5. A gateway adapter handles the selected payment method.
6. The payment status is updated and recorded.
7. The merchant receives a webhook event when applicable.
8. Settlement and operational records support downstream processing.

The exact flow depends on the payment method and the integration being developed.

## Core Engineering Areas

## System Design & Architecture

### Database Entity Relationship Diagram

The database design models the core payment domain, including merchants, orders, payments, refunds, card tokens, webhook events and settlements.

![Database ERD](docs/images/mermaid-diagram-2026-11-27-173635.png)

### 1. Merchant Management

- Merchant authentication and management.
- API key generation and management.
- Role-based access concepts.
- Merchant webhook configuration.

### 2. Payment Processing

- Order and payment management.
- Payment status and lifecycle handling.
- Strategy-based payment processors.
- Gateway routing and adapter patterns.
- Payment transition logging.
- Refund-related entities and workflows.

### 3. Payment Gateway Abstraction

The project explores separating business logic from payment-provider-specific logic through interfaces and adapters.

This makes it easier to add or change payment integrations without coupling the entire application to one provider.

### 4. Webhooks and Event Reliability

Webhooks allow external systems to receive payment lifecycle updates.

I am exploring:

- Event creation and delivery.
- Webhook event status tracking.
- Failure handling and retries.
- Dead-letter queue concepts.
- Reliable asynchronous processing.

**Kafka integration is currently in progress** and will be documented further as it is implemented and tested.

### 5. Refunds and Settlements

A payment system must account for more than successful transactions.

This project also explores refund workflows, settlement records and the relationship between payments and settlement operations.

## Learning PCI DSS and Secure Card Vault Design

One of the most interesting parts of this project is understanding how payment platforms protect cardholder data.

I am studying **PCI DSS (Payment Card Industry Data Security Standard)** and how its security requirements influence the design of payment applications.

Topics I am exploring include:

- **Data minimization:** Avoid collecting or retaining sensitive card data unless genuinely required.
- **Tokenization:** Use tokens to reference payment instruments instead of exposing raw card details throughout the application.
- **Encryption:** Protect sensitive data in transit and at rest.
- **Access control:** Restrict sensitive operations to authorized components and users.
- **Auditability:** Maintain appropriate records of security-relevant operations.
- **Secure configuration:** Keep credentials and encryption keys outside source code.
- **Data retention:** Avoid retaining sensitive authentication data such as CVV after authorization.

### Understanding a Card Vault

A card vault is a security-sensitive component that stores or references payment credentials securely.

A typical tokenization concept looks like this:

`Customer card details → Secure vault → Payment token → Future payment reference`

The application should use the token for future payment operations rather than repeatedly exposing raw card details.

I am learning how tokenization, encryption, access restrictions, key management and data-retention rules fit together in a real payment architecture.

**Important:** This project is an educational implementation. Studying PCI DSS and applying selected security principles does not make the application PCI DSS certified or compliant. Actual compliance requires a complete assessment of the relevant environment, controls, processes and applicable requirements.

## Technology Stack

- **Language:** Java 21
- **Backend:** Spring Boot
- **Database:** PostgreSQL
- **Persistence:** Spring Data JPA / Hibernate
- **Object Mapping:** MapStruct
- **Build Tool:** Maven
- **Development Environment:** IntelliJ IDEA

Additional infrastructure and asynchronous-processing technologies are being explored as the project evolves.

## Current Development Status

- [x] Spring Boot backend foundation
- [x] Merchant-related entities and APIs
- [x] API key management foundation
- [x] Order and payment domain foundation
- [x] Payment processor and gateway adapter structure
- [x] Payment status and transition-log foundation
- [x] Refund-related domain foundation
- [x] Webhook and settlement domain foundation
- [x] Card vault-related entities
- [ ] Complete and test end-to-end payment flows
- [ ] Complete Kafka integration
- [ ] Strengthen webhook retry and failure handling
- [ ] Expand automated testing
- [ ] Improve security controls and documentation
- [ ] Add deployment and observability setup

The checklist will be updated as features are implemented and verified.

## Running Locally

### Prerequisites

- Java 21
- Maven (or the included Maven wrapper)
- PostgreSQL

### Database Configuration

Create a PostgreSQL database named `razorpayDB`.

Configure the following environment variables before starting the application:

| Variable | Description |
|---|---|
| `DB_URL` | PostgreSQL JDBC connection URL |
| `DB_USER` | Database username |
| `DB_PASS` | Database password |

Never commit real credentials, API keys or secrets to the repository.

### Start the Application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

On macOS/Linux:

```bash
./mvnw spring-boot:run
```

## What I Am Learning

This project is helping me connect backend engineering concepts with real fintech requirements:

- Java and Spring Boot application design.
- Layered architecture and separation of concerns.
- Strategy and adapter design patterns.
- Database modeling and transaction management.
- Payment lifecycle and failure scenarios.
- Webhooks and asynchronous event processing.
- Tokenization and secure vault architecture.
- PCI DSS security concepts.
- Reliability, observability and scalable system design.

## Project Philosophy

I believe the best way to learn backend engineering is to understand the problems behind a system, design a solution, implement it, test its failure cases and improve it continuously.

This repository is actively evolving. I will keep documenting the engineering decisions, challenges and lessons learned along the way.

---

**Built with curiosity. Improved through implementation. Focused on understanding real-world systems.**

## Copyright

Copyright (c) 2026 Kabir Singh.

All rights reserved.

This repository is publicly available for portfolio
and educational review. No permission is granted to
reuse, distribute, or modify this code without
written permission.
