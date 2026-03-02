# Keep serialized models
-keepclassmembers class ** {
    @kotlinx.serialization.Serializable *;
}
