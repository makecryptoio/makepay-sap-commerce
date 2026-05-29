package io.makepay.sapcommerce.client;

import java.util.Map;

public class PaymentLinkResult {
    private Map<String, Object> paymentLink;

    public String getUid() {
        final Object value = paymentLink == null ? null : paymentLink.get("uid");
        return value == null ? "" : String.valueOf(value);
    }

    public String getUrl() {
        if (paymentLink == null) {
            return "";
        }
        final Object value = paymentLink.containsKey("url") ? paymentLink.get("url") : paymentLink.get("checkoutUrl");
        return value == null ? "" : String.valueOf(value);
    }

    public Map<String, Object> getPaymentLink() {
        return paymentLink;
    }

    public void setPaymentLink(final Map<String, Object> paymentLink) {
        this.paymentLink = paymentLink;
    }
}

