# Keep app data models and entry point intact under R8 minification
-keep class com.noor.islamicforkids.data.** { *; }
-keepattributes *Annotation*,Signature,InnerClasses,EnclosingMethod
-dontwarn kotlin.Metadata
