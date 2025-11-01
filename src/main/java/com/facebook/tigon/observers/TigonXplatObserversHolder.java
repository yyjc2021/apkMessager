package com.facebook.tigon.observers;

import com.facebook.jni.HybridData;
import p000X.C20050pB;
import p000X.C59412ma;

/* loaded from: classes2.dex */
public abstract class TigonXplatObserversHolder {
    public static final C59412ma Companion = new C59412ma();
    public final HybridData mHybridData = initHybrid();

    static {
        C20050pB.loadLibrary("tigonxplatobserversholder");
    }

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    public final native HybridData initHybrid();

    public final native void registerObserver(TigonObserver tigonObserver);
}
