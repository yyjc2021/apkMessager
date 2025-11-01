package com.facebook.tigon;

import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.jni.HybridData;
import p000X.AnonymousClass001;
import p000X.C20050pB;
import p000X.C3EX;

/* loaded from: classes2.dex */
public final class TigonXplatTailingFileBodyProvider extends TigonBodyProvider {
    public static final C3EX Companion = new C3EX();

    static {
        C20050pB.loadLibrary("tigonfilebodyproviderjni");
    }

    public static final native HybridData initHybrid(String str, AndroidAsyncExecutorFactory androidAsyncExecutorFactory, int i, int i2, int i3, int i4, boolean z);

    @Override // com.facebook.tigon.TigonBodyProvider
    public void beginStream(TigonBodyStream tigonBodyStream) {
        throw AnonymousClass001.A0P("should not be used");
    }

    public final native void close();

    public final native void flush();
}
