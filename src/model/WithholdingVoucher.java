package model;

import export.FormatExporter;
import delivery.DeliveryChannel;
import signature.SignatureProvider;

public class WithholdingVoucher extends Voucher {

    private String number;
    private double withheldAmount;

    public WithholdingVoucher(String number, double withheldAmount,
                               FormatExporter exporter, DeliveryChannel channel, SignatureProvider signature) {
        super(exporter, channel, signature);
        this.number = number;
        this.withheldAmount = withheldAmount;
    }

    @Override
    protected String buildContent() {
        return "Withholding Voucher #" + number + " - Withheld: " + withheldAmount;
    }
}
