package com.facebook.messenger.plugins.mcisurfacettrcloggerplugin;

import com.facebook.messaging.analytics.ttrc.surface.msys.event.SyncGroupStatusUpdate;
import com.facebook.messenger.mcp.sessionlesscontext.MessengerSessionlessMCPContext;

/* loaded from: classes2.dex */
public abstract class Sessionless {
    public MessengerSessionlessMCPContext mSessionlessAppContext;

    public Sessionless(MessengerSessionlessMCPContext messengerSessionlessMCPContext) {
        this.mSessionlessAppContext = messengerSessionlessMCPContext;
    }

    /* renamed from: MCISurfaceTTRCLoggerPluginImpl_MCISurfaceTTRCLoggerMPLSyncGroupStatusUpdateJNI */
    private void m166xc1ecb863(int i, int i2, long j, int i3, int i4, long j2) {
        ((MCISurfaceTTRCLoggerPluginSessionless) this).publisher.Cjl(new SyncGroupStatusUpdate(i, i2, j, j2));
    }

    /* renamed from: MCISurfaceTTRCLoggerPluginImpl_MCISurfaceTTRCLoggerThreadListObserverLoadCallbackEndJNI */
    private void m167x74238cbf(String str, long j, String str2, boolean z) {
        mo162xb8352d06(str, j, str2, z);
    }

    /* renamed from: MCISurfaceTTRCLoggerPluginImpl_MCISurfaceTTRCLoggerThreadListObserverLoadCallbackStartJNI */
    private void m168xe24fa698(String str, long j, String str2) {
        mo163x806609cd(str, j, str2);
    }

    /* renamed from: MCISurfaceTTRCLoggerPluginImpl_MCISurfaceTTRCLoggerThreadViewObserverLoadCallbackEndJNI */
    private void m169xfb670c06(String str, long j, String str2, String str3, boolean z) {
        mo164xaec04b1f(str, j, str2, str3, z);
    }

    /* renamed from: MCISurfaceTTRCLoggerPluginImpl_MCISurfaceTTRCLoggerThreadViewObserverLoadCallbackStartJNI */
    private void m170xa6b0701f(String str, long j, String str2, String str3) {
        mo165xa205a6(str, j, str2, str3);
    }

    /* renamed from: MCISurfaceTTRCLoggerPluginImpl_MCISurfaceTTRCLoggerMPLSyncGroupStatusUpdate */
    public abstract void mo161xb6f043e2(int i, int i2, long j, int i3, int i4, long j2);

    /* renamed from: MCISurfaceTTRCLoggerPluginImpl_MCISurfaceTTRCLoggerThreadListObserverLoadCallbackEnd */
    public abstract void mo162xb8352d06(String str, long j, String str2, boolean z);

    /* renamed from: MCISurfaceTTRCLoggerPluginImpl_MCISurfaceTTRCLoggerThreadListObserverLoadCallbackStart */
    public abstract void mo163x806609cd(String str, long j, String str2);

    /* renamed from: MCISurfaceTTRCLoggerPluginImpl_MCISurfaceTTRCLoggerThreadViewObserverLoadCallbackEnd */
    public abstract void mo164xaec04b1f(String str, long j, String str2, String str3, boolean z);

    /* renamed from: MCISurfaceTTRCLoggerPluginImpl_MCISurfaceTTRCLoggerThreadViewObserverLoadCallbackStart */
    public abstract void mo165xa205a6(String str, long j, String str2, String str3);
}
