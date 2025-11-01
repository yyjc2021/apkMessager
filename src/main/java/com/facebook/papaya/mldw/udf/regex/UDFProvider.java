package com.facebook.papaya.mldw.udf.regex;

import com.facebook.jni.HybridData;
import com.facebook.papaya.mldw.IUDFProvider;
import p000X.C20050pB;
import p000X.C47299Mfm;

/* loaded from: classes9.dex */
public final class UDFProvider extends IUDFProvider {
    public static final C47299Mfm Companion = new C47299Mfm();

    static {
        C20050pB.loadLibrary("papaya-mldw-udf-regex");
    }

    public UDFProvider() {
        super(initHybrid());
    }

    public static final native HybridData initHybrid();
}
