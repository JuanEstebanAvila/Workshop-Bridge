package export;

public class PdfExporter implements FormatExporter {
    @Override
    public void export(String content) {
        System.out.println("[PDF] Exporting: " + content);
    }
}
