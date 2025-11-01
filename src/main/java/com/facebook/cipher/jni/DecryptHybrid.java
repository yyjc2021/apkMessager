package com.facebook.cipher.jni;

import com.facebook.jni.HybridData;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public class DecryptHybrid {
    public HybridData mHybridData;

    public DecryptHybrid(HybridData hybridData) {
        this.mHybridData = hybridData;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static native HybridData initHybrid(byte[] bArr, byte[] bArr2);

    public native boolean end(byte[] bArr);

    public native void read(byte[] bArr, int i, byte[] bArr2, int i2, int i3);

    public native void start(byte[] bArr);
}
