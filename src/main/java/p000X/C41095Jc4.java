package p000X;

import android.content.Context;
import java.util.concurrent.ExecutorService;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jc4 */
/* loaded from: classes8.dex */
public final class C41095Jc4 {
    public static C41694Jlv A00(Context context, C43961wV c43961wV, ExecutorService executorService) {
        C24750yX.A0J(executorService, c43961wV);
        C41694Jlv c41694Jlv = new C41694Jlv();
        c41694Jlv.A02 = C273318u.A00(114898);
        c41694Jlv.A01 = context;
        c41694Jlv.A05 = executorService;
        c41694Jlv.A03 = c43961wV;
        c41694Jlv.A04 = new RunnableC42944KRw(c41694Jlv);
        c43961wV.A02 = new KHW(c41694Jlv, 6);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c41694Jlv;
    }
}
