package p000X;

import com.facebook.pushlite.providerhook.GeneratedPushManagerProvider;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;

/* loaded from: classes11.dex */
public final class TwE implements Runnable {
    public static final String __redex_internal_original_name = "WorkQueueRunJobLogic$JobWorkWrapper";
    public final InterfaceC50450OTf A00;
    public final TK2 A01;
    public volatile boolean A02;
    public final /* synthetic */ C57142Sgu A03;

    public TwE(InterfaceC50450OTf interfaceC50450OTf, TK2 tk2, C57142Sgu c57142Sgu) {
        C24750yX.A0G(tk2, 2);
        this.A03 = c57142Sgu;
        this.A01 = tk2;
        this.A00 = interfaceC50450OTf;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j;
        if (this.A02) {
            return;
        }
        Object obj = GeneratedPushManagerProvider.get();
        C24750yX.A0K(obj, "null cannot be cast to non-null type com.facebook.pushlite.PushManager");
        InterfaceC12750aj interfaceC12750aj = ((C32101Ya) obj).A06;
        if (interfaceC12750aj != null) {
            interfaceC12750aj.get();
        }
        synchronized (SAI.A02) {
            j = SAI.A01;
            SAI.A01 = j + 1;
        }
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        if (qPLInstance != null) {
            qPLInstance.markerStart(875314331);
            qPLInstance.markerAnnotate(875314331, "run_count", j);
        }
        Object obj2 = GeneratedPushManagerProvider.get();
        C24750yX.A0K(obj2, "null cannot be cast to non-null type com.facebook.pushlite.PushManager");
        C24750yX.A0C(((C32101Ya) obj2).A09.getValue());
        throw AnonymousClass001.A0R("getRefresher");
    }
}
