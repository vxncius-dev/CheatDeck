package com.vxncius.cheatdeck
import android.app.*
import android.content.Intent
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.*
import android.widget.*
import org.json.JSONObject
class OverlayService: Service() {
 private lateinit var wm:WindowManager
 private var root:LinearLayout?=null
 private lateinit var params:WindowManager.LayoutParams
 override fun onBind(intent:Intent?):IBinder?=null
 override fun onCreate(){
 super.onCreate()
 val nm=getSystemService(NotificationManager::class.java)
 nm.createNotificationChannel(NotificationChannel("overlay","CheatDeck",NotificationManager.IMPORTANCE_LOW))
 val stop=PendingIntent.getService(this,1,Intent(this,OverlayService::class.java).setAction("stop"),PendingIntent.FLAG_IMMUTABLE)
 startForeground(1,Notification.Builder(this,"overlay").setSmallIcon(android.R.drawable.ic_menu_manage).setContentTitle("CheatDeck ativo").addAction(Notification.Action.Builder(null,"Parar",stop).build()).build())
 wm=getSystemService(WindowManager::class.java)
 params=WindowManager.LayoutParams(-2,-2,WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,PixelFormat.TRANSLUCENT).apply { gravity=Gravity.TOP or Gravity.START; x=12; y=120 }
 val panel=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL; setBackgroundColor(0xff202030.toInt()) }
 root=panel
 wm.addView(panel,params)
 collapse()
 }
 private fun collapse(){
 val panel=root ?: return
 panel.removeAllViews()
 panel.addView(Button(this).apply { text="CD"; setOnClickListener { expand() } })
 }
 private fun expand(){
 val panel=root ?: return
 panel.removeAllViews()
 panel.addView(Button(this).apply { text="Fechar"; setOnClickListener { collapse() } })
 val scroll=ScrollView(this)
 val list=LinearLayout(this).apply { orientation=LinearLayout.VERTICAL }
 scroll.addView(list)
 panel.addView(scroll,LinearLayout.LayoutParams((resources.displayMetrics.density*260).toInt(),(resources.displayMetrics.density*240).toInt()))
 val cheats=JSONObject(assets.open("gta-vice-city.json").bufferedReader().use { it.readText() }).getJSONArray("cheats")
 for(i in 0 until cheats.length()){
 val item=cheats.getJSONObject(i)
 list.addView(Button(this).apply { text=item.getString("label"); setOnClickListener {
 collapse()
 val sent=CheatIme.send(item.getString("code"))
 Toast.makeText(this@OverlayService,if(sent) "Comando solicitado" else "Teclado sem conexão com o jogo",Toast.LENGTH_SHORT).show()
 } })
 }
 }
 override fun onStartCommand(intent:Intent?,flags:Int,startId:Int):Int { if(intent?.action=="stop") stopSelf(); return START_NOT_STICKY }
 override fun onDestroy(){ root?.let { wm.removeView(it) }; root=null; super.onDestroy() }
}