package com.facebook.rtcactivity.common;

import com.facebook.jni.HybridData;
import com.facebook.rtcactivity.interfaces.DataSender;
import com.facebook.rtcactivity.interfaces.RtcActivityCoordinatorCallback;
import com.facebook.rtcactivity.interfaces.RtcActivityCoordinatorLogger;
import p000X.C18Q;
import p000X.C20050pB;
import p000X.C210109zG;

/* loaded from: classes5.dex */
public final class NativeActivityCoordinatorFactory implements NativeComponentFactory {
    public static final C210109zG Companion = new C210109zG();
    public final HybridData mHybridData;

    static {
        C20050pB.loadLibrary("rtcactivity");
    }

    public NativeActivityCoordinatorFactory(String str, RtcActivityCoordinatorCallback rtcActivityCoordinatorCallback, DataSender dataSender, RtcActivityCoordinatorLogger rtcActivityCoordinatorLogger) {
        C18Q.A0W(str, rtcActivityCoordinatorCallback, dataSender);
        this.mHybridData = initHybrid(str, rtcActivityCoordinatorCallback, dataSender, rtcActivityCoordinatorLogger);
    }

    private final native NativeComponentHolder createNativeActivityCoordinator();

    public static final native HybridData initHybrid(String str, RtcActivityCoordinatorCallback rtcActivityCoordinatorCallback, DataSender dataSender, RtcActivityCoordinatorLogger rtcActivityCoordinatorLogger);

    public NativeComponentHolder create() {
        return createNativeActivityCoordinator();
    }
}
