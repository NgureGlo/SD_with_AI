# Add project specific ProGuard rules here.
# By default, the flags in this file are appended to flags specified in
# the Android SDK's tools/proguard/proguard-android.txt

# For Kotlin
-keepattributes Signature
-keepattributes *Annotation*

# For Compose (keep all composable functions during debug)
-keep class androidx.compose.** { *; }
