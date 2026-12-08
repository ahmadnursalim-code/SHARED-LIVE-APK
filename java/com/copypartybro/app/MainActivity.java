package com.copypartybro.app;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebView;
import android.webkit.WebSettings;
import android.webkit.JavascriptInterface;
import android.widget.Toast;
import java.util.Random;

public class MainActivity extends Activity {
    WebView webView;
    String myCode = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        webView = new WebView(this);
        setContentView(webView);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setDomStorageEnabled(true);

        // Ini jembatannya: HTML bisa manggil Java!
        webView.addJavascriptInterface(new WebApp(), "Android");

        // Buka coba.html yang ada di dalem APK
        webView.loadUrl("file:///android_asset/coba.html");
    }

    public class WebApp {
        // Dipanggil kalau di HTML pencet JADI HOST
        @JavascriptInterface
        public String jadiHost() {
            Random r = new Random();
            int kode = 100000 + r.nextInt(900000);
            myCode = String.valueOf(kode);
            return myCode;
        }

        // Dipanggil kalau di HTML pencet GABUNG
        @JavascriptInterface
        public String gabung(String kodeTemen) {
            if (kodeTemen.equals(myCode) || !kodeTemen.isEmpty()) {
                return "NYAMBUNG KE " + kodeTemen;
            }
            return "KODE SALAH";
        }

        // YANG BARU: Buat Mode Local Offline
        @JavascriptInterface
        public String getLocalIp() {
            try {
                java.util.Enumeration<java.net.NetworkInterface> interfaces = java.net.NetworkInterface.getNetworkInterfaces();
                while (interfaces.hasMoreElements()) {
                    java.net.NetworkInterface intf = interfaces.nextElement();
                    java.util.Enumeration<java.net.InetAddress> addrs = intf.getInetAddresses();
                    while (addrs.hasMoreElements()) {
                        java.net.InetAddress addr = addrs.nextElement();
                        if (!addr.isLoopbackAddress() && addr instanceof java.net.Inet4Address) {
                            return addr.getHostAddress();
                        }
                    }
                }
            } catch (Exception e) {}
            return "127.0.0.1";
        }

        @JavascriptInterface
        public void toast(String pesan) {
            Toast.makeText(MainActivity.this, pesan, Toast.LENGTH_SHORT).show();
        }
    }
}
