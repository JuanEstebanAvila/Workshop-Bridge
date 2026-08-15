package export;

/** Extension: new format added */
public class EdiExporter implements FormatExporter {
    @Override
    public void export(String content) {
        System.out.println("[EDI] Exporting: " + content);
    }
}
