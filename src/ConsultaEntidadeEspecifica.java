import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class ConsultaEntidadeEspecifica {
    public static void main(String[] args) {
        buscarPorId(1);
        buscarPorId(5);
}
    public static void buscarPorId(int id) {
        String urlApi = "https://apichallenges.eviltester.com/sim/entities/" + id;

        try {
            URL url = new URL(urlApi);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();

            connection.setRequestMethod("GET");
            connection.setRequestProperty("Accept", "application/json");

            int status = connection.getResponseCode();
            System.out.println("Consulta ID [" + id + "] - Status: " + status);

            if (status == 200) {
                BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
                String inputLine;
                StringBuilder content = new StringBuilder();

                while ((inputLine = in.readLine()) != null) {
                    content.append(inputLine);
                }

                in.close();
                System.out.println("Dados: " + content.toString());
            } else {
                System.out.println("Erro ao recuperar a entidade.");
            }

            connection.disconnect();
            System.out.println("-----------------------------------");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}