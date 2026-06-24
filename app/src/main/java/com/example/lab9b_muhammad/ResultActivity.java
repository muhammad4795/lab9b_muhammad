package com.example.lab9b_muhammad;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.URLUtil;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ResultActivity extends AppCompatActivity {

    TextView tvResult;
    Button btnOpenBrowser, btnBack;

    String scanResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        tvResult = findViewById(R.id.tvResult);
        btnOpenBrowser = findViewById(R.id.btnOpenBrowser);
        btnBack = findViewById(R.id.btnBack);

        scanResult = getIntent().getStringExtra("scanResult");

        if (scanResult == null || scanResult.isEmpty()) {
            scanResult = "No result found";
        }

        tvResult.setText(scanResult);

        btnOpenBrowser.setOnClickListener(view -> openInBrowser());

        btnBack.setOnClickListener(view -> finish());
    }

    private void openInBrowser() {
        if (scanResult == null || scanResult.isEmpty()) {
            Toast.makeText(this, "No result to open", Toast.LENGTH_SHORT).show();
            return;
        }

        String url = scanResult;

        if (!url.startsWith("http://") && !url.startsWith("https://")) {
            url = "https://" + url;
        }

        if (URLUtil.isValidUrl(url)) {
            Intent browserIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
            startActivity(browserIntent);
        } else {
            Toast.makeText(this, "Result is not a valid URL", Toast.LENGTH_SHORT).show();
        }
    }
}