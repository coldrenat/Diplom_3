package praktikum.api;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import io.qameta.allure.Step;
import praktikum.User;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class UserApiHelper {
    private static final String BASE_URL = "https://stellarburgers.education-services.ru/api";
    private static final Gson gson = new Gson();

    @Step("Регистрация пользователя через API: email={0}")
    public static String registerUser(String email, String password, String name) throws IOException {
        URL url = new URL(BASE_URL + "/auth/register");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        User user = new User(email, password, name);
        String body = gson.toJson(user);

        try (OutputStream os = conn.getOutputStream()) {
            os.write(body.getBytes(StandardCharsets.UTF_8));
        }

        String response = readResponse(conn);
        JsonObject json = JsonParser.parseString(response).getAsJsonObject();
        return json.has("accessToken") ? json.get("accessToken").getAsString() : null;
    }

    @Step("Логин пользователя через API: email={0}")
    public static String loginUser(String email, String password) throws IOException {
        URL url = new URL(BASE_URL + "/auth/login");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        User user = new User(email, password);
        String body = gson.toJson(user);

        try (OutputStream os = conn.getOutputStream()) {
            os.write(body.getBytes(StandardCharsets.UTF_8));
        }

        String response = readResponse(conn);
        JsonObject json = JsonParser.parseString(response).getAsJsonObject();
        return json.has("accessToken") ? json.get("accessToken").getAsString() : null;
    }

    @Step("Удаление пользователя через API")
    public static void deleteUser(String token) throws IOException {
        URL url = new URL(BASE_URL + "/auth/user");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("DELETE");
        conn.setRequestProperty("Authorization", token);
        conn.getResponseCode();
    }

    private static String readResponse(HttpURLConnection conn) throws IOException {
        InputStream is = conn.getResponseCode() >= 400 ? conn.getErrorStream() : conn.getInputStream();
        BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }
        reader.close();
        return sb.toString();
    }
}