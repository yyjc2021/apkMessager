package p000X;

import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;

/* loaded from: classes7.dex */
public final class GwS implements InterfaceC36401HRb {

    /* renamed from: $t */
    public final int f1949$t;
    public final Object A00;
    public final boolean A01;

    public GwS(C34121G7x c34121G7x, int i, boolean z) {
        this.f1949$t = i;
        this.A01 = z;
        this.A00 = c34121G7x;
    }

    @Override // p000X.InterfaceC36401HRb
    public final void CcD() {
        boolean z = this.A01;
        C34121G7x c34121G7x = (C34121G7x) this.A00;
        if (z) {
            c34121G7x.A00();
            return;
        }
        FeedbackReportFragment feedbackReportFragment = c34121G7x.A00;
        FeedbackReportFragment.A0E(feedbackReportFragment);
        feedbackReportFragment.A0z();
    }
}
