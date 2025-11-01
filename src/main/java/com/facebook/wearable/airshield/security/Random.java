package com.facebook.wearable.airshield.security;

import com.facebook.jni.HybridData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AnonymousClass016;
import p000X.C0K4;
import p000X.C20050pB;
import p000X.C53243Q8q;
import p000X.C55298Rex;

/* loaded from: classes10.dex */
public final class Random {
    public static final C53243Q8q Companion = new C53243Q8q();
    public static final C0K4 instance = AnonymousClass016.A01(C55298Rex.A00);
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("airshield_light_mbed_jni");
    }

    public /* synthetic */ Random(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final native void bytesNative(byte[] bArr);

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid();

    public Random() {
        this.mHybridData = initHybrid();
    }
}
