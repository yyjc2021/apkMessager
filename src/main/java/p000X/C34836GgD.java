package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.FRXParams;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.GgD, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34836GgD implements InterfaceC44223Kt5 {
    public final /* synthetic */ FRXParams A00;
    public final /* synthetic */ FeedbackReportFragment A01;

    public C34836GgD(FRXParams fRXParams, FeedbackReportFragment feedbackReportFragment) {
        this.A00 = fRXParams;
        this.A01 = feedbackReportFragment;
    }

    @Override // p000X.InterfaceC44223Kt5
    public final void Bt3(Integer num) {
        FRXParams fRXParams = this.A00;
        ThreadKey threadKey = fRXParams.A04;
        if (threadKey != null) {
            FeedbackReportFragment feedbackReportFragment = this.A01;
            if (feedbackReportFragment.A06 == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            FbUserSession fbUserSession = feedbackReportFragment.A00;
            if (fbUserSession == null) {
                throw AnonymousClass001.A0P("Required value was null.");
            }
            EnumC113335Tj enumC113335Tj = fRXParams.A00;
            C24750yX.A0C(enumC113335Tj);
            EnumC113315Th enumC113315Th = fRXParams.A09;
            C24750yX.A0C(enumC113315Th);
            C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_or_report_action_interstitial_closed");
            if (!c62112rgA0A.isSampled() || threadKey == null) {
                return;
            }
            AbstractC34432GRn.A02(c62112rgA0A, fbUserSession, enumC113335Tj, threadKey);
            AbstractC93734aB.A1M(c62112rgA0A, enumC113315Th.serverEntryPoint);
            c62112rgA0A.Beo();
        }
    }
}
