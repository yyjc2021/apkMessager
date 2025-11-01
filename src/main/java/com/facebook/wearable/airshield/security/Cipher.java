package com.facebook.wearable.airshield.security;

import com.facebook.jni.HybridData;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C47393MhO;
import p000X.MFT;

/* loaded from: classes9.dex */
public final class Cipher {
    public static final C47393MhO Companion = new C47393MhO();
    public final HybridData mHybridData;
    public final MFT operation;

    public Cipher(MFT mft) {
        this.operation = mft;
        this.mHybridData = initHybrid();
    }

    private final native long getHandleNative();

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid();

    /* JADX INFO: Access modifiers changed from: private */
    public final native void setup(long j, boolean z, long j2);

    private final native int size();

    private final native boolean update(ByteBuffer byteBuffer, int i, int i2, ByteBuffer byteBuffer2, int i3);

    /* renamed from: getNative$fbandroid_java_com_facebook_wearable_airshield_airshield */
    public final long m362x840dbb42() {
        return getHandleNative();
    }

    public final MFT getOperation() {
        return this.operation;
    }

    public final int getSize() {
        return size();
    }

    public final boolean update(ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        C24750yX.A0I(byteBuffer, byteBuffer2);
        if (byteBuffer.isDirect() && byteBuffer2.isDirect()) {
            return update(byteBuffer, byteBuffer.position(), byteBuffer.remaining(), byteBuffer2, byteBuffer2.position());
        }
        throw AnonymousClass001.A0L("Byte buffer must be direct!");
    }

    public /* synthetic */ Cipher(MFT mft, DefaultConstructorMarker defaultConstructorMarker) {
        this(mft);
    }
}
