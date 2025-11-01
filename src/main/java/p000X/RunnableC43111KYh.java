package p000X;

import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function3;
import redex.C$StoreFenceHelper;

/* renamed from: X.KYh */
/* loaded from: classes8.dex */
public final class RunnableC43111KYh implements Runnable {
    public static final String __redex_internal_original_name = "KFrescoController$fetch$1$2";
    public final /* synthetic */ long A00;
    public final /* synthetic */ C7n7 A01;
    public final /* synthetic */ C1075753k A02;
    public final /* synthetic */ K7W A03;
    public final /* synthetic */ Object A04;

    public RunnableC43111KYh(C7n7 c7n7, C1075753k c1075753k, K7W k7w, Object obj, long j) {
        this.A00 = j;
        this.A01 = c7n7;
        this.A03 = k7w;
        this.A02 = c1075753k;
        this.A04 = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j = this.A00;
        C37127Hiy c37127Hiy = (C37127Hiy) this.A01;
        if (j == c37127Hiy.A00) {
            K7W k7w = this.A03;
            C4AG c4agA01 = k7w.A05.A01(null, this.A02, null, this.A04, j);
            Function3 function3 = k7w.A09;
            J73 j73 = k7w.A04;
            Executor executor = k7w.A08;
            C24750yX.A0G(function3, 3);
            K59 k59 = new K59();
            k59.A00 = j;
            k59.A02 = c37127Hiy;
            k59.A04 = function3;
            k59.A01 = j73;
            k59.A03 = executor;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            if (k7w.A01.A0M()) {
                executor = k7w.A07;
            }
            c4agA01.DDv(k59, executor);
            c37127Hiy.A0K.D61(c4agA01, C37127Hiy.A0W[0]);
        }
    }
}
