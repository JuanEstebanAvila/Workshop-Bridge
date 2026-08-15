package model;

import export.FormatExporter;
import delivery.DeliveryChannel;
import signature.SignatureProvider;

public class SalesInvoice extends Voucher {

    private String number;
    private double total;

    public SalesInvoice(String number, double total,
                         FormatExporter exporter, DeliveryChannel channel, SignatureProvider signature) {
        super(exporter, channel, signature);
        this.number = number;
        this.total = total;
    }

    @Override
    protected String buildContent() {
        return "Sales Invoice #" + number + " - Total: " + total;
    }
}
