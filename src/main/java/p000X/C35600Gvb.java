package p000X;

import com.facebook.messaging.integrity.frx.model.AdditionalActionsPage;
import com.facebook.messaging.integrity.frx.model.FRXPage;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;

/* renamed from: X.Gvb */
/* loaded from: classes7.dex */
public final class C35600Gvb implements HO9 {

    /* renamed from: $t */
    public final int f1933$t;
    public final Object A00;

    public C35600Gvb(Object obj, int i) {
        this.f1933$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HO9
    public void C1G() {
        AdditionalActionsPage additionalActionsPage;
        switch (this.f1933$t) {
            case 0:
                AbstractC22352AkD.A1Q(this.A00);
                return;
            case 1:
                FeedbackReportFragment feedbackReportFragment = (FeedbackReportFragment) this.A00;
                FRXPage fRXPageA06 = FeedbackReportFragment.A06(feedbackReportFragment);
                if (fRXPageA06 == null || (additionalActionsPage = fRXPageA06.A01) == null) {
                    return;
                }
                GSC gsc = feedbackReportFragment.A0E;
                if (gsc == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                if (feedbackReportFragment.A00 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                FeedbackReportFragment.A0C(gsc.A05(additionalActionsPage, feedbackReportFragment.A0Q), feedbackReportFragment);
                return;
            case 2:
                C34400GPo c34400GPo = (C34400GPo) this.A00;
                if (ECH.A1b(c34400GPo.A01)) {
                    C34400GPo.A00(c34400GPo).A1e(false);
                    return;
                }
                return;
            case 3:
                ((C35508GtX) this.A00).A0A.A00();
                return;
            default:
                ((C35571GuY) this.A00).A02.A01();
                return;
        }
    }
}
