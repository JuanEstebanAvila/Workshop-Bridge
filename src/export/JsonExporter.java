package export;

public class JsonExporter implements FormatExporter {
    @Override
    public void export(String content) {
        System.out.println("[JSON] Exporting: " + content);
    }
}
