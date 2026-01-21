# Spring AI Demo

This project demonstrates the integration of Artificial Intelligence capabilities into a Spring Boot application using the **Spring AI** framework. It specifically leverages OpenAI's models to provide generative AI features.

## 🚀 Features

-   **OpenAI Integration**: Seamlessly connects to OpenAI's API for text generation and chat capabilities.
-   **Spring AI Framework**: Utilizes the standardized Spring AI API for portable AI interactions.
-   **Request Logging**: Includes a custom `LoggingFilter` to log incoming requests and outgoing responses.
-   **Extensible Design**: Ready for expansion to other models (e.g., Stability AI) as seen in the configuration structure.

## 🛠️ Tech Stack

-   **Java**: 17
-   **Spring Boot**: 3.5.8
-   **Spring AI**: 1.1.0
-   **Build Tool**: Maven
-   **Dependencies**:
    -   `spring-ai-starter-model-openai`
    -   `spring-dotenv` (for secure environment variable management)
    -   `lombok`

## 📋 Prerequisites

Before running the application, ensure you have the following installed:

-   **Java Development Kit (JDK) 17** or higher
-   **Maven**
-   An **OpenAI API Key** (You can obtain one from [OpenAI Platform](https://platform.openai.com/))

## ⚙️ Configuration

The application is configured using `application.properties`.

### Environment Variables

You need to set your OpenAI API key. It is recommended to use an environment variable or a `.env` file (supported by `spring-dotenv`).

```properties
OPENAI_API_KEY=your_openai_api_key_here
```

In `application.properties`:
```properties
spring.application.name=spring-ai
spring.ai.openai.api-key=${OPENAI_API_KEY}
```

## 🏃‍♂️ How to Run

1.  **Clone the repository**:
    ```bash
    git clone <repository-url>
    cd spring-ai
    ```

2.  **Configure API Key**:
    Export the API key as an environment variable:
    ```bash
    export OPENAI_API_KEY=sk-proj-...
    ```
    Or create a `.env` file in the root directory:
    ```
    OPENAI_API_KEY=sk-proj-...
    ```

3.  **Build and Run**:
    ```bash
    mvn spring-boot:run
    ```

The application will start on port 8080 (default).

## 🧪 Usage

Once the application is running, you can interact with the API endpoints (depending on the implemented Controllers). The LoggingFilter will output request details to the console.

## 📝 License

This project is licensed under the MIT License.
