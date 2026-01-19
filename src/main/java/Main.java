import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {

    public static void main(String[] args) throws Exception {
 
        String url =
            "https://api.worldbank.org/v2/country/US/indicator/NY.GDP.MKTP.CD?format=json";

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        HttpResponse<String> response =
                client.send(request, HttpResponse.BodyHandlers.ofString());

        ObjectMapper mapper = new ObjectMapper();
        Object jsonObject = mapper.readValue(response.body(), Object.class);

        String prettyJson =
                mapper.writerWithDefaultPrettyPrinter()
                      .writeValueAsString(jsonObject);

        System.out.println(prettyJson);
    }
}
