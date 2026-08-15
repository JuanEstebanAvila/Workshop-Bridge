package export;

public class XmlExporter implements FormatExporter {
    @Override
    public void export(String content) {
        System.out.println("[XML] Exporting: " + content);
    }
}
