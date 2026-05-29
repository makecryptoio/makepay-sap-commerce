import assert from 'node:assert/strict';
import { readFileSync } from 'node:fs';
import test from 'node:test';

test('extension declares payment dependencies', () => {
  const extensionInfo = readFileSync('makepaypaymentcore/extensioninfo.xml', 'utf8');
  assert.match(extensionInfo, /makepaypaymentcore/);
  assert.match(extensionInfo, /requires-extension name="payment"/);
});

test('Spring wiring exposes MakePay beans', () => {
  const spring = readFileSync('makepaypaymentcore/resources/makepaypaymentcore-spring.xml', 'utf8');
  assert.match(spring, /makePayClient/);
  assert.match(spring, /makePayPaymentService/);
  assert.match(spring, /makepay\.keyId/);
});

test('client calls MakePay Partner API with headers', () => {
  const client = readFileSync('makepaypaymentcore/src/io/makepay/sapcommerce/client/MakePayClient.java', 'utf8');
  assert.match(client, /X-MakeCrypto-Key-Id/);
  assert.match(client, /X-MakeCrypto-Key-Secret/);
  assert.match(client, /payment-links/);
});

