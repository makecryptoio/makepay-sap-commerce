# Setup

## 1. Add Extension

Add `makepaypaymentcore` to `localextensions.xml`.

## 2. Configure Properties

```properties
makepay.baseUrl=https://www.makecrypto.io
makepay.keyId=...
makepay.keySecret=...
makepay.returnUrl=https://shop.example.com/payment-return
```

## 3. Update Types

Run system update so `MakePayPaymentInfo` is created.

## 4. Wire Checkout

Use `makePayPaymentFacade.createPaymentLinkForCart(cartModel)` from your
checkout step or OCC endpoint, then redirect shoppers to the returned URL.

