package com.facebook.cipher.jni;

import com.facebook.jni.HybridData;
import redex.C$StoreFenceHelper;

/* loaded from: classes2.dex */
public class EncryptHybrid {
    public HybridData mHybridData;

    public EncryptHybrid(HybridData hybridData) {
        this.mHybridData = hybridData;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static native HybridData initHybrid(byte[] bArr, byte[] bArr2, byte[] bArr3);

    public native byte[] end();

    public native byte[] start();

    public native void write(byte[] bArr, int i, byte[] bArr2, int i2, int i3);
}
