package delivery;

public class WhatsAppChannel implements DeliveryChannel {
    @Override
    public void send(String content) {
        System.out.println("[WHATSAPP] Sending: " + content);
    }
}
