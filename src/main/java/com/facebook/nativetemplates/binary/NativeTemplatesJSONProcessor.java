package com.facebook.nativetemplates.binary;

/* loaded from: classes8.dex */
public final class NativeTemplatesJSONProcessor {
    public static final NativeTemplatesJSONProcessor INSTANCE = new NativeTemplatesJSONProcessor();
    public static volatile boolean isSoLibraryLoaded;

    public static final native long nativeGetBinaryForJSON(String str, Object obj, long j);
}
