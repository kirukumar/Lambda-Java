# AWS Lambda Functions

*This is a project which consists of several AWS Java Lambda functions designed to handle certain functionality.*

## Functions

- **firstLambdaFnc**: returns a Simple String to the user whenever this lambda is invoked.
- - **NoInputFnc**: returns a Simple String to the user whenever this lambda is invoked, no input is required.

## Setup
1. Clone the repository:
   ```bash
   git clone
2. Navigate to the project directory:
   ```bash
   cd Lambda-Java
   ```
3. Navigate into the lambda and Build the project using Maven:
   ```bash
    cd firstLambdaFnc
    mvn clean package
    ```
4. Jar file will be created in the `target` directory.
5. Upload the generated JAR file to AWS Lambda.
6. Configure the Lambda function with the appropriate handler and permissions.

## Technologies Used

- Java17
- Maven

## NOTE
You can test the lambda function. But when Integrated with API Gateway you will get an error. because we are not passing the valid input in json.

