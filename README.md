# MakePay SAP Commerce Extension

SAP Commerce Cloud extension skeleton for MakePay hosted checkout links.

## Features

- `makepaypaymentcore` extension metadata.
- Spring bean wiring for MakePay API client, payment service, and facade.
- Hosted payment info item type for MakePay UID/URL storage.
- Service method to create MakePay payment links from carts.
- Roadmap for payment command adapter and OCC endpoints.

## SAP Commerce Direction

SAP Commerce Cloud's `payment` extension is the foundation for PSP adapters.
This repository starts with a hosted-checkout adapter skeleton that can be wired
into Accelerator, OCC, or Composable Storefront projects.

- [SAP payment extension](https://help.sap.com/docs/SAP_COMMERCE_CLOUD_PUBLIC_CLOUD/e1391e5265574bfbb56ca4c0573ba1dc/8c25f07586691014bc1fecf207503685.html)
- [Payment in OCC](https://help.sap.com/docs/SAP_COMMERCE_CLOUD_PUBLIC_CLOUD/3476714bba0b4cb9b3eb58c270e44439/8c261cad866910149bcad3d2c5be5f37.html)

## Configuration

Set these platform properties through your environment-specific configuration:

```properties
makepay.baseUrl=https://www.makecrypto.io
makepay.keyId=...
makepay.keySecret=...
makepay.returnUrl=https://shop.example.com/payment-return
```

## Development

```bash
npm test
npm run validate
```

