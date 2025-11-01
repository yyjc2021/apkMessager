package p000X;

import android.os.Looper;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.surfaces.p112fb.PrewarmingJobsQueue;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;

/* renamed from: X.5lw */
/* loaded from: classes4.dex */
public final class C120405lw {
    public final C273418w A00;
    public final C273418w A01;
    public final C273418w A02;
    public final C273418w A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C157237Za A07;
    public final C1Ae A08;
    public final Executor A09;

    public C120405lw(C1Ae c1Ae) {
        this.A08 = c1Ae;
        InterfaceC76673fl interfaceC76673fl = c1Ae.A00.A00;
        C273318u.A03(interfaceC76673fl, 65552);
        this.A05 = C273518x.A00(131091);
        this.A03 = C273518x.A00(65727);
        this.A02 = C273318u.A03(interfaceC76673fl, 66026);
        this.A00 = C273518x.A00(65725);
        this.A04 = C273518x.A00(65728);
        this.A01 = C273518x.A00(147528);
        this.A06 = C273518x.A00(49550);
        ((MobileConfigUnsafeContext) ((InterfaceC90164Io) this.A05.A00.get())).Ac4(2342154200333945768L);
        Looper looper = AbstractC29461Jl.A01;
        final HandlerC120415lx handlerC120415lx = new HandlerC120415lx();
        this.A09 = new Executor(handlerC120415lx) { // from class: X.5ly
            public final C4CM A00;

            {
                this.A00 = AbstractC29461Jl.A03(handlerC120415lx);
            }

            @Override // java.util.concurrent.Executor
            public void execute(Runnable runnable) {
                this.A00.Chr(runnable, "UiIdleHandlerExecutor_execute");
            }
        };
        this.A07 = new C157237Za();
    }

    public static final ListenableFuture A00(C120405lw c120405lw, Runnable runnable) {
        ListenableFuture listenableFutureSubmit;
        C1BN.A0G(AbstractC93744aC.A0f(c120405lw.A08, 65552));
        if (C18N.A1X(C1CO.A03(), 72343222248417013L)) {
            InterfaceC88614Az interfaceC88614Az = (InterfaceC88614Az) C273418w.A0D(c120405lw.A01);
            Integer num = C0RG.A01;
            listenableFutureSubmit = interfaceC88614Az.DDo(num, num, runnable, "PrewarmingExecutor");
        } else {
            listenableFutureSubmit = ((AbstractC89874Hd) C273418w.A0D(c120405lw.A04)).submit(runnable);
        }
        C24750yX.A0F(listenableFutureSubmit);
        return listenableFutureSubmit;
    }

    public final void A01(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C4N1 c4n1 = (C4N1) it.next();
            PrewarmingJobsQueue prewarmingJobsQueue = (PrewarmingJobsQueue) this.A06.A00.get();
            if (c4n1 == null) {
                C24750yX.A0F(c4n1);
            }
            prewarmingJobsQueue.A04(c4n1);
        }
        this.A09.execute(new Runnable(this) { // from class: X.5lz
            public static final String __redex_internal_original_name = "PrewarmingExecutor$releasePropsList$1";
            public final /* synthetic */ C120405lw A00;
            public final /* synthetic */ List A01;

            public RunnableC120435lz(C120405lw this, List list2) {
                list = list2;
                this.A00 = this;
            }

            @Override // java.lang.Runnable
            public void run() {
                for (C4N1 c4n12 : list) {
                    this.A00.A02.A00.get();
                    AbstractC84203vl.A08(c4n12);
                }
            }
        });
    }
}
