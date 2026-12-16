package com.mu.telephonyapi;

import android.Manifest;
import android.app.Activity;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.telephony.TelephonyManager;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private static final int PHONE_PERMISSION_REQUEST = 101;
    private TelephonyManager telephonyManager;
    private TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        telephonyManager = (TelephonyManager) getSystemService(TELEPHONY_SERVICE);
        createScreen();

        if (checkSelfPermission(Manifest.permission.READ_PHONE_STATE)
                == PackageManager.PERMISSION_GRANTED) {
            showTelephonyInformation();
        } else {
            requestPermissions(
                    new String[]{Manifest.permission.READ_PHONE_STATE},
                    PHONE_PERMISSION_REQUEST
            );
        }
    }

    private void createScreen() {
        LinearLayout mainLayout = new LinearLayout(this);
        mainLayout.setOrientation(LinearLayout.VERTICAL);
        mainLayout.setPadding(24, 24, 24, 24);

        TextView title = new TextView(this);
        title.setText("Telephony API Information");
        title.setTextSize(23);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 8, 0, 24);
        mainLayout.addView(title);

        Button refreshButton = new Button(this);
        refreshButton.setText("GET PHONE INFORMATION");
        refreshButton.setOnClickListener(v -> {
            if (checkSelfPermission(Manifest.permission.READ_PHONE_STATE)
                    == PackageManager.PERMISSION_GRANTED) {
                showTelephonyInformation();
            } else {
                requestPermissions(
                        new String[]{Manifest.permission.READ_PHONE_STATE},
                        PHONE_PERMISSION_REQUEST
                );
            }
        });
        mainLayout.addView(refreshButton);

        resultText = new TextView(this);
        resultText.setTextSize(17);
        resultText.setPadding(8, 24, 8, 8);
        resultText.setText("Allow phone permission to view telephony information.");
        mainLayout.addView(resultText);

        ScrollView scrollView = new ScrollView(this);
        scrollView.addView(mainLayout);
        setContentView(scrollView);
    }

    private void showTelephonyInformation() {
        if (checkSelfPermission(Manifest.permission.READ_PHONE_STATE)
                != PackageManager.PERMISSION_GRANTED) {
            resultText.setText("READ_PHONE_STATE permission is required.");
            return;
        }

        if (telephonyManager == null) {
            resultText.setText("Telephony service is not available on this device.");
            return;
        }

        String deviceSoftwareVersion = "Not available";
        String networkOperator = "Not available";
        String carrier = "Not available";
        String network = "Unknown";

        try {
            String version = telephonyManager.getDeviceSoftwareVersion();
            if (version != null && !version.isEmpty()) {
                deviceSoftwareVersion = version;
            }

            String operator = telephonyManager.getNetworkOperator();
            if (operator != null && !operator.isEmpty()) {
                networkOperator = operator;
            }

            String operatorName = telephonyManager.getNetworkOperatorName();
            if (operatorName != null && !operatorName.isEmpty()) {
                carrier = operatorName;
            }

            int networkType = telephonyManager.getNetworkType();
            switch (networkType) {
                case TelephonyManager.NETWORK_TYPE_GPRS:
                case TelephonyManager.NETWORK_TYPE_EDGE:
                case TelephonyManager.NETWORK_TYPE_CDMA:
                case TelephonyManager.NETWORK_TYPE_1xRTT:
                case TelephonyManager.NETWORK_TYPE_IDEN:
                    network = "2G";
                    break;

                case TelephonyManager.NETWORK_TYPE_UMTS:
                case TelephonyManager.NETWORK_TYPE_HSDPA:
                case TelephonyManager.NETWORK_TYPE_HSUPA:
                case TelephonyManager.NETWORK_TYPE_HSPA:
                case TelephonyManager.NETWORK_TYPE_HSPAP:
                case TelephonyManager.NETWORK_TYPE_EVDO_0:
                case TelephonyManager.NETWORK_TYPE_EVDO_A:
                case TelephonyManager.NETWORK_TYPE_EVDO_B:
                case TelephonyManager.NETWORK_TYPE_EHRPD:
                    network = "3G";
                    break;

                case TelephonyManager.NETWORK_TYPE_LTE:
                    network = "4G";
                    break;

                case TelephonyManager.NETWORK_TYPE_NR:
                    network = "5G";
                    break;

                default:
                    network = "Unknown / not connected";
                    break;
            }
        } catch (SecurityException e) {
            resultText.setText("Permission denied. Please allow Phone permission in Settings.");
            return;
        } catch (Exception e) {
            resultText.setText("Unable to read telephony information: " + e.getMessage());
            return;
        }

        String information =
                "Device Software Version: " + deviceSoftwareVersion + "\n\n" +
                "Network Operator: " + networkOperator + "\n\n" +
                "Carrier Name: " + carrier + "\n\n" +
                "Network Type: " + network;

        resultText.setText(information);
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, String[] permissions,
                                           int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == PHONE_PERMISSION_REQUEST) {
            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                showTelephonyInformation();
            } else {
                resultText.setText("Phone permission was denied. Grant permission to display "
                        + "network and carrier details.");
                Toast.makeText(this, "READ_PHONE_STATE permission denied",
                        Toast.LENGTH_LONG).show();
            }
        }
    }
}
