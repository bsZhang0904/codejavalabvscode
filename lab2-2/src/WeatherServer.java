import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.HashMap;
import java.util.Map;
//WeatherServer：服务器端，监听指定端口并返回天气数据
public class WeatherServer {
    private static final int PORT = 8006;
    
    // 模拟天气数据
    private static final Map<String, String> weatherData = new HashMap<>();
    static {
        weatherData.put("BEIJING", "31°C and sunny");
        weatherData.put("SHANGHAI", "28°C and cloudy");
        weatherData.put("NEW YORK", "15°C and rainy");
        weatherData.put("LONDON", "10°C and fog");
    }

    public static void main(String[] args) {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("正在监听端口 " + PORT);
            // 服务器无限循环，等待客户端连接
            while (true) {
                // 阻塞，直到有客户端连接
                Socket clientSocket = serverSocket.accept(); 
                // 启动一个新线程来处理客户端请求，以支持多个客户端连接
                new ClientHandler(clientSocket).start();
            }
        } catch (Exception e) {
            System.err.println("Server 发生错误: " + e.getMessage());
        }
    }    
     //ClientHandler 类：处理单个客户端连接的线程。
    private static class ClientHandler extends Thread {
        private final Socket clientSocket;
        public ClientHandler(Socket socket) {
            this.clientSocket = socket;
            System.out.println("客户端已连接: " + socket.getInetAddress().getHostAddress());
        }
        @Override
        public void run() {
            try (
                // 获取输入流，读取客户端数据
                BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
                // 获取输出流，发送数据给客户端，true 表示自动刷新
                PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)
            ) {
                String city;
                // 读取客户端发来的城市名
                while ((city = in.readLine()) != null) {
                    System.out.println("收到查询请求: " + city);                   
                    // 查询天气数据
                    String weather = getWeather(city);                    
                    // 返回给客户端
                    out.println(weather);                     
                    // 假设客户端只查询一次后断开
                    break; 
                }
            } catch (Exception e) {
                // 客户端连接中断或发生其他错误
                System.err.println("ClientHandler 错误: " + e.getMessage());
            } finally {
                try {
                    clientSocket.close();
                    System.out.println("客户端连接断开: " + clientSocket.getInetAddress().getHostAddress());
                } catch (Exception e) {
                    // 忽略关闭时的错误
                }
            }
        }        
        private String getWeather(String city) {
            String cityKey = city.toUpperCase().trim();
            String weather = weatherData.get(cityKey);
            if (weather == null) {
                return city + ": City not found or weather data unavailable.";
            }
            return city + ": " + weather;
        }
    }
}
