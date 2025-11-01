package p000X;

import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;

/* renamed from: X.Glc */
/* loaded from: classes7.dex */
public final class C35162Glc implements InterfaceC36291HMr {

    /* renamed from: $t */
    public final int f1866$t;
    public final Object A00;
    public final Object A01;

    public C35162Glc(Object obj, Object obj2, int i) {
        this.f1866$t = i;
        this.A01 = obj2;
        this.A00 = obj;
    }

    @Override // p000X.InterfaceC36291HMr
    public void C4C(Integer num) {
        if (this.f1866$t == 0) {
            GRW grwA00 = ((C34153G9q) C273418w.A0D(((C6W0) this.A01).A04)).A00(AnonymousClass001.A07(this.A00));
            if (grwA00 != null) {
                synchronized (grwA00) {
                    if (GRW.A02(grwA00)) {
                        GRW.A00(grwA00, C0RG.A0j);
                        GRW.A01(grwA00, (short) 3);
                    }
                }
                return;
            }
            return;
        }
        C24750yX.A0G(num, 0);
        if (num == C0RG.A0j || num == C0RG.A0Y) {
            GQE gqe = (GQE) this.A01;
            D5Q d5q = gqe.A02;
            if (d5q != null) {
                d5q.A01();
            }
            gqe.A02 = null;
            C6W0 c6w0 = ((C135276Vx) ((HRJ) this.A00)).A06;
            FeedbackReportFragment feedbackReportFragment = c6w0.A00;
            if (feedbackReportFragment != null) {
                feedbackReportFragment.A0z();
            }
            c6w0.A00 = null;
        }
    }
}
