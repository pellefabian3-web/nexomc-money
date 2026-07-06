package de.nexomc.money.api;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;

public class JokeAPI {

    private static final String JOKE_API_URL = "https://v2.jokeapi.dev/joke/Any?format=json";
    private static final Gson gson = new Gson();

    /**
     * Hole einen zufälligen Witz von der JokeAPI
     */
    public static String getRandomJoke() {
        try {
            URLConnection connection = new URL(JOKE_API_URL).openConnection();
            connection.setConnectTimeout(5000);
            connection.setReadTimeout(5000);

            BufferedReader reader = new BufferedReader(
                    new InputStreamReader(connection.getInputStream())
            );
            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            JsonObject json = gson.fromJson(response.toString(), JsonObject.class);

            if (json.get("type").getAsString().equals("single")) {
                return json.get("joke").getAsString();
            } else {
                String setup = json.get("setup").getAsString();
                String delivery = json.get("delivery").getAsString();
                return setup + "\n" + delivery;
            }

        } catch (Exception e) {
            return "❌ Fehler beim Abrufen des Witzes: " + e.getMessage();
        }
    }
}