package p000X;

import com.facebook.messaging.integrity.frx.model.FeedbackSubmissionResult;

/* renamed from: X.GlY, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35158GlY implements HP4 {
    public final /* synthetic */ F0h A00;

    public C35158GlY(F0h f0h) {
        this.A00 = f0h;
    }

    @Override // p000X.HP4
    public void CXp(FeedbackSubmissionResult feedbackSubmissionResult) {
        F0h f0h = this.A00;
        if (((EDI) f0h).A00 != null) {
            AbstractC22352AkD.A1Q(f0h.A04());
        }
        C34122G7y c34122G7y = f0h.A05;
        if (c34122G7y != null) {
            c34122G7y.A00(feedbackSubmissionResult);
        }
    }

    @Override // p000X.HP4
    public void onFailure(Throwable th) {
        F0h f0h = this.A00;
        if (((EDI) f0h).A00 != null) {
            f0h.A0A = false;
            F0h.A01(f0h, false);
        }
    }
}
