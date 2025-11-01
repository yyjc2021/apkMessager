package com.facebook.browser.lite.util.clickid;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C24750yX;
import p000X.C47079Mbx;

/* loaded from: classes9.dex */
public final class BloomFilter {
    public static final C47079Mbx Companion = new C47079Mbx();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("clickid");
    }

    public BloomFilter(HybridData hybridData) {
        C24750yX.A0G(hybridData, 1);
        this.mHybridData = hybridData;
    }

    public static final native HybridData initHybrid0(int i, int i2, byte[] bArr);

    public final native boolean add(long j);

    public final native boolean contains(long j);

    public final native byte[] getBits();

    public final native int getNumBits();

    public final native int getNumHashes();
}
