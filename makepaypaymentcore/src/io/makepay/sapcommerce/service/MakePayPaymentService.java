package io.makepay.sapcommerce.service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import de.hybris.platform.core.model.order.CartModel;
import io.makepay.sapcommerce.client.MakePayClient;
import io.makepay.sapcommerce.client.PaymentLinkResult;

public class MakePayPaymentService {
    private MakePayClient makePayClient;
    private String returnUrl;

    public PaymentLinkResult createPaymentLinkForCart(final CartModel cart) {
        return makePayClient.createPaymentLink(createPayload(cart));
    }

    protected Map<String, Object> createPayload(final CartModel cart) {
        final Map<String, Object> metadata = new HashMap<>();
        metadata.put("source", "sap-commerce");
        metadata.put("cartCode", cart.getCode());
        metadata.put("site", cart.getSite() == null ? null : cart.getSite().getUid());

        final Map<String, Object> payload = new HashMap<>();
        payload.put("title", "SAP Commerce cart " + cart.getCode());
        payload.put("amount", amount(cart));
        payload.put("currency", cart.getCurrency() == null ? "USD" : cart.getCurrency().getIsocode());
        payload.put("returnUrl", returnUrl);
        payload.put("successUrl", returnUrl);
        payload.put("failureUrl", returnUrl);
        payload.put("metadata", metadata);
        return payload;
    }

    private String amount(final CartModel cart) {
        final BigDecimal total = BigDecimal.valueOf(cart.getTotalPrice() == null ? 0D : cart.getTotalPrice());
        return total.setScale(2, BigDecimal.ROUND_HALF_UP).toPlainString();
    }

    public void setMakePayClient(final MakePayClient makePayClient) {
        this.makePayClient = makePayClient;
    }

    public void setReturnUrl(final String returnUrl) {
        this.returnUrl = returnUrl;
    }
}

