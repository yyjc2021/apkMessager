package com.facebook.wearable.airshield.security;

import com.facebook.jni.HybridData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC93754aD;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C40463JFg;

/* loaded from: classes8.dex */
public final class PublicKey {
    public static final C40463JFg Companion = new C40463JFg();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("airshield_light_mbed_jni");
    }

    public /* synthetic */ PublicKey(HybridData hybridData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : hybridData);
    }

    private final native boolean equalsNative(long j);

    public static final PublicKey from(byte[] bArr) {
        C24750yX.A0G(bArr, 0);
        PublicKey publicKey = new PublicKey(null);
        publicKey.setRaw(bArr);
        return publicKey;
    }

    private final native long getHandleNative();

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid();

    public final native void setRaw(byte[] bArr);

    private final native boolean verifySignatureNative(long j, long j2);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
            return false;
        }
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.wearable.airshield.security.PublicKey");
        return equalsNative(((PublicKey) obj).getHandleNative());
    }

    public final long getNative() {
        return getHandleNative();
    }

    public native int hashCode();

    public final native byte[] serialize();

    public final boolean verifySignature(Hash hash, Signature signature) {
        C24750yX.A0I(hash, signature);
        return verifySignatureNative(hash.m363x840dbb42(), signature.m366x840dbb42());
    }

    public PublicKey(HybridData hybridData) {
        this.mHybridData = hybridData == null ? initHybrid() : hybridData;
    }
}
