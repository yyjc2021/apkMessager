package com.facebook.papaya.mldw.file_transport;

import com.facebook.jni.HybridData;
import com.facebook.papaya.mldw.ITransport;
import p000X.C20050pB;
import p000X.C47298Mfl;

/* loaded from: classes9.dex */
public abstract class Transport extends ITransport {
    public static final C47298Mfl Companion = new C47298Mfl();

    static {
        C20050pB.loadLibrary("papaya-mldw-file_transport");
    }

    public static final native HybridData initHybrid(String str);
}
