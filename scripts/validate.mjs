import { existsSync, readFileSync, readdirSync, statSync } from 'node:fs';
import { join, relative } from 'node:path';

const root = process.cwd();
const requiredFiles = [
  'README.md',
  'package.json',
  'makepaypaymentcore/extensioninfo.xml',
  'makepaypaymentcore/resources/items.xml',
  'makepaypaymentcore/resources/makepaypaymentcore-spring.xml',
  'makepaypaymentcore/src/io/makepay/sapcommerce/client/MakePayClient.java',
  'makepaypaymentcore/src/io/makepay/sapcommerce/service/MakePayPaymentService.java',
  'makepaypaymentcore/src/io/makepay/sapcommerce/facade/MakePayPaymentFacade.java',
  'test/extension.test.js',
  'docs/SETUP.md',
  'docs/ROADMAP.md',
  'docs/REPOSITORY_PROTECTION.md',
  'SECURITY.md',
  'CONTRIBUTING.md',
  'LICENSE',
  '.github/workflows/validate.yml',
  '.github/dependabot.yml',
];

const forbidden = [
  new RegExp('Jo' + 'zef', 'i'),
  new RegExp('orange' + 'btc', 'i'),
  new RegExp('vcp' + '_[A-Za-z0-9]+'),
  new RegExp('sbp' + '_[A-Za-z0-9]+'),
  new RegExp('Payments' + '2025'),
];

function fail(message) {
  console.error(`validate: ${message}`);
  process.exitCode = 1;
}

function walk(dir) {
  const entries = [];
  for (const name of readdirSync(dir)) {
    if (['.git', 'node_modules'].includes(name)) continue;
    const path = join(dir, name);
    const stat = statSync(path);
    if (stat.isDirectory()) entries.push(...walk(path));
    else entries.push(path);
  }
  return entries;
}

for (const file of requiredFiles) {
  if (!existsSync(join(root, file))) fail(`missing ${file}`);
}

const extensionInfo = readFileSync(join(root, 'makepaypaymentcore/extensioninfo.xml'), 'utf8');
for (const expected of ['makepaypaymentcore', 'payment', 'commercefacades']) {
  if (!extensionInfo.includes(expected)) fail(`extensioninfo.xml missing ${expected}`);
}

const client = readFileSync(join(root, 'makepaypaymentcore/src/io/makepay/sapcommerce/client/MakePayClient.java'), 'utf8');
for (const expected of ['RestTemplate', 'X-MakeCrypto-Key-Id', 'X-MakeCrypto-Key-Secret', '/api/partner/v1/makepay/payment-links']) {
  if (!client.includes(expected)) fail(`MakePayClient.java missing ${expected}`);
}

for (const path of walk(root)) {
  const rel = relative(root, path);
  const content = readFileSync(path, 'utf8');
  for (const pattern of forbidden) {
    if (pattern.test(content)) fail(`${rel} contains forbidden pattern ${pattern}`);
  }
}

if (process.exitCode) process.exit();
console.log('validate: SAP Commerce extension metadata and safety checks passed');

