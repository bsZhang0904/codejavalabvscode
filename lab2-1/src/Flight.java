//Flight 类：表示航班，是多线程环境下的共享资源。

public class Flight {
    // 航班编号
    private final String flightNumber;
    // 总座位数
    private final int totalSeats;
    // 已预订座位数
    private int bookedSeats;

    public Flight(String flightNumber, int totalSeats) {
        this.flightNumber = flightNumber;
        this.totalSeats = totalSeats;
        this.bookedSeats = 0;
    }  
     //订票方法：使用 synchronized 确保同一时间只有一个线程执行此操作。
     //@return 订票是否成功
    public synchronized boolean book(String customerName) {
        // 检查是否还有座位
        if (bookedSeats < totalSeats) {
            bookedSeats++;
            System.out.println(customerName + " 成功预订 " + flightNumber + "。当前已订座位: " + bookedSeats + "/" + totalSeats);
            // 通知可能在等待座位的其他线程
            notifyAll();
            return true;
        } else {
            System.out.println(customerName + " 订票失败。航班 " + flightNumber + " 已满。当前已订座位: " + bookedSeats + "/" + totalSeats);
            return false;
        }
    }

    //取消订票方法：使用 synchronized 确保操作的原子性。
    public synchronized boolean cancel(String customerName) {
        // 检查是否有已订的座位可以取消（防止负数）
        if (bookedSeats > 0) {
            bookedSeats--;
            System.out.println(customerName + " 成功取消预订 " + flightNumber + "。当前已订座位: " + bookedSeats + "/" + totalSeats);
            // 通知可能在等待座位的其他线程
            notifyAll();
            return true;
        } else {
            System.out.println(customerName + " 取消失败。航班 " + flightNumber + " 无预订可取消。");
            return false;
        }
    }

    public int getBookedSeats() {
        return bookedSeats;
    }
}