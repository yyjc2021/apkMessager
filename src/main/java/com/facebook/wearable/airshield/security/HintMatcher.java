package com.facebook.wearable.airshield.security;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C53241Q8o;

/* loaded from: classes10.dex */
public final class HintMatcher {
    public static final C53241Q8o Companion = new C53241Q8o();
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("airshield_light_mbed_jni");
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native boolean hintMatchesNative(byte[] bArr, byte[] bArr2);

    private final native HybridData initHybrid();
}
