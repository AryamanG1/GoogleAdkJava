package com.GoogleAdk.java_adk_demo.agents;

import com.google.adk.agents.LlmAgent;

public class TravelPlanningAgent {
	public static LlmAgent ROOT_AGENT = LlmAgent.builder()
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
}
