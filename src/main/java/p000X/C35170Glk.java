package p000X;

import com.facebook.messaging.integrity.frx.model.FRXEvidencePrompt;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.user.model.User;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Glk, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35170Glk implements InterfaceC36292HMt {
    public final /* synthetic */ FRXEvidencePrompt A00;
    public final /* synthetic */ FeedbackReportFragment A01;
    public final /* synthetic */ User A02;
    public final /* synthetic */ boolean A03;

    public C35170Glk(FRXEvidencePrompt fRXEvidencePrompt, FeedbackReportFragment feedbackReportFragment, User user, boolean z) {
        this.A01 = feedbackReportFragment;
        this.A00 = fRXEvidencePrompt;
        this.A02 = user;
        this.A03 = z;
    }

    @Override // p000X.InterfaceC36292HMt
    public final void CCk(ImmutableList immutableList, ImmutableList immutableList2) {
        FeedbackReportFragment.A08(this.A00, this.A01, this.A02, immutableList, immutableList2, this.A03);
    }
}
