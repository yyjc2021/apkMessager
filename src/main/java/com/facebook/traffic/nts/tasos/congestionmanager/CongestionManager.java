package com.facebook.traffic.nts.tasos.congestionmanager;

import com.facebook.jni.HybridData;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000X.C20050pB;
import p000X.C24750yX;

/* loaded from: classes10.dex */
public final class CongestionManager {
    public static final Companion Companion = new Companion();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("congestionmanager");
    }

    public CongestionManager(HybridData hybridData) {
        C24750yX.A0G(hybridData, 1);
        this.mHybridData = hybridData;
    }

    public final native int getCongestionState();

    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public Companion() {
        }
    }
}
