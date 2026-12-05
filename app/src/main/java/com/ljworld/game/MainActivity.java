package com.ljworld.game;
import android.app.Activity;
import android.os.Bundle;
import android.os.Build;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebChromeClient;
import android.webkit.JavascriptInterface;
import android.view.View;
import android.content.ContentValues;
import android.provider.MediaStore;
import android.net.Uri;
import android.util.Base64;
import android.widget.Toast;
import android.content.Intent;
import android.content.ClipData;
import java.io.OutputStream;

public class MainActivity extends Activity {
 private WebView game;
 @Override public void onCreate(Bundle state) {
  super.onCreate(state);
  getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_FULLSCREEN|View.SYSTEM_UI_FLAG_HIDE_NAVIGATION|View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY);
  game=new WebView(this);
  game.getSettings().setJavaScriptEnabled(true);
  game.getSettings().setDomStorageEnabled(true);
  game.getSettings().setAllowFileAccess(true);
  game.getSettings().setAllowContentAccess(false);
  game.getSettings().setAllowFileAccessFromFileURLs(false);
  game.getSettings().setAllowUniversalAccessFromFileURLs(false);
  game.getSettings().setBlockNetworkLoads(true);
  game.setWebChromeClient(new WebChromeClient());
  game.setWebViewClient(new WebViewClient(){
   @Override public boolean shouldOverrideUrlLoading(WebView v, WebResourceRequest r){return true;}
  });
  game.addJavascriptInterface(new PhotoBridge(),"LJAndroid");
  setContentView(game);
  game.loadUrl("file:///android_asset/index.html");
 }
 private class PhotoBridge {
  @JavascriptInterface public void savePhoto(String data,String filename) {
   if(Build.VERSION.SDK_INT<29){runOnUiThread(()->Toast.makeText(MainActivity.this,"Photo export requires Android 10 or newer.",Toast.LENGTH_LONG).show());return;}
   if(data==null || !data.startsWith("data:image/jpeg;base64,") || data.length()>4000000)return;
   if(filename==null || !filename.matches("LJ-[0-9]+\\.jpg"))return;
   try{
    byte[] bytes=Base64.decode(data.substring(data.indexOf(',')+1),Base64.DEFAULT);
    ContentValues values=new ContentValues();
    values.put(MediaStore.Images.Media.DISPLAY_NAME,filename);
    values.put(MediaStore.Images.Media.MIME_TYPE,"image/jpeg");
    values.put(MediaStore.Images.Media.RELATIVE_PATH,"Pictures/LJ World");
    values.put(MediaStore.Images.Media.IS_PENDING,1);
    Uri uri=getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI,values);
    if(uri==null)throw new Exception();
    try(OutputStream os=getContentResolver().openOutputStream(uri)){if(os==null)throw new Exception();os.write(bytes);}
    values.clear();values.put(MediaStore.Images.Media.IS_PENDING,0);getContentResolver().update(uri,values,null,null);
    runOnUiThread(()->Toast.makeText(MainActivity.this,"Saved in Pictures/LJ World",Toast.LENGTH_SHORT).show());
   }catch(Exception ex){runOnUiThread(()->Toast.makeText(MainActivity.this,"Unable to export this photo",Toast.LENGTH_SHORT).show());}
  }
 }
 @Override protected void onPause(){super.onPause();game.onPause();}
 @Override protected void onResume(){super.onResume();game.onResume();}
 @Override public void onBackPressed(){game.evaluateJavascript("document.getElementById('home').click()",null);}
}
