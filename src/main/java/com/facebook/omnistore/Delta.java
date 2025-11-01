package com.facebook.omnistore;

import com.facebook.jni.HybridData;
import java.nio.ByteBuffer;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class Delta {
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("omnistore");
    }

    public Delta(HybridData hybridData) {
        this.mHybridData = hybridData;
    }

    public static native Delta makeDelta(CollectionName collectionName, int i, String str, String str2, byte[] bArr);

    public native ByteBuffer getBlob();

    public native CollectionName getCollectionName();

    public native String getPrimaryKey();

    public native String getSortKey();

    public native int getStatus();

    public native int getType();
}
