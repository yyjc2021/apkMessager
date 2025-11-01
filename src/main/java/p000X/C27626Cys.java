package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;

/* renamed from: X.Cys */
/* loaded from: classes6.dex */
public final class C27626Cys {
    public boolean A00;
    public final C273418w A01 = AbstractC165607oQ.A0L();

    public final C27579Cxx A00(Integer num) {
        C24750yX.A0G(num, 1);
        C273418w.A0C(this.A01).markerPoint(744820069, AbstractC10760Rg.A0Z(AbstractC26281Caq.A00(num), "_start"));
        return new C27579Cxx(this, num);
    }

    public final void A01(CPE cpe) {
        QuickPerformanceLogger quickPerformanceLoggerA0C;
        short s;
        if (cpe instanceof C0O) {
            quickPerformanceLoggerA0C = C273418w.A0C(this.A01);
            s = 2;
        } else {
            if (!(cpe instanceof C0N)) {
                throw C18N.A16();
            }
            quickPerformanceLoggerA0C = C273418w.A0C(this.A01);
            s = 4;
        }
        quickPerformanceLoggerA0C.markerEnd(744820069, s);
        this.A00 = false;
    }

    public final void A02(AbstractC26074CQr abstractC26074CQr, boolean z) {
        if (this.A00) {
            C273418w.A0C(this.A01).markerEnd(744820069, (short) 4);
        }
        C273418w.A0C(this.A01).markerStart(744820069);
        C273418w.A0C(this.A01).markerAnnotate(744820069, "isSelfAvatar", z);
        C273418w.A0C(this.A01).markerAnnotate(744820069, "start_reason", abstractC26074CQr.A00);
        this.A00 = true;
    }
}
