package com.example.mrpotato;

import android.os.Bundle;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;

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
        bindPart(cbArms, imgArms);
        bindPart(cbEars, imgEars);
        bindPart(cbEyes, imgEyes);
        bindPart(cbEyebrows, imgEyebrows);
        bindPart(cbGlasses, imgGlasses);
        bindPart(cbHat, imgHat);
        bindPart(cbMouth, imgMouth);
        bindPart(cbMustache, imgMustache);
        bindPart(cbNose, imgNose);
        bindPart(cbShoes, imgShoes);

        syncAllVisibility();
    }

    private void bindPart(final CheckBox checkBox, final ImageView imageView) {
        checkBox.setOnCheckedChangeListener((buttonView, isChecked) ->
                imageView.setVisibility(isChecked ? View.VISIBLE : View.GONE));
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