package com.facebook.wearable.common.comms.hera.shared.logging;

import com.facebook.jni.HybridData;
import com.facebook.wearable.common.comms.hera.shared.soloader.HeraNativeLoader;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.C24750yX;

/* loaded from: classes11.dex */
public final class RemoteLog {
    public static final Companion Companion = new Companion();
    public static final RemoteLog instance = new RemoteLog();
    public final HybridData mHybridData;

    public RemoteLog() {
        HeraNativeLoader.load();
        this.mHybridData = initHybrid();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public final native void m371d(String str);

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public final native void m372e(String str);

    public static /* synthetic */ void getMHybridData$annotations() {
    }

    private final native HybridData initHybrid();

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public final native void m373w(String str);

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        /* renamed from: d */
        public final void m374d(String str) {
            C24750yX.A0G(str, 0);
            RemoteLog.instance.m371d(str);
        }

        /* renamed from: e */
        public final void m375e(String str) {
            C24750yX.A0G(str, 0);
            RemoteLog.instance.m372e(str);
        }

        /* renamed from: w */
        public final void m376w(String str) {
            C24750yX.A0G(str, 0);
            RemoteLog.instance.m373w(str);
        }

        public Companion() {
        }
    }
}
