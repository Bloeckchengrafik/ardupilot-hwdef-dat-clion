# ArduPilot Hardware Definitions

**THIS IS SLOP**

A small IntelliJ Platform plugin for editing ArduPilot board definitions in CLion 2026.2, targeting build CL-262.10968.176. It recognizes `hwdef.dat`, `hwdef-bl.dat`, and `hwdef-*.dat`. It highlights directives, MCU pins, numbers, strings, include paths, and comments. The IDE's **Comment with Line Comment** action toggles `#` comments.

To highlight a shared fragment such as `fmuv3.inc`, add that exact filename under **Settings → Editor → File Types → ArduPilot Hwdef**.

## Install

Open **Settings → Plugins**, open the gear menu, and choose **Install Plugin from Disk**. Select the plugin ZIP and restart if prompted.

## Build

With JDK 25 and a local CLion 2026.2.3.1 installation, run `./build.sh /path/to/clion-2026.2.3.1`. The plugin ZIP is in `build/distributions/`.
