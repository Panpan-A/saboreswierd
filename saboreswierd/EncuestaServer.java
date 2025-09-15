import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;

import java.io.*;
import java.net.InetSocketAddress;
import java.sql.*;
import org.json.JSONObject;

public class EncuestaServer {
    public static void main(String[] args) throws Exception {
        // Servidor escuchando en el puerto 8080
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/guardarEncuesta", new GuardarEncuestaHandler());
        server.setExecutor(null);
        server.start();
        System.out.println("✅ Servidor backend corriendo en" (https://api.saboreswierd1.com/guardarEncuesta);
");
    }

    static class GuardarEncuestaHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange exchange) throws IOException {
            // Manejo de CORS
            exchange.getResponseHeaders().add("Access-Control-Allow-Origin", "*");
            exchange.getResponseHeaders().add("Access-Control-Allow-Methods", "POST, OPTIONS");
            exchange.getResponseHeaders().add("Access-Control-Allow-Headers", "Content-Type");

            // Responder a preflight OPTIONS
            if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
                exchange.sendResponseHeaders(204, -1); // No Content
                return;
            }

            if ("POST".equalsIgnoreCase(exchange.getRequestMethod())) {
                try {
                    // Leer JSON enviado desde el frontend
                    InputStreamReader isr = new InputStreamReader(exchange.getRequestBody(), "utf-8");
                    BufferedReader br = new BufferedReader(isr);
                    StringBuilder sb = new StringBuilder();
                    String line;
                    while ((line = br.readLine()) != null) {
                        sb.append(line);
                    }
                    JSONObject json = new JSONObject(sb.toString());

                    // Datos del formulario
                    String p1 = json.getString("p1");
                    String p2 = json.getString("p2");
                    String p3 = json.getString("p3");
                    int p4 = json.getInt("p4");
                    String p5 = json.getString("p5");
                    String p6 = json.getString("p6");
                    String p7 = json.getString("p7");
                    String p8 = json.getString("p8");
                    String p9 = json.optString("p9", null);
                    int p10 = json.getInt("p10");

                    // Conexión a Supabase PostgreSQL
                    String url = "jdbc:postgresql://db.wcofnafspzoazhtrzkmj.supabase.co:5432/postgres";
                    String user = "postgres";
                    String password = "K1fP07ghkfNyMOnO";

                    try (Connection conn = DriverManager.getConnection(url, user, password)) {
                        // Usar tabla saboreswierd1
                        String sql = "INSERT INTO saboreswierd1 (p1,p2,p3,p4,p5,p6,p7,p8,p9,p10) VALUES (?,?,?,?,?,?,?,?,?,?)";
                        PreparedStatement stmt = conn.prepareStatement(sql);
                        stmt.setString(1, p1);
                        stmt.setString(2, p2);
                        stmt.setString(3, p3);
                        stmt.setInt(4, p4);
                        stmt.setString(5, p5);
                        stmt.setString(6, p6);
                        stmt.setString(7, p7);
                        stmt.setString(8, p8);
                        stmt.setString(9, p9);
                        stmt.setInt(10, p10);

                        stmt.executeUpdate();
                        String response = "{\"status\":\"ok\",\"message\":\"✅ Encuesta guardada en Supabase (saboreswierd1)\"}";
                        sendResponse(exchange, 200, response);
                    } catch (SQLException e) {
                        e.printStackTrace();
                        String response = "{\"status\":\"error\",\"message\":\"❌ Error en BD: " + e.getMessage() + "\"}";
                        sendResponse(exchange, 500, response);
                    }

                } catch (Exception ex) {
                    ex.printStackTrace();
                    String response = "{\"status\":\"error\",\"message\":\"❌ Error procesando la solicitud\"}";
                    sendResponse(exchange, 400, response);
                }
            } else {
                // Método no permitido
                exchange.sendResponseHeaders(405, -1);
            }
        }

        private void sendResponse(HttpExchange exchange, int statusCode, String response) throws IOException {
            byte[] bytes = response.getBytes("UTF-8");
            exchange.sendResponseHeaders(statusCode, bytes.length);
            OutputStream os = exchange.getResponseBody();
            os.write(bytes);
            os.close();
        }
    }
}
