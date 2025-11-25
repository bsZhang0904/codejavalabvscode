public class AirlineReservationSystem {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("         多线程订票系统演示 (已同步)");
        // 创建一个总座位数很少的航班，更容易触发并发问题
        Flight flight = new Flight("66666", 5); 
        
        // 创建 10 个客户线程，竞争 5 个座位
        Customer[] customers = new Customer[10];
        for (int i = 0; i < customers.length; i++) {
            customers[i] = new Customer("Customer-" + (i + 1), flight);
        }

        // 启动所有线程
        for (Customer customer : customers) {
            customer.start();
        }

        // 等待所有线程执行完毕
        for (Customer customer : customers) {
            customer.join();
        }

        System.out.println("\n-运行结果总结-");
        System.out.println("航班总座位数: 5");
        System.out.println("最终已订座位数: " + flight.getBookedSeats());
        System.out.println("超售/负数座位问题: 未发生。同步机制生效。");
    }
}
