package signature;

public class HsmSignature implements SignatureProvider {
    @Override
    public void sign(String content) {
        System.out.println("[HSM SIGNATURE] Signing: " + content);
    }
}
