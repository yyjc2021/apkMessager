package com.facebook.pando;

import android.content.res.AssetManager;
import com.facebook.jni.HybridClassBase;
import p000X.C20050pB;
import p000X.C47270MfJ;

/* loaded from: classes9.dex */
public final class PandoBuildConfigFlatbufferAssetReaderJNI extends HybridClassBase {
    public static final C47270MfJ Companion = new C47270MfJ();

    static {
        C20050pB.loadLibrary("pando-flatbuffer-jni");
    }

    public static final native PandoBuildConfigFlatbufferAssetReaderJNI createFromAssetManager(String str, AssetManager assetManager);

    public static final native PandoBuildConfigFlatbufferAssetReaderJNI createFromFile(String str);
}
