package p000X;

import com.facebook.messaging.integrity.frx.model.FRXEvidencePrompt;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.user.model.User;
import java.util.Map;

/* renamed from: X.Glh */
/* loaded from: classes7.dex */
public final class C35167Glh implements HP7 {
    public final /* synthetic */ FRXEvidencePrompt A00;
    public final /* synthetic */ FeedbackReportFragment A01;
    public final /* synthetic */ User A02;

    public C35167Glh(FRXEvidencePrompt fRXEvidencePrompt, FeedbackReportFragment feedbackReportFragment, User user) {
        this.A01 = feedbackReportFragment;
        this.A00 = fRXEvidencePrompt;
        this.A02 = user;
    }

    @Override // p000X.HP7
    public void Ccx() {
        C18960nH.A0G("FeedbackReportFragment", "Error fetching users from server");
        FeedbackReportFragment.A09(this.A00, this.A01, this.A02, false);
    }

    @Override // p000X.HP7
    public void CdC(Map map) {
        FeedbackReportFragment feedbackReportFragment = this.A01;
        User user = (User) map.get(feedbackReportFragment.A0T);
        if (user != null) {
            feedbackReportFragment.A0Y = user.A0C();
        }
        FeedbackReportFragment.A09(this.A00, feedbackReportFragment, this.A02, false);
    }
}
