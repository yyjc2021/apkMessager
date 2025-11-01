package com.facebook.wearable.airshield.stream;

import com.facebook.jni.HybridData;
import java.nio.ByteBuffer;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AbstractC22351AkC;
import p000X.AbstractC50864Ofz;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C53245Q8s;
import p000X.PfY;

/* loaded from: classes10.dex */
public final class Framing {
    public static final C53245Q8s Companion = new C53245Q8s();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("airshield_light_mbed_jni");
    }

    public Framing(HybridData hybridData) {
        this.mHybridData = hybridData == null ? initHybrid() : hybridData;
    }

    private final native int cipherPayloadSizeNative(ByteBuffer byteBuffer, int i, int i2);

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid();

    private final native int lastErrorNative();

    public final native int outerFrameSizeNative(int i);

    private final native int packNative(ByteBuffer byteBuffer, int i, int i2, ByteBuffer byteBuffer2, int i3, int i4);

    private final native int unpackNative(ByteBuffer byteBuffer, int i, int i2, ByteBuffer byteBuffer2, int i3, int i4);

    public final PfY pack(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        C24750yX.A0I(byteBuffer, byteBuffer2);
        int iOuterFrameSizeNative = outerFrameSizeNative(byteBuffer.remaining());
        if (byteBuffer2.remaining() < iOuterFrameSizeNative) {
            return PfY.A02;
        }
        int iPackNative = packNative(byteBuffer, byteBuffer.position(), byteBuffer.remaining(), byteBuffer2, byteBuffer2.position(), byteBuffer2.remaining());
        if (iPackNative != -1) {
            AbstractC50864Ofz.A1U(byteBuffer, iPackNative);
            AbstractC50864Ofz.A1U(byteBuffer2, iOuterFrameSizeNative);
            return PfY.A07;
        }
        int iLastErrorNative = lastErrorNative();
        for (PfY pfY : PfY.values()) {
            if (pfY.rawValue == iLastErrorNative) {
                return pfY;
            }
        }
        throw new NoSuchElementException(AbstractC22351AkC.A00(1));
    }

    public final PfY unpack(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        C24750yX.A0I(byteBuffer, byteBuffer2);
        if (byteBuffer2.remaining() < cipherPayloadSizeNative(byteBuffer, byteBuffer.position(), byteBuffer.remaining())) {
            return PfY.A02;
        }
        int iUnpackNative = unpackNative(byteBuffer, byteBuffer.position(), byteBuffer.remaining(), byteBuffer2, byteBuffer2.position(), byteBuffer2.remaining());
        if (iUnpackNative != -1) {
            byteBuffer.position(byteBuffer.position() + outerFrameSizeNative(iUnpackNative));
            AbstractC50864Ofz.A1U(byteBuffer2, iUnpackNative);
            return PfY.A07;
        }
        int iLastErrorNative = lastErrorNative();
        for (PfY pfY : PfY.values()) {
            if (pfY.rawValue == iLastErrorNative) {
                return pfY;
            }
        }
        throw new NoSuchElementException(AbstractC22351AkC.A00(1));
    }

    public /* synthetic */ Framing(HybridData hybridData, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : hybridData);
    }
}
