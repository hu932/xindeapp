package com.app.helper.util

import android.content.Context
import android.util.Log
import java.io.File

/**
 * 把当前指纹导出成共享文件，供改机包（Shopee）直接读取。
 * 走文件而不是 ContentProvider：MIUI 会拦跨应用 provider 唤醒，
 * 文件通道不受自启动限制影响。
 */
object FpShared {

    private const val TAG = "FpShared"
    private const val DIR = "/sdcard/Download"
    private const val NAME = "neo_fp.json"

    /** 环境 App 的 external files 目录：它有 MANAGE_EXTERNAL_STORAGE，可以写别人 app 的目录，
     *  对方读自己的 files 不需要任何权限 —— 这条通道不受 MIUI 跨应用唤醒限制 */
    private val EXT_DIRS = arrayOf(
        "/sdcard/Android/data/com.shopee.tw/files",
        "/storage/emulated/0/Android/data/com.shopee.tw/files"
    )

    fun publish(context: Context) {
        runCatching {
            val fp = FingerprintManager.loadCurrentFp(context)
            if (fp.isNullOrBlank()) {
                Log.w(TAG, "no active fp to publish")
                return
            }
            val dir = File(DIR)
            if (!dir.exists()) dir.mkdirs()
            val f = File(dir, NAME)
            f.writeText(fp)
            Log.i(TAG, "published ${fp.length} bytes -> ${f.absolutePath}")

            for (d in EXT_DIRS) {
                runCatching {
                    val ed = File(d)
                    if (!ed.exists()) ed.mkdirs()
                    File(ed, NAME).writeText(fp)
                    Log.i(TAG, "published -> $d/$NAME")
                }.onFailure { Log.e(TAG, "ext publish failed $d: ${it.message}") }
            }
        }.onFailure { Log.e(TAG, "publish failed: ${it.message}") }
    }
}
