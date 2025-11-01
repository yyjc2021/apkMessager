package p000X;

import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.user.model.User;

/* renamed from: X.Glo, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35174Glo implements InterfaceC36293HMu {
    public final /* synthetic */ FeedbackReportFragment A00;

    public C35174Glo(FeedbackReportFragment feedbackReportFragment) {
        this.A00 = feedbackReportFragment;
    }

    @Override // p000X.InterfaceC36293HMu
    public void C3m(User user, String str) {
        FeedbackReportFragment feedbackReportFragment = this.A00;
        GQK gqk = feedbackReportFragment.A09;
        if (gqk != null) {
            if (feedbackReportFragment.A00 == null) {
                throw AnonymousClass001.A0O();
            }
            gqk.A03(user, str);
        }
    }
}
