package app;
import model.Voucher;
import model.SalesInvoice;
import model.CreditNote;
import model.DebitNote;
import model.WithholdingVoucher;

import export.XmlExporter;
import export.PdfExporter;
import export.JsonExporter;
import export.EdiExporter;

import delivery.EmailChannel;
import delivery.WhatsAppChannel;
import delivery.WebPortalChannel;

import signature.LocalSignature;
import signature.CloudSignature;
import signature.HsmSignature;

/**
 *  Class main
 * @author User
 */
public class InvoicingBridge {

    public static void main(String[] args) {

        System.out.println("ELECTRONIC INVOICING\n");

        // Combination 1: SalesInvoice + XML + Email + Local signature
        System.out.println("Combination 1");
        Voucher v1 = new SalesInvoice("001", 150000,
                new XmlExporter(), new EmailChannel(), new LocalSignature());
        v1.process();

        // Combination 2: CreditNote + PDF + WhatsApp + Cloud signature
        System.out.println("\nCombination 2");
        Voucher v2 = new CreditNote("002", 45000,
                new PdfExporter(), new WhatsAppChannel(), new CloudSignature());
        v2.process();

        // Combination 3: DebitNote + JSON + Web Portal + HSM signature
        System.out.println("\nCombination 3");
        Voucher v3 = new DebitNote("003", 32000,
                new JsonExporter(), new WebPortalChannel(), new HsmSignature());
        v3.process();

        // Combination 4: WithholdingVoucher + XML + WhatsApp + Local signature
        System.out.println("\nCombination 4");
        Voucher v4 = new WithholdingVoucher("004", 15000,
                new XmlExporter(), new WhatsAppChannel(), new LocalSignature());
        v4.process();

        // Combination 5: SalesInvoice + PDF + Email + HSM signature
        System.out.println("\nCombination 5");
        Voucher v5 = new SalesInvoice("005", 980000,
                new PdfExporter(), new EmailChannel(), new HsmSignature());
        v5.process();

        // Combination 6: extension - new EdiExporter format.
        // Voucher and its 4 subclasses were not touched.
        System.out.println("\nCombination 6 (extension: EdiExporter)");
        Voucher v6 = new CreditNote("006", 75000,
                new EdiExporter(), new WebPortalChannel(), new CloudSignature());
        v6.process();

        System.out.println("\nEND");
    }
}
