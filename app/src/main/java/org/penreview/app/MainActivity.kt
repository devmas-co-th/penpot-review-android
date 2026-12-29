package org.penreview.app
import android.app.Activity
import android.os.Bundle
import android.graphics.*
import android.view.*
import android.widget.*
class MainActivity: Activity() {
override fun onCreate(b: Bundle?) { super.onCreate(b)
val root=LinearLayout(this).apply { orientation=1; setPadding(16,48,16,24); setBackgroundColor(0xfff1f5f9.toInt()) }
root.addView(TextView(this).apply {text="Review demo";textSize=20f})
val board=Board(); root.addView(board,LinearLayout.LayoutParams(-1,0,1f))
val controls=LinearLayout(this)
for((label,dir) in listOf("Previous" to -1,"Fit" to 0,"Next" to 1)) controls.addView(Button(this).apply { text=label; setOnClickListener { board.go(dir) } },LinearLayout.LayoutParams(0,-2,1f))
root.addView(controls); setContentView(root)
}
inner class Board: View(this@MainActivity) {
val names=listOf("Overview","Details","Review")
var i=0; var zoom=1f; var dx=0f; var dy=0f
val p=Paint(3)
fun go(d:Int){i=(i+d+names.size)%names.size;zoom=1f;dx=0f;dy=0f;invalidate()}
val pinch=ScaleGestureDetector(context,object:ScaleGestureDetector.SimpleOnScaleGestureListener(){override fun onScale(d:ScaleGestureDetector):Boolean{zoom=(zoom*d.scaleFactor).coerceIn(1f,4f);invalidate();return true}})
val gestures=GestureDetector(context,object:GestureDetector.SimpleOnGestureListener(){
override fun onDown(e:MotionEvent)=true
override fun onScroll(a:MotionEvent?,b:MotionEvent,x:Float,y:Float):Boolean {if(zoom>1){dx-=x;dy-=y;invalidate()};return true}
override fun onFling(a:MotionEvent?,b:MotionEvent,x:Float,y:Float):Boolean {if(zoom==1f&&kotlin.math.abs(x)>kotlin.math.abs(y))go(if(x<0)1 else -1);return true}
})
override fun onTouchEvent(e:MotionEvent):Boolean {pinch.onTouchEvent(e);if(!pinch.isInProgress)gestures.onTouchEvent(e);return true}
override fun onDraw(c:Canvas){val s=minOf(width/360f,height/640f);c.save();c.translate((width-360*s)/2+dx,(height-640*s)/2+dy);c.scale(s*zoom,s*zoom);p.color=Color.WHITE;c.drawRect(0f,0f,360f,640f,p);p.color=0xff233b50.toInt();p.textSize=24f;c.drawText(names[i],24f,64f,p);repeat(5){p.color=0xffdce9f4.toInt();c.drawRoundRect(24f,100f+it*94,336f,174f+it*94,14f,14f,p)};c.restore()}
}
}
