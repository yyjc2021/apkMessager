package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mr5 */
/* loaded from: classes9.dex */
public final class C47954Mr5 {
    public final MUT A00;
    public final QuickPerformanceLogger A01;

    public C47954Mr5() {
        QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
        this.A01 = qPLInstance;
        MUT mut = new MUT();
        mut.A03 = qPLInstance;
        mut.A04 = AbstractC93744aC.A10();
        mut.A02 = new C46360Lxr(qPLInstance);
        mut.A01 = new C46359Lxq(qPLInstance);
        mut.A00 = new C46358Lxp(qPLInstance);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = mut;
    }
}
