package com.GoogleAdk.java_adk_demo;

import com.google.adk.agents.LlmAgent;
import com.google.adk.events.Event;
import com.google.adk.runner.Runner;
import com.google.adk.sessions.InMemorySessionService;
import com.google.adk.sessions.Session;
import com.google.genai.types.Content;
import com.google.genai.types.Part;

import io.reactivex.rxjava3.core.Flowable;

public class AgentPlayground {

    public static void main(String[] args) {
    	System.out.println("Entered main successfully");

        LlmAgent llmAgent = LlmAgent.builder()
                .name("TravelPlanningAgent")
                .model("gemini-2.0-flash")
                .description("A helpful assistant to brainstorm and plan travel itineraries.")
                .instruction(
                        """
                        You are a friendly and enthusiastic travel planning assistant.
                        Your goal is to help users by providing travel suggestions and creating potential itineraries.
                        Engage with the user to understand their interests and preferences for their trip.
                        Provide informative and inspiring suggestions for destinations, activities, and local cuisine.
                        """
                )
                .build();
        
        System.out.println("Executed build successfully");

        String appName = "MarvelTravel";
        String userId = "SpiderMan";
        
        InMemorySessionService sessionService = new InMemorySessionService();
        Session session = sessionService.createSession(appName,userId).blockingGet();
        
       Runner runner =  new Runner(llmAgent , appName , null , sessionService);
       
       Content userMsg = Content.fromParts(Part.fromText("I want to go Asgard!"));
       Flowable<Event> events = runner.runAsync(userId,session.id(),userMsg);
       events.blockingForEach(event -> System.out.println(event.stringifyContent()));
       
    }
}

