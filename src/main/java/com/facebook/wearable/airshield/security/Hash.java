package com.facebook.wearable.airshield.security;

import com.facebook.jni.HybridData;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC93754aD;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.QTD;

/* loaded from: classes10.dex */
public final class Hash {
    public static final QTD Companion = new QTD();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("airshield_light_mbed_jni");
    }

    public Hash(HybridData hybridData) {
        this.mHybridData = hybridData == null ? initHybrid() : hybridData;
    }

    private final native boolean equalsNative(long j);

    public static final Hash from(byte[] bArr) {
        return QTD.A00(bArr);
    }

    private final native long getHandleNative();

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public final native void hashBytes(byte[] bArr);

    public final native void hashString(String str);

    private final native HybridData initHybrid();

    public final native void setRaw(ByteBuffer byteBuffer, int i, int i2);

    public final native void setRaw(byte[] bArr);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!C24750yX.areEqual(getClass(), AbstractC93754aD.A0i(obj))) {
            return false;
        }
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.wearable.airshield.security.Hash");
        return equalsNative(((Hash) obj).getHandleNative());
    }

    /* renamed from: getNative$fbandroid_java_com_facebook_wearable_airshield_airshield */
    public final long m363x840dbb42() {
        return getHandleNative();
    }

    public native int hashCode();

    public final native byte[] toByteArray();

    public /* synthetic */ Hash(HybridData hybridData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : hybridData);
    }
}
