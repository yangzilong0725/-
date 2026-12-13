package com.buu.battlegrounds;
import android.app.*;import android.content.*;import android.media.projection.*;import android.net.Uri;import android.os.*;import android.provider.Settings;import android.widget.*;import android.view.*;
public class MainActivity extends Activity {
 @Override public void onCreate(Bundle b){super.onCreate(b);
 LinearLayout root=new LinearLayout(this);root.setOrientation(1);int pad=Math.round(getResources().getDisplayMetrics().density*24);root.setPadding(pad,pad,pad,pad);root.setBackgroundColor(0xff101c23);
 TextView title=new TextView(this);title.setText("BG VISION");title.setTextSize(30);title.setTextColor(0xffd7f5eb);root.addView(title);
 TextView intro=new TextView(this);intro.setText("酒馆战棋视觉助手 · 0.2.2 实验版\n\n开启后授予悬浮窗和系统录屏权限，进入横屏游戏。点击 AI 球展开分析，再次点击收起，长按移动。\n\n画面在本地处理，不上传截图。首次下载卡牌头像可能需要较长时间。识别结果尚未通过真机验证，勿将实验性建议视为确定结论。");intro.setTextColor(0xffc1d0d1);intro.setTextSize(16);intro.setPadding(0,pad,0,pad);root.addView(intro);
 Button start=new Button(this);start.setText("开启实时视觉悬浮球");start.setOnClickListener(v->requestCapture());root.addView(start);
 Button stop=new Button(this);stop.setText("停止录屏");stop.setOnClickListener(v->{stopService(new Intent(this,CaptureService.class));Toast.makeText(this,"已请求停止",Toast.LENGTH_SHORT).show();});root.addView(stop);setContentView(root);
 }
 private void requestCapture(){if(CaptureService.running){moveTaskToBack(true);return;}if(!Settings.canDrawOverlays(this)){startActivityForResult(new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,Uri.parse("package:"+getPackageName())),102);return;}askProjection();}
 private void askProjection(){MediaProjectionManager m=getSystemService(MediaProjectionManager.class);startActivityForResult(m.createScreenCaptureIntent(),101);}
 @Override protected void onActivityResult(int r,int c,Intent data){super.onActivityResult(r,c,data);if(r==102){if(Settings.canDrawOverlays(this))askProjection();else Toast.makeText(this,"请允许显示在其他应用上方",Toast.LENGTH_LONG).show();return;}if(r==101&&c==RESULT_OK&&data!=null){Intent i=new Intent(this,CaptureService.class).putExtra("code",c).putExtra("data",data);startForegroundService(i);moveTaskToBack(true);}}
}
