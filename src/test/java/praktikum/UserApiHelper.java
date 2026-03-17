package praktikum;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class UserApiHelper {
    private static final String BASE_URL = "https://stellarburgers.education-services.ru/api";

    public static String registerUser(String email, String password, String name) throws IOException {
        URL url = new URL(BASE_URL + "/auth/register");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);
        String body = String.format(
                "{\"email\":\"%s\",\"password\":\"%s\",\"name\":\"%s\"}", email, password, name);
        try (OutputStream os = conn.getOutputStream()) {
            os.write(body.getBytes(StandardCharsets.UTF_8));
        }
        int code = conn.getResponseCode();
        String response = readResponse(conn);
        conn.disconnect();
        System.out.println("[DEBUG] registerUser: HTTP " + code + " | " + response);
        if (code != 200) {
            System.err.println("[ERROR] Не удалось зарегистрировать пользователя: " + response);
            return null;
        }
        return extractToken(response);
    }

    public static String loginUser(String email, String password) throws IOException {
        URL url = new URL(BASE_URL + "/auth/login");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);
        String body = String.format("{\"email\":\"%s\",\"password\":\"%s\"}", email, password);
        try (OutputStream os = conn.getOutputStream()) {
            os.write(body.getBytes(StandardCharsets.UTF_8));
        }
        int code = conn.getResponseCode();
        String response = readResponse(conn);
        conn.disconnect();
        System.out.println("[DEBUG] loginUser: HTTP " + code + " | " + response);
        return extractToken(response);
    }

    public static void deleteUser(String accessToken) throws IOException {
        URL url = new URL(BASE_URL + "/auth/user");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("DELETE");
        conn.setRequestProperty("Authorization", accessToken);
        int code = conn.getResponseCode();
        System.out.println("[DEBUG] deleteUser: HTTP " + code);
        conn.disconnect();
    }

    private static String readResponse(HttpURLConnection conn) throws IOException {
        InputStream is;
        try {
            is = conn.getInputStream();
        } catch (IOException e) {
            is = conn.getErrorStream();
        }
        if (is == null) return "";
        BufferedReader reader = new BufferedReader(new InputStreamReader(is, StandardCharsets.UTF_8));
        StringBuilder sb = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            sb.append(line);
        }
        reader.close();
        return sb.toString();
    }

    private static String extractToken(String response) {
        int start = response.indexOf("\"accessToken\":\"");
        if (start == -1) {
            System.err.println("[ERROR] accessToken не найден в ответе: " + response);
            return null;
        }
        start += "\"accessToken\":\"".length();
        int end = response.indexOf("\"", start);
        return response.substring(start, end);
    }
}