package com.facebook.mobileconfig;

import com.facebook.jni.HybridData;
import java.nio.ByteBuffer;
import p000X.C20050pB;
import p000X.C4Ee;

/* loaded from: classes2.dex */
public class MobileConfigMmapHandleHolder extends C4Ee {
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mobileconfig-jni");
    }

    public MobileConfigMmapHandleHolder(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    @Override // p000X.AbstractC68683Cp
    public native String getFilename();

    @Override // p000X.AbstractC68683Cp
    public ByteBuffer getJavaByteBuffer() {
        return C4Ee.A00(getFilename());
    }
}
