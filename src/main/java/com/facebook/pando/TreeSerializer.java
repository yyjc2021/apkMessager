package com.facebook.pando;

import java.nio.ByteBuffer;
import p000X.C20050pB;
import p000X.C47273MfM;

/* loaded from: classes9.dex */
public final class TreeSerializer {
    public static final C47273MfM Companion = new C47273MfM();

    static {
        C20050pB.loadLibrary("pando-serialize-jni");
    }

    public static final native TreeJNI deserializeFromBytesNative(ByteBuffer byteBuffer, Class cls);

    public static final native TreeJNI deserializeFromBytesWithAssetReaderNative(ByteBuffer byteBuffer, Class cls, PandoBuildConfigFlatbufferAssetReaderJNI pandoBuildConfigFlatbufferAssetReaderJNI, String str);

    public static final native ByteBuffer serializeAsBytesNative(TreeJNI treeJNI, boolean z);
}
