package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.bloks.messenger.activity.MSGBloksActivity;
import com.facebook.messaging.integrity.frx.model.FRXPage;
import com.facebook.messaging.integrity.frx.p050ui.fragment.FeedbackReportFragment;
import com.facebook.messaging.integrity.frx.p050ui.nav.FRXNavState;
import java.util.ArrayList;

/* renamed from: X.G7x */
/* loaded from: classes7.dex */
public final class C34121G7x {
    public final /* synthetic */ FeedbackReportFragment A00;

    public C34121G7x(FeedbackReportFragment feedbackReportFragment) {
        this.A00 = feedbackReportFragment;
    }

    public void A00() {
        FRXPage fRXPage;
        FeedbackReportFragment feedbackReportFragment = this.A00;
        C34299GHd c34299GHd = feedbackReportFragment.A0I;
        if (c34299GHd != null) {
            FRXNavState fRXNavState = feedbackReportFragment.A0H;
            InterfaceC36265HLr interfaceC36265HLr = feedbackReportFragment.A01;
            if (interfaceC36265HLr != null && fRXNavState != null && fRXNavState.A00.size() == 1) {
                ((MSGBloksActivity) interfaceC36265HLr).onBackPressed();
                return;
            }
            C33785Fvg c33785Fvg = feedbackReportFragment.A0q;
            C24750yX.A0G(c33785Fvg, 0);
            if (fRXNavState == null || fRXNavState.A00.size() == 0) {
                return;
            }
            ArrayList arrayList = fRXNavState.A00;
            if (!arrayList.isEmpty()) {
                arrayList.remove(ECF.A06(arrayList));
            }
            FeedbackReportFragment feedbackReportFragment2 = c33785Fvg.A00;
            FRXPage fRXPageA06 = FeedbackReportFragment.A06(feedbackReportFragment2);
            if (fRXPageA06 == null || feedbackReportFragment2.A0M == null) {
                fRXPage = null;
            } else {
                FbUserSession fbUserSession = feedbackReportFragment2.A00;
                if (fbUserSession == null) {
                    throw AnonymousClass001.A0O();
                }
                fRXPage = (FRXPage) fRXPageA06.A00(fbUserSession, new C35164Gle(feedbackReportFragment2));
            }
            ArrayList arrayList2 = fRXNavState.A00;
            if (!arrayList2.isEmpty()) {
                arrayList2.remove(ECF.A06(arrayList2));
            }
            if (fRXPage != null) {
                fRXNavState.A00.add(fRXPage);
                C34299GHd.A00(fRXPage, c34299GHd, false);
            }
        }
    }
}
