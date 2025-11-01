package p000X;

import com.facebook.messaging.integrity.frx.model.FeedbackSubmissionResult;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;

/* renamed from: X.GlW */
/* loaded from: classes7.dex */
public final class C35156GlW implements HP3 {

    /* renamed from: $t */
    public final int f1864$t;
    public final Object A00;

    public C35156GlW(Object obj, int i) {
        this.f1864$t = i;
        this.A00 = obj;
    }

    @Override // p000X.HP3
    public void CXp(FeedbackSubmissionResult feedbackSubmissionResult) {
        switch (this.f1864$t) {
            case 0:
                break;
            case 1:
                ((C32827Fcu) this.A00).A07.A03("report_completed");
                break;
            default:
                ((HP4) this.A00).CXp(feedbackSubmissionResult);
                break;
        }
    }

    @Override // p000X.HP3
    public void onFailure(Throwable th) {
        switch (this.f1864$t) {
            case 0:
                FeedbackReportFragment feedbackReportFragment = (FeedbackReportFragment) this.A00;
                FLF flf = FLF.A0I;
                feedbackReportFragment.A1X(flf);
                feedbackReportFragment.A1Z(flf);
                break;
            case 1:
                ((C32827Fcu) this.A00).A07.A04("report_failed", th.getMessage());
                break;
            default:
                ((HP4) this.A00).onFailure(th);
                break;
        }
    }
}
