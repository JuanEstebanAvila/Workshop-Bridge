package model;

import export.FormatExporter;
import delivery.DeliveryChannel;
import signature.SignatureProvider;

public class CreditNote extends Voucher {

    private String number;
    private double amount;

    public CreditNote(String number, double amount,
                       FormatExporter exporter, DeliveryChannel channel, SignatureProvider signature) {
        super(exporter, channel, signature);
        this.number = number;
        this.amount = amount;
    }

    @Override
    protected String buildContent() {
        return "Credit Note #" + number + " - Amount: " + amount;
    }
}
