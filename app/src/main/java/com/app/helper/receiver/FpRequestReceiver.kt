package com.app.helper.receiver

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log
import com.app.helper.util.FingerprintManager
import com.app.helper.util.FpShared

/**
 * 环境 App（Shopee 改机包）启动时发 com.ajie.fp.request 请求当前指纹，
 * 这里把指纹 JSON 用显式广播（setPackage）回给它。
 * 用显式广播可以绕开 Android 11+ 的 provider 可见性限制。
 */
class FpRequestReceiver : BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != ACTION_REQUEST) return
        val target = intent.getStringExtra("reply_pkg") ?: DEFAULT_TARGET
        runCatching { FpShared.publish(context) }
        val fp = runCatching { FingerprintManager.loadCurrentFp(context) }.getOrNull()
        Log.i(TAG, "fp request from $target, fp=${fp?.length ?: 0} bytes")

        val reply = Intent(ACTION_REPLY).apply {
            setPackage(target)
            if (!fp.isNullOrBlank()) {
                putExtra("fp_json", fp)
            } else {
                putExtra("fp_error", "no_active_fp")
            }
        }
        context.sendBroadcast(reply)
    }

    companion object {
        const val TAG = "FpRequestReceiver"
        const val ACTION_REQUEST = "com.ajie.fp.request"
        const val ACTION_REPLY = "com.ajie.fp.reply"
        const val DEFAULT_TARGET = "com.shopee.tw"
    }
}
