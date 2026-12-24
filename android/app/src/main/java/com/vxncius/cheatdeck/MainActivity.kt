package com.vxncius.cheatdeck
import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import android.view.inputmethod.InputMethodManager
import android.widget.*
class MainActivity: Activity() {
 override fun onCreate(savedInstanceState: Bundle?) {
 super.onCreate(savedInstanceState)
 val panel = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(32,32,32,32) }
 setContentView(panel)
 panel.addView(TextView(this).apply { text = "CheatDeck / Vice City\nConfigure as permissões e abra o jogo. O teclado experimental só envia comandos ao Vice City."; textSize = 20f })
 fun button(label:String, action:()->Unit) { panel.addView(Button(this).apply { text=label; setOnClickListener { action() } }) }
 button("1. Permitir sobreposição") { startActivity(Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION, Uri.parse("package:"+packageName))) }
 button("2. Habilitar teclado") { startActivity(Intent(Settings.ACTION_INPUT_METHOD_SETTINGS)) }
 button("3. Selecionar CheatDeck") { getSystemService(InputMethodManager::class.java).showInputMethodPicker() }
 button("4. Iniciar overlay e jogo") {
 if (!Settings.canDrawOverlays(this)) { Toast.makeText(this,"Autorize a sobreposição",Toast.LENGTH_SHORT).show() }
 else { startForegroundService(Intent(this,OverlayService::class.java)); packageManager.getLaunchIntentForPackage(CheatIme.GAME)?.let { startActivity(it) } ?: Toast.makeText(this,"Jogo não encontrado",Toast.LENGTH_SHORT).show() }
 }
 button("Parar overlay") { stopService(Intent(this,OverlayService::class.java)) }
 }
}