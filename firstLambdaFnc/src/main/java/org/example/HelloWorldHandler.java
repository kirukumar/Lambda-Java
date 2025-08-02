package org.example;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;

/**
 * Simple Hello World Lambda Function
 */
public class HelloWorldHandler implements RequestHandler<String, String> {

   @Override
   public String handleRequest(String input, Context context) {
      context.getLogger().log("Input: " + input);

      if (input == null || input.isEmpty()) {
         return "Hello World from Lambda!";
      }

      return "Hello " + input + " from Lambda!";
   }

}
