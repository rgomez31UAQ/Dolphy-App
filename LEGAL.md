# Legal disclaimer

Dolphy bundles tools for infrared, Bluetooth/BLE, NFC, local-network, USB, and
HID experimentation (including BLE advertising/spam modes, Bond Spam,
Bluetooth stress tests, IR Jammer/IR Storm, NFC emulation, and network
discovery tools). Read this before you install, build, or use the app.

## No warranty, use at your own risk

Dolphy is provided **"AS IS", WITHOUT WARRANTY OF ANY KIND**, express or
implied, including but not limited to the warranties of merchantability,
fitness for a particular purpose, and non-infringement, as stated in the
[GNU GPL v3](LICENSE) (see sections 15–16, "Disclaimer of Warranty" and
"Limitation of Liability"). In no event shall the authors, contributors, or
maintainers be liable for any claim, damages, data loss, bricked or damaged
hardware, interference with third-party devices or networks, or any other
liability arising from the use of, or inability to use, this software, even
if advised of the possibility of such damage.

## Intended use — authorized testing only

Dolphy is intended for:

- testing, inspecting, and interoperating with devices and networks **you
  own or are explicitly authorized to test** (e.g. your own phone, remotes,
  tags, routers, printers, and paired peripherals);
- security research, education, and authorized penetration testing engaged
  under a written agreement or statutory permission;
- hobbyist and development use in a lab or otherwise controlled setting.

Dolphy is **not** intended, designed, or licensed for use against systems,
devices, or networks you do not own or do not have explicit, informed,
prior authorization to access or test. This includes (non-exhaustively):

- sending IR, BLE, or NFC signals to disrupt, jam, spoof, pair with, or
  otherwise interfere with devices belonging to other people;
- Bluetooth/BLE "spam" or stress-test features used to harass, deny
  service to, or disrupt third-party devices (cars, headphones, speakers,
  Android/iOS/Windows notification pop-ups, etc.) without consent;
- scanning, probing, or accessing networks, printers, cameras, or other
  endpoints without the network/device owner's permission;
- reading, cloning, writing, or emulating NFC tags or payment/access
  credentials you are not authorized to interact with;
- any use that violates applicable telecommunications, radio-spectrum,
  computer-misuse, wiretapping, data-protection, or other local, national,
  or international law.

## Your responsibility

**You are solely responsible for how you use this software.** Laws governing
radio transmission (IR/RF/BLE), wireless interference, unauthorized access
to computer systems and networks, and electronic surveillance vary by
country, state/province, and locality, and can carry serious civil and
criminal penalties. Before using any tool in this app, you must:

1. confirm you own the target device/network, or hold clear, informed,
   prior authorization from its owner or operator to test it;
2. confirm your intended use complies with all laws and regulations that
   apply to you, to the target, and to any jurisdiction the signal or
   traffic crosses;
3. comply with the terms of service of any network, platform, or device
   manufacturer involved;
4. stop immediately if a tool causes unintended interference, disruption,
   or harm to a device, network, or person.

If you are unsure whether a particular use is lawful or authorized, do not
perform it, and seek your own legal advice.

## Third-party names, trademarks, and components

References in Dolphy's UI, documentation, or source to third-party
companies and products — including Apple, Android, Google, Samsung, Xiaomi,
Vivo, Microsoft/Windows, Flipper Zero/Flipper Devices, and others — are used
only to describe interoperability (e.g. the manufacturer-specific BLE
advertisement formats a given mode emulates) and are the property of their
respective owners. This project is **not affiliated with, endorsed by, or
sponsored by** any of those companies.

Dolphy includes third-party code, data, and assets (e.g. Flipper-IRDB,
Flipper firmware remote collections, and BLE manufacturer-prefix data) under
their own licenses; see the [README](README.md#license-and-credits) and the
notices bundled alongside each component. Inclusion of a protocol,
manufacturer ID, or compatibility note is informational and does not imply
that a device using it is insecure or that bypassing its protections is
authorized or lawful.

## Plugins

The plugin system lets you load third-party `.dolphyplugin` files that run
inside the app process. The app's safe mode and plugin declarations are not
an operating-system sandbox and do not vet plugin behavior. Only install
plugins from sources you trust; you are responsible for anything a plugin
you install does on your device.

## No legal advice

Nothing in this document, the README, or the app's documentation is legal
advice. If you need guidance on whether your intended use is lawful, consult
a qualified lawyer in your jurisdiction.

## Changes

This disclaimer may be updated as the project evolves. The version in effect
at the time of your use of a given release is the one included in that
release's source tree.
