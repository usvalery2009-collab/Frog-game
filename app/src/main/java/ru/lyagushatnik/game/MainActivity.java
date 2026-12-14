package ru.lyagushatnik.game;



import android.app.Activity;

import android.os.Bundle;

import android.view.Display;

import android.view.View;

import android.view.WindowManager;

import android.webkit.WebSettings;

import android.webkit.WebView;



public class MainActivity extends Activity {

    private WebView web;



    @Override

    protected void onCreate(Bundle state) {

        super.onCreate(state);

        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);

        preferHighRefreshRate();

        web = new WebView(this);

        WebSettings s = web.getSettings();

        s.setJavaScriptEnabled(true);

        s.setDomStorageEnabled(true);

        s.setMediaPlaybackRequiresUserGesture(false);

        setContentView(web);

        web.loadUrl("file:///android_asset/index.html");

    }



    // просим у экрана максимальную частоту (90/120/144 Гц)

    private void preferHighRefreshRate() {

        Display display = getWindowManager().getDefaultDisplay();

        Display.Mode current = display.getMode();

        Display.Mode best = current;

        for (Display.Mode m : display.getSupportedModes()) {

            if (m.getPhysicalWidth() == current.getPhysicalWidth()

                    && m.getPhysicalHeight() == current.getPhysicalHeight()

                    && m.getRefreshRate() 

> best.getRefreshRate()) {

                best = m;

            }

        }

        WindowManager.LayoutParams p = getWindow().getAttributes();

        p.preferredDisplayModeId = best.getModeId();

        getWindow().setAttributes(p);

    }



    @Override

    public void onWindowFocusChanged(boolean focus) {

        super.onWindowFocusChanged(focus);

        if (focus) 

{

            getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN

                    | View.SYSTEM_UI_FLAG_HIDE_NAVIGATION | View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);

        }

    }



    @Override

    protected void onPause() {

        web.evaluateJavascript("pauseGame();flushQuests();", null);

        web.onPause();

        

super.onPause();

    }



    @Override

    protected void onResume() {

        super.onResume();

        web.onResume();

    }

}
