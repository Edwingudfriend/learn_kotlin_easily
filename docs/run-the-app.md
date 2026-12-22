# Run the App on an Emulator or a Phone

The shop app needs Android 7.0 (API 24) or newer. It cannot run on an iPhone. Menu names differ a little between phone makers and Android Studio versions.

## Option 1: Emulator in Android Studio

1. Open **Tools > Device Manager**.
2. Click **+** (**Create Virtual Device**).
3. Choose a phone, such as **Pixel 6**, and click **Next**.
4. Pick a system image with **API 24 or higher** (download it if asked), then click **Finish**.
5. Press the play button next to the device to start it.
6. Select it in the top toolbar and click the green **Run** button.

If it is slow or will not start, check that **virtualization** is turned on in your computer's BIOS and free some RAM. A real phone is lighter on your computer.

## Option 2: Android phone with a USB cable

1. On the phone, open **Settings > About phone** and tap **Build number** 7 times.
2. Open **Developer options** (often under **Settings > System**) and turn on **USB debugging**.
3. Connect the phone with a cable that carries data, not only charging.
4. Tap **Allow** on the "Allow USB debugging?" message.
5. Select your phone in the Android Studio toolbar and click **Run**.

On Windows, if the phone does not appear, install the phone maker's USB driver (or **Google USB Driver** from the SDK Manager for Pixel phones).

## Option 3: Android phone over Wi-Fi (Android 11 or newer)

1. Connect the phone and computer to the same Wi-Fi.
2. In **Developer options**, turn on **Wireless debugging**.
3. In Android Studio, open **Device Manager** and choose **Pair using Wi-Fi**.
4. On the phone, tap **Wireless debugging > Pair device with QR code** and scan the code.
5. Select the phone and click **Run**.
