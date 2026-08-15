package delivery;

public class EmailChannel implements DeliveryChannel {
    @Override
    public void send(String content) {
        System.out.println("[EMAIL] Sending: " + content);
    }
}
