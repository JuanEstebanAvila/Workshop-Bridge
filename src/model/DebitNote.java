package model;

import export.FormatExporter;
import delivery.DeliveryChannel;
import signature.SignatureProvider;

public class DebitNote extends Voucher {

    private String number;
    private double amount;

    public DebitNote(String number, double amount,
                      FormatExporter exporter, DeliveryChannel channel, SignatureProvider signature) {
        super(exporter, channel, signature);
        this.number = number;
        this.amount = amount;
    }

    @Override
    protected String buildContent() {
        return "Debit Note #" + number + " - Amount: " + amount;
    }
}
