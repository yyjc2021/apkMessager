package com.facebook.messenger.plugins.mcisurfacettrcloggerplugin;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverQueryEnd;
import com.facebook.messaging.analytics.ttrc.surface.inbox.event.MsysThreadListObserverQueryStart;
import com.facebook.messaging.analytics.ttrc.surface.msys.event.SyncGroupStatusUpdate;
import com.facebook.messaging.analytics.ttrc.surface.threadview.event.MsysThreadViewObserverQueryEnd;
import com.facebook.messaging.analytics.ttrc.surface.threadview.event.MsysThreadViewObserverQueryStart;
import com.facebook.messenger.mcp.sessionlesscontext.MessengerSessionlessMCPContext;
import p000X.AbstractC272018e;
import p000X.C072509z;
import p000X.C0K8;
import p000X.C19p;
import p000X.C1BN;
import p000X.C1ON;
import p000X.C1P0;
import p000X.C1RX;
import p000X.C1WL;
import p000X.C1WM;
import p000X.C1WN;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C2D8;
import p000X.InterfaceC875945w;
import p000X.InterfaceC90234Iy;

/* loaded from: classes2.dex */
public final class MCISurfaceTTRCLoggerPluginSessionless extends Sessionless {
    public static final /* synthetic */ C0K8[] $$delegatedProperties = {new C072509z(MCISurfaceTTRCLoggerPluginSessionless.class, "startupTTRCDestinationManager", "getStartupTTRCDestinationManager()Lcom/facebook/messaging/analytics/platform_logger/startup/util/MPLStartupTTRCDestinationManager;")};
    public static final C2D8 Companion = new C2D8();
    public final InterfaceC875945w publisher;
    public final C273418w startupTTRCDestinationManager$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MCISurfaceTTRCLoggerPluginSessionless(MessengerSessionlessMCPContext messengerSessionlessMCPContext) {
        super(messengerSessionlessMCPContext);
        C24750yX.A0G(messengerSessionlessMCPContext, 1);
        this.publisher = C1ON.A00();
        this.startupTTRCDestinationManager$delegate = C273518x.A00(67820);
    }

    private final C1WL getStartupTTRCDestinationManager() {
        return (C1WL) this.startupTTRCDestinationManager$delegate.A00.get();
    }

    @Override // com.facebook.messenger.plugins.mcisurfacettrcloggerplugin.Sessionless
    /* renamed from: MCISurfaceTTRCLoggerPluginImpl_MCISurfaceTTRCLoggerMPLSyncGroupStatusUpdate */
    public void mo161xb6f043e2(int i, int i2, long j, int i3, int i4, long j2) {
        this.publisher.Cjl(new SyncGroupStatusUpdate(i, i2, j, j2));
    }

    @Override // com.facebook.messenger.plugins.mcisurfacettrcloggerplugin.Sessionless
    /* renamed from: MCISurfaceTTRCLoggerPluginImpl_MCISurfaceTTRCLoggerThreadListObserverLoadCallbackEnd */
    public void mo162xb8352d06(String str, long j, String str2, boolean z) {
        C24750yX.A0G(str2, 2);
        this.publisher.Cjl(new MsysThreadListObserverQueryEnd(str, j, str2, z));
        if (z) {
            return;
        }
        C1WL startupTTRCDestinationManager = getStartupTTRCDestinationManager();
        C1RX c1rx = (C1RX) startupTTRCDestinationManager.A04.A00.get();
        if (c1rx.A02 != 0) {
            c1rx.A0L("thread_list");
        }
        C1P0 c1p0 = (C1P0) startupTTRCDestinationManager.A00.A00.get();
        if (C1P0.A00(c1p0, "thread_list_drawn") != 0) {
            c1p0.A0L("thread_list");
        }
        C1WM c1wm = (C1WM) startupTTRCDestinationManager.A02.A00.get();
        if (c1wm.A00 != 0) {
            c1wm.A0L("thread_list");
        }
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        C1WN c1wn = (C1WN) startupTTRCDestinationManager.A05.A00.get();
        if (c1wn.A00 != 0) {
            c1wn.A0L("thread_list");
        }
    }

    @Override // com.facebook.messenger.plugins.mcisurfacettrcloggerplugin.Sessionless
    /* renamed from: MCISurfaceTTRCLoggerPluginImpl_MCISurfaceTTRCLoggerThreadListObserverLoadCallbackStart */
    public void mo163x806609cd(String str, long j, String str2) {
        C24750yX.A0G(str2, 2);
        this.publisher.Cjl(new MsysThreadListObserverQueryStart(str, j, str2));
    }

    @Override // com.facebook.messenger.plugins.mcisurfacettrcloggerplugin.Sessionless
    /* renamed from: MCISurfaceTTRCLoggerPluginImpl_MCISurfaceTTRCLoggerThreadViewObserverLoadCallbackEnd */
    public void mo164xaec04b1f(String str, long j, String str2, String str3, boolean z) {
        C24750yX.A0G(str2, 2);
        C24750yX.A0G(str3, 3);
        this.publisher.Cjl(new MsysThreadViewObserverQueryEnd(str2, str3, z));
    }

    @Override // com.facebook.messenger.plugins.mcisurfacettrcloggerplugin.Sessionless
    /* renamed from: MCISurfaceTTRCLoggerPluginImpl_MCISurfaceTTRCLoggerThreadViewObserverLoadCallbackStart */
    public void mo165xa205a6(String str, long j, String str2, String str3) {
        C24750yX.A0G(str2, 2);
        C24750yX.A0G(str3, 3);
        this.publisher.Cjl(new MsysThreadViewObserverQueryStart(str2, str3));
    }
}
