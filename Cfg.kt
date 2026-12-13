package com.smartclicker

import android.content.Context
import android.content.SharedPreferences
import java.util.concurrent.CopyOnWriteArrayList

object Cfg {
    private lateinit var sp: SharedPreferences
    fun init(c: Context) {
        if (!::sp.isInitialized) sp = c.applicationContext.getSharedPreferences("cfg", Context.MODE_PRIVATE)
    }
    fun int(k: String, d: Int) = sp.getInt(k, d)
    fun bool(k: String, d: Boolean) = sp.getBoolean(k, d)
    fun putInt(k: String, v: Int) = sp.edit().putInt(k, v).apply()
    fun putBool(k: String, v: Boolean) = sp.edit().putBoolean(k, v).apply()
}

class Target(var x: Int, var y: Int, var ref: Int? = null)

object State {
    val targets = CopyOnWriteArrayList<Target>()
    @Volatile var capture: Capture? = null
}
