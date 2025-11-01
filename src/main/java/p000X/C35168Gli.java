package p000X;

import com.facebook.messaging.integrity.frx.model.FeedbackSubmissionResult;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.user.model.User;
import java.util.Map;

/* renamed from: X.Gli, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35168Gli implements HP7 {
    public final /* synthetic */ FeedbackSubmissionResult A00;
    public final /* synthetic */ FeedbackReportFragment A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;

    public C35168Gli(FeedbackSubmissionResult feedbackSubmissionResult, FeedbackReportFragment feedbackReportFragment, String str, String str2) {
        this.A01 = feedbackReportFragment;
        this.A00 = feedbackSubmissionResult;
        this.A02 = str;
        this.A03 = str2;
    }

    @Override // p000X.HP7
    public void Ccx() {
        C18960nH.A0G("FeedbackReportFragment", "Error fetching users from server, while showing followup action page");
        FeedbackReportFragment.A0D(this.A00, this.A01, null, null, this.A02);
    }

    @Override // p000X.HP7
    public void CdC(Map map) {
        FeedbackReportFragment feedbackReportFragment = this.A01;
        FeedbackReportFragment.A0D(this.A00, feedbackReportFragment, (User) map.get(feedbackReportFragment.A0T), (User) map.get(this.A03), this.A02);
    }
}
