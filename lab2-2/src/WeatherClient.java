import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

//WeatherClient：客户端，连接服务器并发送城市名查询天气。
public class WeatherClient {
    private static final String SERVER_IP = "127.0.0.1";
    private static final int SERVER_PORT = 8006;
    public static void main(String[] args) {
        
        System.out.println("正在尝试连接天气查询服务器...");
        
        try (
            // 1. 连接服务器
            Socket socket = new Socket(SERVER_IP, SERVER_PORT);
            // 2. 获取输出流，发送城市名
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            // 3. 获取输入流，读取服务器返回
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            // 4. 获取用户输入
            Scanner scanner = new Scanner(System.in)
        ) {
            System.out.println("连接成功! 服务器地址: " + SERVER_IP + ":" + SERVER_PORT);
            System.out.println("---");
            
            while (true) {
                System.out.print("请输入要查询的城市名 (输入 'exit' 退出): ");
                String city = scanner.nextLine();

                if (city.equalsIgnoreCase("exit")) {
                    break;
                }
                
                if (city.trim().isEmpty()) {
                    continue;
                }

                // A. 发送城市名给服务器
                out.println(city);

                // B. 接收并显示服务器返回的天气信息
                String response = in.readLine();
                if (response != null) {
                    System.out.println("服务器返回: " + response);
                }
                break;
            }
        } catch (Exception e) {
            System.err.println("客户端连接失败或通信错误: " + e.getMessage());
            System.err.println("请确保服务器已启动并在监听端口 " + SERVER_PORT + "。");
        }
        
        System.out.println("\n客户端程序已退出。");
    }
}