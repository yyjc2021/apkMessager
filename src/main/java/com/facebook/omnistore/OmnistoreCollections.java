package com.facebook.omnistore;

import com.facebook.jni.HybridData;
import p000X.C20050pB;

/* loaded from: classes2.dex */
public class OmnistoreCollections {
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("omnistorecollections");
    }

    private native Collection doSubscribeCollection(Omnistore omnistore, CollectionName collectionName, String str, String str2, String str3, byte[] bArr, long j, boolean z, int i);

    public static native HybridData initHybrid();

    public native OmnistoreCollectionFrontendHolder getFrontend();
}
