package ir.elfoland.printcost;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebChromeClient;
public class MainActivity extends Activity {
  private WebView web;
  @Override public void onCreate(Bundle b){
    super.onCreate(b);
    getWindow().setStatusBarColor(android.graphics.Color.rgb(16,24,45));
    getWindow().setNavigationBarColor(android.graphics.Color.rgb(11,18,35));
    web=new WebView(this); web.setBackgroundColor(android.graphics.Color.rgb(11,18,35));
    WebSettings s=web.getSettings(); s.setJavaScriptEnabled(true); s.setDomStorageEnabled(true); s.setAllowFileAccess(true);
    web.addJavascriptInterface(new Object(){
      @JavascriptInterface public void shareText(String text){
        runOnUiThread(()->{Intent i=new Intent(Intent.ACTION_SEND);i.setType("text/plain");i.putExtra(Intent.EXTRA_TEXT,text);startActivity(Intent.createChooser(i,"اشتراک گزارش قیمت"));});
      }
    },"AndroidBridge");
    web.setWebChromeClient(new WebChromeClient()); setContentView(web);
    web.loadUrl("file:///android_asset/index.html");
  }
  @Override public void onBackPressed(){if(web!=null && web.canGoBack())web.goBack();else super.onBackPressed();}
}
