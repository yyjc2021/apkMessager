package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.integrity.frx.model.AdditionalActionsPage;
import com.facebook.messaging.integrity.frx.model.FRXPage;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.model.threadkey.ThreadKey;

/* renamed from: X.GlQ, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C35151GlQ implements HP1 {
    public final /* synthetic */ FeedbackReportFragment A00;

    public C35151GlQ(FeedbackReportFragment feedbackReportFragment) {
        this.A00 = feedbackReportFragment;
    }

    @Override // p000X.HP1
    public void C8i() {
        C34445GSt c34445GSt = this.A00.A07;
        if (c34445GSt == null) {
            throw AnonymousClass001.A0O();
        }
        C135286Vy c135286Vy = c34445GSt.A07;
        FbUserSession fbUserSession = c34445GSt.A01;
        ThreadKey threadKey = c34445GSt.A0G;
        EnumC113335Tj enumC113335Tj = c34445GSt.A09;
        String str = c34445GSt.A0Q;
        EnumC113315Th enumC113315ThA00 = C34445GSt.A00(c34445GSt);
        AbstractC93754aD.A1K(fbUserSession, enumC113335Tj);
        C62112rg c62112rgA0A = C18O.A0A(AbstractC187008qz.A00(), "frx_messenger_feedback_ignore_confirmation_tapped");
        if (!c62112rgA0A.isSampled() || threadKey == null) {
            return;
        }
        AbstractC34432GRn.A02(c62112rgA0A, fbUserSession, enumC113335Tj, threadKey);
        C135286Vy.A01(c62112rgA0A, fbUserSession, c135286Vy);
        C135286Vy.A03(c62112rgA0A, fbUserSession, threadKey, enumC113315ThA00, str);
    }

    @Override // p000X.HP1
    public void C8j() {
        AdditionalActionsPage additionalActionsPage;
        C34445GSt c34445GSt = this.A00.A07;
        if (c34445GSt == null) {
            throw AnonymousClass001.A0O();
        }
        FeedbackReportFragment feedbackReportFragment = c34445GSt.A0E;
        if (feedbackReportFragment == null) {
            throw AnonymousClass001.A0O();
        }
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
        FeedbackReportFragment.A0B(gsc.A06(additionalActionsPage, FLF.A08), feedbackReportFragment);
    }
}
