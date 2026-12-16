TELEPHONY API - ANDROID APPLICATION (JAVA)

Package name: com.mu.telephonyapi
Project name: TelephonyAPI

PURPOSE
This application demonstrates Android TelephonyManager APIs to read available
mobile network and carrier information from the device.

INFORMATION DISPLAYED
- Device software version
- Network operator code
- Network operator / carrier name
- Network type: 2G, 3G, 4G, 5G, or Unknown

ANDROID API USED
- TelephonyManager
- getDeviceSoftwareVersion()
- getNetworkOperator()
- getNetworkOperatorName()
- getNetworkType()
- READ_PHONE_STATE runtime permission

HOW TO OPEN AND RUN
1. Extract TelephonyAPI.zip.
2. Open Android Studio.
3. Select File > Open.
4. Select the extracted TelephonyAPI folder.
5. Wait for Gradle Sync to complete.
6. Run the app on a physical Android phone with a SIM card for the most useful results.
7. When asked, allow the Phone permission.
8. Tap GET PHONE INFORMATION to refresh the displayed information.

IMPORTANT
- A physical phone with an active SIM is recommended. An emulator may show Unknown
  or unavailable values.
- Android restricts some telephony details depending on device, SIM, Android version,
  and carrier. Some values may therefore display as Not available.
- This ZIP contains the Android Studio source project. It does not contain a prebuilt APK.
