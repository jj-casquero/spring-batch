# Legacy to Cloud ETL Migration Pipeline (Spring Batch)

## Overview
An enterprise-grade Extract, Transform, Load (ETL) pipeline designed to securely migrate legacy user databases to modern cloud structures. Built with **Spring Batch**, this application processes large datasets efficiently without overwhelming server memory.

## Architecture
This system utilizes **Chunk-oriented processing**, separating the pipeline into three distinct, decoupled phases:
* **ItemReader:** Extracts legacy records from the source system.
* **ItemProcessor:** Applies business logic to clean and normalize the data (e.g., standardizing email formats, updating account statuses).
* **ItemWriter:** Persists the transformed chunks into the target destination.

## Execution Flow
| Component | Function | Implementation Detail |
| :--- | :--- | :--- |
| **Reader** | Data Extraction | Simulates fetching raw `User` objects. |
| **Processor** | Data Normalization | Converts emails to lowercase and tags as `MIGRATED`. |
| **Writer** | Persistence | Logs the final output transactionally. |
| **JobRepository** | Metadata Storage | Uses an in-memory H2 database to track job states. |

## Tech Stack
* **Java 17** (Utilizing immutable `Records`)
* **Spring Boot 3.2**
* **Spring Batch 5**
* **H2 Database** (Runtime metadata tracking)

## What this demonstrates
1. **Memory Efficiency:** Processing records in blocks (chunks) rather than loading entire datasets into RAM.
2. **Transaction Management:** Ensuring that if a chunk fails midway, the transaction rolls back cleanly, preventing corrupted or half-migrated data.
3. **Decoupled Design:** Keeping extraction, transformation, and load logics strictly separated for better testing and maintainability.
