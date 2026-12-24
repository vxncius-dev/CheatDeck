package com.vxncius.cheatdeck
import android.inputmethodservice.InputMethodService
import android.view.KeyEvent
import android.view.KeyCharacterMap
import android.os.Handler
import android.os.Looper
class CheatIme: InputMethodService() {
 companion object {
 const val GAME = "com.rockstargames.gtavc"
 var active: CheatIme? = null
 fun send(code:String):Boolean {
 val ime=active ?: return false
 if(ime.currentInputEditorInfo?.packageName != GAME) return false
 val connection=ime.currentInputConnection ?: return false
 val events=KeyCharacterMap.load(KeyCharacterMap.VIRTUAL_KEYBOARD).getEvents(code.lowercase().toCharArray()) ?: return false
 val handler=Handler(Looper.getMainLooper())
 events.forEachIndexed { index,event -> handler.postDelayed({
 if(ime.currentInputEditorInfo?.packageName == GAME && ime.currentInputConnection == connection) connection.sendKeyEvent(event)
 },index*35L) }
 return true
 }
 }
 override fun onCreate(){ super.onCreate(); active=this }
 override fun onDestroy(){ if(active===this) active=null; super.onDestroy() }
 override fun onEvaluateInputViewShown()=false
}