# DIO Spring Boot - Final Project 05: Spring AI (budgeting)

## Introduction

This final module applies Spring AI in a budgeting API while preserving the same layered architecture used across the track.

The project integrates Google Gemini to process voice commands, create and query financial transactions, and generate audio responses.

The goal is to integrate AI capabilities without bypassing domain and use case boundaries.

As an additional project evolution, two unit test classes were created to validate the main transaction operations:

- `TransactionTest`: validates the transaction domain rules, including descriptions, amounts, and categories.
- `PersistTransactionUseCaseTest`: verifies that valid transactions are persisted and invalid transactions are rejected before reaching the repository.

## Code Context

The project processes voice commands to create and query financial transactions.

Primary flow:

1. Client uploads an audio file.
2. Gemini transcribes the audio into text.
3. The chat model interprets the request and selects an application tool/use case when necessary.
4. The use case persists or queries transaction data.
5. Gemini generates a response, which is converted to audio.

## Project Structure

- `src/main/java/dio/budgeting/domain`
  - Domain model and repository contract.
- `src/main/java/dio/budgeting/application`
  - Use cases used by both REST and AI tool calling.
- `src/main/java/dio/budgeting/infrastructure`
  - HTTP adapters, JPA adapters, and integration glue.

## Module-Specific Topics

### Speech-to-text

- Uses Spring AI's `TranscriptionModel` to convert uploaded audio into text.
- Integrated with Google Gemini.
- Model settings are configured in `application.properties`.

### Tool calling

- `ChatClient` registers application use cases as tools.
- `@Tool` methods expose business capabilities to the model.
- Transaction operations are handled by the application layer.

### Text-to-speech

- Uses Spring AI's `TextToSpeechModel` to generate audio from the final response.
- Integrated with Google Gemini.
- The AI endpoint returns generated MP3 audio.

## Technologies

- Java
- Spring Boot
- Spring AI
- Google Gemini
- Gradle
- MySQL
- Spring Data JPA
- JUnit 5
- Mockito

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/transactions` | Creates a financial transaction. |
| GET | `/transactions/{category}` | Lists transactions by category. |
| POST | `/transactions/ai` | Receives an audio file and returns an audio response. |

For the AI endpoint, send a `multipart/form-data` request using the field name `file`. The response is an MP3 audio file.

Available transaction categories are `GROCERIES`, `PHARMA`, and `AUTO`.

## Configuration

### Gemini API Key

Create a Gemini API key and configure the `GEMINI_API_KEY` environment variable.

Do not commit your API key to the repository.

In IntelliJ IDEA, configure the variable in the application's Run Configuration under **Environment variables**:

```text
GEMINI_API_KEY=your_api_key_here
```

### MySQL

The application expects a MySQL database with the following configuration:

- Database: `transaction`
- Username: `app`
- Password: `app`

Make sure the database and credentials are available before starting the application. The connection settings are defined in `application.properties`.

## How to Run

After configuring the Gemini API key and MySQL database, run the application:

```bash
./gradlew bootRun
```

To execute the automated tests:

```bash
./gradlew test
```

The test task excludes the original OpenAI-specific tests, which depend on the removed OpenAI integration, as well as the application context loading test, which requires additional Gemini transcription configuration.

The project includes unit tests for transaction domain validation and the transaction persistence use case.

## Spring AI Documentation

- Spring AI Reference: https://docs.spring.io/spring-ai/reference/index.html
- ChatModel API: https://docs.spring.io/spring-ai/reference/api/chatmodel.html
- ChatClient API: https://docs.spring.io/spring-ai/reference/api/chatclient.html
- Tools API: https://docs.spring.io/spring-ai/reference/api/tools.html
- Audio Transcriptions API: https://docs.spring.io/spring-ai/reference/api/audio/transcriptions.html
- Audio Speech API: https://docs.spring.io/spring-ai/reference/api/audio/speech.html

## Shared Architecture References

Common architecture concepts are documented in the root README:

- [DDD layers](../README.md#ddd-layered-architecture)
- [Class vs record](../README.md#java-class-vs-java-record-in-domain-modeling)
- [Strong typed identifiers](../README.md#strong-typed-identifiers)
- [Repository pattern](../README.md#repository-pattern)
- [Use cases and Clean Architecture](../README.md#use-cases-and-clean-architecture)
- [Docker Compose support](../README.md#docker-compose-support-in-development)

## Notes

- Educational final project focused on AI integration and architectural discipline.
- Google Gemini is used instead of the original OpenAI integration.
- External AI services require valid API credentials.
