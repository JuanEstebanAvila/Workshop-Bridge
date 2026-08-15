package model;

import export.FormatExporter;
import delivery.DeliveryChannel;
import signature.SignatureProvider;

public abstract class Voucher {

    protected FormatExporter exporter;
    protected DeliveryChannel channel;
    protected SignatureProvider signature;

    public Voucher(FormatExporter exporter, DeliveryChannel channel, SignatureProvider signature) {
        this.exporter = exporter;
        this.channel = channel;
        this.signature = signature;
    }

    protected abstract String buildContent();

    public void process() {
        String content = buildContent();
        exporter.export(content);
        channel.send(content);
        signature.sign(content);
    }
}
