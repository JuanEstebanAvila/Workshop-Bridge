package delivery;

public class WebPortalChannel implements DeliveryChannel {
    @Override
    public void send(String content) {
        System.out.println("[WEB PORTAL] Sending: " + content);
    }
}
