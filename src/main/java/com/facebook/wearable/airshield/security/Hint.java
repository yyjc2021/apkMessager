package com.facebook.wearable.airshield.security;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C53240Q8n;

/* loaded from: classes10.dex */
public final class Hint {
    public static final C53240Q8n Companion = new C53240Q8n();
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("airshield_light_mbed_jni");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void createHintNative(byte[] bArr);

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid();

    private final native byte[] serializeNative();

    public final byte[] serialize() {
        return serializeNative();
    }
}
