package io.makepay.sapcommerce.facade;

import de.hybris.platform.core.model.order.CartModel;
import io.makepay.sapcommerce.client.PaymentLinkResult;
import io.makepay.sapcommerce.service.MakePayPaymentService;

public class MakePayPaymentFacade {
    private MakePayPaymentService makePayPaymentService;

    public PaymentLinkResult createPaymentLinkForCart(final CartModel cart) {
        return makePayPaymentService.createPaymentLinkForCart(cart);
    }

    public void setMakePayPaymentService(final MakePayPaymentService makePayPaymentService) {
        this.makePayPaymentService = makePayPaymentService;
    }
}

