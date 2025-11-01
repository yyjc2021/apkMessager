package p000X;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.jvm.functions.Function0;

/* renamed from: X.8kV */
/* loaded from: classes5.dex */
public final class C183598kV implements C4D0 {
    public String A00;
    public InterfaceC880948m A01;
    public boolean A02;
    public final C273418w A03;
    public final InterfaceC12030Wt A04;
    public final InterfaceC09530Lf A05;

    public C183598kV() {
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        C24750yX.A0C(executorServiceNewSingleThreadExecutor);
        this.A05 = C0AQ.A02(new C43051um(executorServiceNewSingleThreadExecutor), new C42451tj(null));
        this.A00 = "";
        this.A04 = C0Am.A00(C0RG.A00, 0, 0);
        this.A03 = C273518x.A00(16518);
    }

    public static final InterfaceC12540aG A00(C183598kV c183598kV) {
        return C273418w.A03(c183598kV.A03);
    }

    public static final void A01(C183598kV c183598kV, Function0 function0) {
        AbstractC42681u7.A02(null, null, new C186478q6(c183598kV, function0, null, 6), c183598kV, 3);
    }

    @Override // p000X.C4D0
    public InterfaceC09530Lf getCoroutineContext() {
        return this.A05;
    }
}
