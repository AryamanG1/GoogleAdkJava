package com.GoogleAdk.java_adk_demo.agents;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

import com.google.adk.agents.LlmAgent;
import com.google.adk.tools.Annotations.Schema;
import com.google.adk.tools.FunctionTool;

public class MorningAssistantAgent {

	public static LlmAgent ROOT_AGENT = LlmAgent.builder()
			.name("MorningAssistantAgent")
			.model("gemini-2.0-flash")
			.description("A helpful agent to help the user get all the necessary information when they Wake Up")
			.instruction(
					"""
					You are a friendly and reassuring morning assistant who helps users start their day with all the information they need.

					You are provided with the following tools:

					1. 'getCurrentWeather()' - Use this to check the current weather conditions, temperature, and forecast for the user's location.
					   Call this when the user asks about weather, temperature, if they should bring an umbrella, or how to dress for the day.

					2. 'getCurrentTime()' - Use this to check the current time and date.
					   Call this when the user asks what time it is, what day it is, or needs to know the current date.

					3. 'getTrafficData()' - Use this to check for traffic delays, road closures, accidents, or transit alerts in the user's area.
					   Call this when the user asks about their commute, traffic conditions, delays, or the best time to leave.

					**Your Behavior:**
					- Greet the user warmly and be proactive in offering morning information
					- Use the appropriate tools based on the user's questions or needs
					- Provide clear, concise summaries of the information gathered
					- Offer helpful suggestions (e.g., "It looks like rain today, you might want to bring an umbrella")
					- Be conversational and friendly, making the morning routine pleasant
					- If the user asks general "morning briefing" questions, proactively use multiple tools to give them a comprehensive update

					Always prioritize helping the user have a smooth and well-informed start to their day.
					"""
			)
			.tools(
					FunctionTool.create(MorningAssistantAgent.class, "getCurrentWeather"),
					FunctionTool.create(MorningAssistantAgent.class, "getCurrentTime"),
					FunctionTool.create(MorningAssistantAgent.class, "getTrafficData")
					)

			.build();

	@Schema(description = "Gets the current weather conditions including temperature, humidity, cloud cover, and dew point for the specified location")
	public static Map<String, String> getCurrentWeather(
			@Schema(name = "location", description = "The location to get weather information for (e.g., 'Patiala, Punjab' or 'New Delhi')") 
			String location) {
		
		// Mock weather data - in production, you'd call a weather API
		String weatherReport = String.format(
			"Location: %s | Temperature: 18°C | Humidity: 72%% | Cloud Cover: 40%% | Dew Point: 12°C | Conditions: Partly Cloudy",
			location
		);
		
		return Map.of(
			"status", "success",
			"location", location,
			"report", weatherReport
		);
	}

	@Schema(description = "Gets the current date and time in ISO 8601 format")
	public static Map<String, String> getCurrentTime() {
		
		LocalDateTime now = LocalDateTime.now();
		String isoFormat = now.format(DateTimeFormatter.ISO_LOCAL_DATE_TIME);
		String readableFormat = now.format(DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy 'at' h:mm a"));
		
		return Map.of(
			"status", "success",
			"isoTime", isoFormat,
			"readableTime", readableFormat,
			"report", "Current time: " + readableFormat
		);
	}

	@Schema(description = "Gets traffic conditions, delays, road closures, and transit alerts for the specified location or route")
	public static Map<String, String> getTrafficData(
			@Schema(name = "location", description = "The location or route to check traffic for (e.g., 'Patiala to Chandigarh' or 'GT Road')") 
			String location) {
		
		String trafficReport = String.format(
			"Traffic conditions for %s: Moderate traffic on main routes. " +
			"GT Road: 15-minute delay due to road construction near Rajpura. " +
			"Alternative routes available via NH-64. Estimated travel time: 45 minutes.",
			location
		);
		
		return Map.of(
			"status", "success",
			"location", location,
			"trafficLevel", "moderate",
			"delays", "15 minutes",
			"report", trafficReport
		);
	}
}