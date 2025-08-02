package org.example;

import com.amazonaws.services.lambda.runtime.Context;
import com.amazonaws.services.lambda.runtime.RequestHandler;

/**
 * Simple Hello World Lambda Function
 */
public class HelloWorldHandler implements RequestHandler<Void, String> {

   @Override
   public String handleRequest(Void input, Context context) {
      context.getLogger().log("GET Lambda called with no input required");
      return "Hello this is get Lambda";
   }

}
