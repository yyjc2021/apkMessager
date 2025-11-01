package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.contacts.ranking.featurewallet.PpmlInitializer;
import com.facebook.msys.mci.Execution;
import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.5sS */
/* loaded from: classes4.dex */
public final class C123925sS {
    public final QuickPerformanceLogger A01 = (QuickPerformanceLogger) C272118f.A01(16494);
    public final C273418w A00 = C273318u.A00(99879);

    public final void A00(FbUserSession fbUserSession, Integer num) {
        C24750yX.A0G(fbUserSession, 1);
        C24750yX.A0G(num, 2);
        QuickPerformanceLogger quickPerformanceLogger = this.A01;
        quickPerformanceLogger.markerStart(802754049, false);
        quickPerformanceLogger.markerPoint(802754049, "CONTACT_RANKING");
        ((C123945sU) C1C7.A05(fbUserSession, 131871)).A00();
        C271918d c271918dA00 = C271918d.A00(49413);
        if (C18N.A1X(C104234uA.A00((C104234uA) C273418w.A0D(this.A00)), 72341444133526439L)) {
            try {
                PpmlInitializer ppmlInitializer = (PpmlInitializer) c271918dA00.get();
                PpmlInitializer.A00(ppmlInitializer);
                PpmlInitializer.A01(ppmlInitializer);
                C20050pB.loadLibrary("dynamic_pytorch_impl", 16);
                C20050pB.loadLibrary("torch-code-gen", 16);
                C20050pB.loadLibrary("pytorch_jni_lite", 16);
                C20050pB.loadLibrary("sparsenn-m-ops-xplat", 16);
                C20050pB.loadLibrary("sparsenn-unsqueeze_n_times-xplat", 16);
                if (num == C0RG.A0C) {
                    ppmlInitializer.A03.run();
                }
                C18960nH.A0E("OdmlRankingTask", "Initialized Ppml");
            } catch (Throwable th) {
                C18960nH.A0H("OdmlRankingTask", "Failed to initialize Ppml", th);
                quickPerformanceLogger.markerAnnotate(802754049, "ERROR_MESSAGE", th.getMessage());
                quickPerformanceLogger.markerEnd(802754049, (short) 3);
            }
        } else {
            synchronized (this) {
                ((PpmlInitializer) c271918dA00.get()).A02();
                AbstractRunnableC50869Og6 abstractRunnableC50869Og6 = ((PpmlInitializer) c271918dA00.get()).A04;
                Execution.initialize();
                Execution.executeOnMainContext(abstractRunnableC50869Og6, 0, 0L, true);
                ((PpmlInitializer) c271918dA00.get()).A03(num);
            }
        }
        quickPerformanceLogger.markerEnd(802754049, (short) 2);
    }
}
