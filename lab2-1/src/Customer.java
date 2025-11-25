import java.util.Random;
//Customer 类：作为线程，模拟客户的订票行为。
public class Customer extends Thread {
    private final Flight flight;
    private final String customerName;
    private final Random random = new Random();
    // 记录是否已成功订票，以便后续取消
    private boolean hasBooked = false;
    public Customer(String customerName, Flight flight) {
        this.customerName = customerName;
        this.flight = flight;
        // 设置线程名方便输出追踪
        setName(customerName);
    }
    @Override
    public void run() {
        // 1. 尝试订票
        System.out.println(customerName + " 正在尝试订票...");
        hasBooked = flight.book(customerName);
        // 2. 随机取消订单（只有成功订票的客户才会尝试取消）
        if (hasBooked && random.nextInt(100) < 30) { // 30% 几率取消
            try {
                // 等待一段时间
                Thread.sleep(random.nextInt(500)); 
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            System.out.println(customerName + " 决定稍后取消订单...");
            flight.cancel(customerName);
            hasBooked = false;
        }
    }
}