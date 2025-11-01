package com.facebook.wearable.airshield.security;

import com.facebook.jni.HybridData;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC93754aD;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C53242Q8p;

/* loaded from: classes10.dex */
public final class InitializationVector {
    public static final C53242Q8p Companion = new C53242Q8p();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("airshield_light_mbed_jni");
    }

    public /* synthetic */ InitializationVector(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private final native boolean equalsNative(long j);

    public final native void generate();

    private final native long getHandleNative();

    public static /* synthetic */ void getMHybridData$annotations() {
    }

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
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.wearable.airshield.security.InitializationVector");
        return equalsNative(((InitializationVector) obj).getHandleNative());
    }

    /* renamed from: getNative$fbandroid_java_com_facebook_wearable_airshield_airshield */
    public final long m364x840dbb42() {
        return getHandleNative();
    }

    public native int hashCode();

    public final native int size();

    public final native byte[] toByteArray();

    public InitializationVector() {
        this.mHybridData = initHybrid();
    }
}
