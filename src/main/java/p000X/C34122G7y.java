package p000X;

import com.facebook.messaging.integrity.frx.model.FeedbackSubmissionResult;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.G7y, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34122G7y {
    public final /* synthetic */ FeedbackReportFragment A00;

    public C34122G7y(FeedbackReportFragment feedbackReportFragment) {
        this.A00 = feedbackReportFragment;
    }

    public void A00(FeedbackSubmissionResult feedbackSubmissionResult) {
        FeedbackReportFragment feedbackReportFragment = this.A00;
        if (feedbackReportFragment.A0F != null) {
            ThreadKey threadKey = feedbackReportFragment.A0M;
            boolean z = threadKey != null && (threadKey.A1L() || threadKey.A1P() || threadKey.A18());
            C32883Fdx c32883Fdx = feedbackReportFragment.A0K;
            if (c32883Fdx == null) {
                throw AnonymousClass001.A0O();
            }
            feedbackReportFragment.A1a(feedbackSubmissionResult, c32883Fdx.A00(feedbackReportFragment.A0Q, z));
        }
    }
}
