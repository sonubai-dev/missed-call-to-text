# Keep app entry points
-keep class com.misscall.assistant.presentation.MainActivity { *; }
-keep class com.misscall.assistant.telephony.** { *; }
-keep class com.misscall.assistant.data.** { *; }

# =========================================================================
# RULE 9 (SEC-09-R8-OBFUSCATION): R8 / ProGuard Obfuscation & Hardening
# =========================================================================

# Keep Security Enforcement Suite
-keep class com.misscall.assistant.security.** { *; }

# Strip verbose/debug logs in release builds to prevent caller number leakage
-assumenosideeffects class android.util.Log {
    public static boolean isLoggable(java.lang.String, int);
    public static int v(...);
    public static int d(...);
}

# Preserve InnerClasses & Annotations
-keepattributes EnclosingMethod,InnerClasses,Signature,*Annotation*
