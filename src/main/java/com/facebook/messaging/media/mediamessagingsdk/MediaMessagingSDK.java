package com.facebook.messaging.media.mediamessagingsdk;

import com.facebook.common.jniexecutors.AndroidAsyncExecutorFactory;
import com.facebook.jni.HybridData;
import com.facebook.tigon.iface.TigonServiceHolder;
import p000X.C18N;
import p000X.C18P;
import p000X.C1CO;
import p000X.C20050pB;
import p000X.C272118f;
import p000X.C68943Dr;

/* loaded from: classes2.dex */
public final class MediaMessagingSDK {
    public static final C68943Dr Companion = new C68943Dr();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("mediamessagingsdk");
    }

    public MediaMessagingSDK() {
        TigonServiceHolder tigonServiceHolder = (TigonServiceHolder) C272118f.A01(49160);
        AndroidAsyncExecutorFactory androidAsyncExecutorFactory = (AndroidAsyncExecutorFactory) C272118f.A01(65786);
        C18P.A0v();
        this.mHybridData = initHybrid(tigonServiceHolder, androidAsyncExecutorFactory, C18N.A1X(C1CO.A03(), 72343089104430609L), C18N.A1X(C1CO.A03(), 72343089105151512L));
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public static final native HybridData initHybrid(TigonServiceHolder tigonServiceHolder, AndroidAsyncExecutorFactory androidAsyncExecutorFactory, boolean z, boolean z2);

    public final native void selfInjectIntoAccountSession(Object obj);
}
