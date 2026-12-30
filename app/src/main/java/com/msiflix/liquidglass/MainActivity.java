package com.msiflix.liquidglass;

import android.app.*;
import android.os.Bundle;
import android.graphics.Color;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.graphics.drawable.GradientDrawable;
import android.content.*;
import android.content.pm.*;
import android.view.*;
import android.view.inputmethod.InputMethodManager;
import android.widget.*;
import android.text.*;
import java.util.*;

public class MainActivity extends Activity {
    LinearLayout root, grid; EditText search; ArrayList<ResolveInfo> apps=new ArrayList<>(); PackageManager pm;
    int dp(float n){return (int)(n*getResources().getDisplayMetrics().density+.5f);} 
    GradientDrawable shape(int color,int stroke){GradientDrawable d=new GradientDrawable();d.setColor(color);d.setCornerRadius(dp(24));if(stroke!=0)d.setStroke(dp(1),stroke);return d;}
    @Override public void onCreate(Bundle b){super.onCreate(b);pm=getPackageManager();getWindow().setStatusBarColor(Color.TRANSPARENT);getWindow().setNavigationBarColor(Color.TRANSPARENT);getWindow().getDecorView().setSystemUiVisibility(View.SYSTEM_UI_FLAG_LAYOUT_STABLE|View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN); build();loadApps("");}
    TextView text(String s,int size,int color){TextView t=new TextView(this);t.setText(s);t.setTextSize(size);t.setTextColor(color);return t;}
    void build(){
        root=new LinearLayout(this);root.setOrientation(1);root.setPadding(dp(22),dp(54),dp(22),dp(18));GradientDrawable bg=new GradientDrawable(GradientDrawable.Orientation.TL_BR,new int[]{0xff17263f,0xff3b426b,0xff182a3b});root.setBackground(bg);setContentView(root);
        TextView date=text("YOUR SPACE  •  LIQUID GLASS",11,0xffd7e8ff);date.setLetterSpacing(.16f);root.addView(date);
        TextView clock=text("Hello, there.",32,Color.WHITE);clock.setTypeface(null,1);LinearLayout.LayoutParams cp=new LinearLayout.LayoutParams(-1,-2);cp.topMargin=dp(12);root.addView(clock,cp);
        TextView sub=text("A calmer way to open your world",14,0xffc7d3e8);root.addView(sub);
        search=new EditText(this);search.setSingleLine(true);search.setTextColor(Color.WHITE);search.setHintTextColor(0xffc6d2e5);search.setHint("Search apps");search.setTextSize(15);search.setPadding(dp(18),0,dp(18),0);search.setBackground(shape(0x33ffffff,0x55ffffff));LinearLayout.LayoutParams sp=new LinearLayout.LayoutParams(-1,dp(54));sp.topMargin=dp(24);root.addView(search,sp);
        TextView heading=text("YOUR APPS",11,0xffd7e8ff);heading.setLetterSpacing(.14f);LinearLayout.LayoutParams hp=new LinearLayout.LayoutParams(-1,-2);hp.topMargin=dp(26);root.addView(heading,hp);
        ScrollView scroll=new ScrollView(this);scroll.setClipToPadding(false);LinearLayout.LayoutParams scp=new LinearLayout.LayoutParams(-1,0,1);scp.topMargin=dp(12);root.addView(scroll,scp);grid=new LinearLayout(this);grid.setOrientation(1);scroll.addView(grid);
        LinearLayout bottom=new LinearLayout(this);bottom.setGravity(Gravity.CENTER);bottom.setPadding(dp(16),dp(13),dp(16),dp(13));bottom.setBackground(shape(0x44ffffff,0x55ffffff));TextView wall=text("◉   WALLPAPER",12,Color.WHITE);wall.setGravity(Gravity.CENTER);wall.setPadding(dp(18),0,dp(18),0);wall.setOnClickListener(v->{try{startActivity(new Intent(Intent.ACTION_SET_WALLPAPER));}catch(Exception e){}});TextView settings=text("⚙   SETTINGS",12,Color.WHITE);settings.setGravity(Gravity.CENTER);settings.setPadding(dp(18),0,dp(18),0);settings.setOnClickListener(v->{try{startActivity(new Intent(android.provider.Settings.ACTION_SETTINGS));}catch(Exception e){}});bottom.addView(wall,new LinearLayout.LayoutParams(0,dp(30),1));bottom.addView(settings,new LinearLayout.LayoutParams(0,dp(30),1));root.addView(bottom);
        search.addTextChangedListener(new TextWatcher(){public void beforeTextChanged(CharSequence s,int st,int c,int a){}public void onTextChanged(CharSequence s,int st,int before,int count){loadApps(s.toString());}public void afterTextChanged(Editable e){}});
        if(android.os.Build.VERSION.SDK_INT>=31){root.setRenderEffect(RenderEffect.createBlurEffect(0.1f,0.1f,Shader.TileMode.CLAMP));}
    }
    void loadApps(String q){if(grid==null)return;grid.removeAllViews();Intent i=new Intent(Intent.ACTION_MAIN);i.addCategory(Intent.CATEGORY_LAUNCHER);List<ResolveInfo> list=pm.queryIntentActivities(i,0);Collections.sort(list,(a,b)->String.CASE_INSENSITIVE_ORDER.compare(a.loadLabel(pm).toString(),b.loadLabel(pm).toString()));int count=0;LinearLayout row=null;for(ResolveInfo r:list){String name=r.loadLabel(pm).toString();if(!name.toLowerCase().contains(q.toLowerCase()))continue;if(count%4==0){row=new LinearLayout(this);row.setGravity(Gravity.TOP);grid.addView(row,new LinearLayout.LayoutParams(-1,-2));}LinearLayout tile=new LinearLayout(this);tile.setOrientation(1);tile.setGravity(Gravity.CENTER);tile.setPadding(dp(3),dp(12),dp(3),dp(12));tile.setBackground(shape(0x24ffffff,0x22ffffff));ImageView icon=new ImageView(this);try{icon.setImageDrawable(r.loadIcon(pm));}catch(Exception ignored){}tile.addView(icon,new LinearLayout.LayoutParams(dp(42),dp(42)));TextView label=text(name,10,Color.WHITE);label.setGravity(Gravity.CENTER);label.setMaxLines(1);label.setEllipsize(android.text.TextUtils.TruncateAt.END);LinearLayout.LayoutParams lp=new LinearLayout.LayoutParams(-1,-2);lp.topMargin=dp(7);tile.addView(label,lp);tile.setOnClickListener(v->{Intent launch=pm.getLaunchIntentForPackage(r.activityInfo.packageName);if(launch!=null)startActivity(launch);});LinearLayout.LayoutParams tp=new LinearLayout.LayoutParams(0,dp(94),1);tp.setMargins(dp(3),dp(3),dp(3),dp(3));row.addView(tile,tp);count++;}if(count==0){TextView empty=text("No apps found",14,0xffd7e8ff);empty.setPadding(dp(8),dp(24),0,0);grid.addView(empty);}}
}
