package com.facebook.cameracore.ardelivery.xplat.scripting;

import com.facebook.cameracore.ardelivery.scripting.ScriptingPackageMetadata;
import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C47112McY;

/* loaded from: classes9.dex */
public final class XplatScriptingMetadataCompletionCallback {
    public static final C47112McY Companion = new C47112McY();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("ard-scripting-downloader");
    }

    public XplatScriptingMetadataCompletionCallback(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public final native void onFailure(String str);

    public final native void onSuccess(ScriptingPackageMetadata scriptingPackageMetadata);
}
