package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.memorytimeline.MemoryTimeline;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: X.3ob */
/* loaded from: classes3.dex */
public final class C80593ob {
    public static final C28051Cd A07;
    public static final C28051Cd A08;
    public static final C28051Cd A09;
    public MemoryTimeline A00;
    public boolean A01;
    public final C80613od A02;
    public final RunnableC80603oc A03;
    public final C0M4 A04;
    public final C0M4 A05;
    public final ScheduledExecutorService A06;

    static {
        C28051Cd c28051Cd = (C28051Cd) AbstractC28041Cc.A04.A06("hprof/");
        A09 = c28051Cd;
        A08 = (C28051Cd) c28051Cd.A06("next/");
        A07 = (C28051Cd) c28051Cd.A06("last/");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.3oc] */
    public C80593ob() {
        ScheduledExecutorService scheduledExecutorService = (ScheduledExecutorService) C272118f.A01(16431);
        this.A01 = false;
        this.A06 = scheduledExecutorService;
        this.A03 = new Runnable() { // from class: X.3oc
            public static final String __redex_internal_original_name = "DailyMemoryDumpScheduler$HprofRunnable";

            @Override // java.lang.Runnable
            public void run() {
                C80473oP.A00().A02().A06("Daily", null, 0);
                this.A00.A02.A00();
            }
        };
        this.A02 = new C80613od(this);
        this.A04 = new C271818c(16655);
        this.A05 = new C271818c(65663);
        MemoryTimeline memoryTimeline = (MemoryTimeline) C272118f.A01(32855);
        synchronized (this) {
            this.A00 = memoryTimeline;
            if (this.A01) {
                A00(this);
            }
        }
    }

    public static void A00(C80593ob c80593ob) {
        MemoryTimeline memoryTimeline = c80593ob.A00;
        if (memoryTimeline != null) {
            InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
            FbUserSession fbUserSession = C19p.A07;
            C1BN.A06(interfaceC90234Iy);
            C0M4 c0m4 = c80593ob.A04;
            c0m4.get();
            long jAxI = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595350451653361L);
            C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
            c0m4.get();
            long jAxI2 = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595350451784435L);
            if (jAxI > 0 || jAxI2 > 0) {
                C80613od c80613od = c80593ob.A02;
                ScheduledExecutorService scheduledExecutorService = c80593ob.A06;
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                c0m4.get();
                long jAxI3 = ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595350451587824L);
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A05(65552));
                c0m4.get();
                memoryTimeline.A7i(new C5PT(c80613od, scheduledExecutorService, jAxI3, jAxI, ((MobileConfigUnsafeContext) C1CO.A08()).AxI(36595350451718898L), jAxI2));
            }
        }
    }
}
