package cafe;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.WindowManager;
import android.webkit.*;
import java.io.*;

/** Mostra o site em ecrã inteiro. Sem internet na primeira vez, usa a cópia que vem na app. */
public class Main extends Activity {
  static final String SITE = "https://alexbentes03-lab.github.io/cafe-v60/";
  WebView web;

  public class Bridge {
    @JavascriptInterface public void awake(final boolean on) {
      runOnUiThread(new Runnable() { public void run() {
        if (on) getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        else getWindow().clearFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
      }});
    }
  }

  @Override protected void onCreate(Bundle b) {
    super.onCreate(b);
    web = new WebView(this);
    web.setBackgroundColor(0xff0a0605);
    WebSettings s = web.getSettings();
    s.setJavaScriptEnabled(true);
    s.setDomStorageEnabled(true);
    s.setAllowFileAccess(false);
    s.setTextZoom(100);
    s.setMediaPlaybackRequiresUserGesture(false);
    web.addJavascriptInterface(new Bridge(), "CafeApp");
    web.setWebViewClient(new WebViewClient() {
      @Override public boolean shouldOverrideUrlLoading(WebView v, String url) {
        if (url.startsWith(SITE)) return false;
        try { startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(url))); } catch (Exception e) { }
        return true;
      }
      @Override public void onReceivedError(WebView v, WebResourceRequest r, WebResourceError e) {
        if (r.isForMainFrame()) v.loadDataWithBaseURL(SITE, offline(), "text/html", "utf-8", SITE);
      }
    });
    setContentView(web);
    web.loadUrl(SITE);
  }

  String offline() {
    try (InputStream in = getAssets().open("index.html")) {
      ByteArrayOutputStream out = new ByteArrayOutputStream();
      byte[] buf = new byte[8192];
      for (int n; (n = in.read(buf)) > 0; ) out.write(buf, 0, n);
      return out.toString("UTF-8");
    } catch (IOException e) { return ""; }
  }

  @Override public void onBackPressed() {
    web.evaluateJavascript("(function(){var d=document.getElementById('dlg');if(d&&d.open){d.close();return 1}return 0})()",
      new ValueCallback<String>() { public void onReceiveValue(String v) { if (!"1".equals(v)) moveTaskToBack(true); } });
  }
}
