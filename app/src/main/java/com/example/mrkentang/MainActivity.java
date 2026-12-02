package com.example.mrkentang;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private static final String TAG = "MainActivity";

    private ImageView imgArms, imgEars, imgEyes, imgEyebrows, imgGlasses,
            imgHat, imgMouth, imgMustache, imgNose, imgShoes;

    private CheckBox cbArms, cbEars, cbEyes, cbEyebrows, cbGlasses,
            cbHat, cbMouth, cbMustache, cbNose, cbShoes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Log.d(TAG, "onCreate");
        setContentView(R.layout.activity_main);


        // Ambil referensi ImageView
        imgArms = findViewById(R.id.imgArms);
        imgEars = findViewById(R.id.imgEars);
        imgEyes = findViewById(R.id.imgEyes);
        imgEyebrows = findViewById(R.id.imgEyebrows);
        imgGlasses = findViewById(R.id.imgGlasses);
        imgHat = findViewById(R.id.imgHat);
        imgMouth = findViewById(R.id.imgMouth);
        imgMustache = findViewById(R.id.imgMustache);
        imgNose = findViewById(R.id.imgNose);
        imgShoes = findViewById(R.id.imgShoes);

        // Ambil referensi CheckBox
        cbArms = findViewById(R.id.cbArms);
        cbEars = findViewById(R.id.cbEars);
        cbEyes = findViewById(R.id.cbEyes);
        cbEyebrows = findViewById(R.id.cbEyebrows);
        cbGlasses = findViewById(R.id.cbGlasses);
        cbHat = findViewById(R.id.cbHat);
        cbMouth = findViewById(R.id.cbMouth);
        cbMustache = findViewById(R.id.cbMustache);
        cbNose = findViewById(R.id.cbNose);
        cbShoes = findViewById(R.id.cbShoes);

        // Pasang listener untuk tiap pasangan CheckBox - ImageView
        bindPart(cbArms, imgArms, getString(R.string.label_arms));
        bindPart(cbEars, imgEars, getString(R.string.label_ears));
        bindPart(cbEyes, imgEyes, getString(R.string.label_eyes));
        bindPart(cbEyebrows, imgEyebrows, getString(R.string.label_eyebrows));
        bindPart(cbGlasses, imgGlasses, getString(R.string.label_glasses));
        bindPart(cbHat, imgHat, getString(R.string.label_hat));
        bindPart(cbMouth, imgMouth, getString(R.string.label_mouth));
        bindPart(cbMustache, imgMustache, getString(R.string.label_mustache));
        bindPart(cbNose, imgNose, getString(R.string.label_nose));
        bindPart(cbShoes, imgShoes, getString(R.string.label_shoes));

        syncAllVisibility();
    }
    @Override
    protected void onStart() {
        super.onStart();
        Log.d(TAG, "onStart");
    }

    @Override
    protected void onResume() {
        super.onResume();
        Log.d(TAG, "onResume");
    }

    @Override
    protected void onPause() {
        super.onPause();
        Log.d(TAG, "onPause");
    }

    @Override
    protected void onStop() {
        super.onStop();
        Log.d(TAG, "onStop");
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        Log.d(TAG, "onDestroy");
    }

    private void bindPart(final CheckBox checkBox, final ImageView imageView, final String label) {
        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            imageView.setVisibility(isChecked ? View.VISIBLE : View.GONE);

            String message = isChecked
                    ? getString(R.string.toast_part_shown, label)
                    : getString(R.string.toast_part_hidden, label);

            Toast.makeText(MainActivity.this, message, Toast.LENGTH_SHORT).show();
            Log.d(TAG, label + (isChecked ? " ditampilkan" : " disembunyikan"));
        });
    }

    private void syncAllVisibility() {
        syncVisibility(cbArms, imgArms);
        syncVisibility(cbEars, imgEars);
        syncVisibility(cbEyes, imgEyes);
        syncVisibility(cbEyebrows, imgEyebrows);
        syncVisibility(cbGlasses, imgGlasses);
        syncVisibility(cbHat, imgHat);
        syncVisibility(cbMouth, imgMouth);
        syncVisibility(cbMustache, imgMustache);
        syncVisibility(cbNose, imgNose);
        syncVisibility(cbShoes, imgShoes);
    }

    private void syncVisibility(CheckBox checkBox, ImageView imageView) {
        imageView.setVisibility(checkBox.isChecked() ? View.VISIBLE : View.GONE);
    }
}