# ---- 基础 ----
-keepattributes Signature, *Annotation*, InnerClasses, EnclosingMethod, Exceptions
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn org.conscrypt.**

# ---- Gson 数据模型 ----
-keep class com.app.helper.model.** { *; }
-keep class com.app.helper.network.** { *; }
-keepclassmembers class * { @com.google.gson.annotations.SerializedName <fields>; }

# ---- 指纹生成器（混淆类名 v.*，靠反射/静态字段，整体保留）----
-keep class v.** { *; }

# ---- Compose ----
-keep class androidx.compose.** { *; }
-dontwarn androidx.compose.**

# ---- MLKit OCR ----
-keep class com.google.mlkit.** { *; }
-keep class com.google.android.gms.** { *; }
-dontwarn com.google.mlkit.**
-dontwarn com.google.android.gms.**

# ---- WebView / JS 接口 ----
-keepclassmembers class * {
    @android.webkit.JavascriptInterface <methods>;
}
