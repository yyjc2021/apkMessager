package p000X;

import android.content.Context;
import android.net.Uri;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.e2eenoticenux.bottomsheet.EducationInterstitialBottomSheetFragment;

/* loaded from: classes5.dex */
public final class AIY implements InterfaceC22036AeY {
    public FbUserSession A00;
    public C62082rd A01;

    @Override // p000X.InterfaceC22036AeY
    public void BPl(Context context, InterfaceC1519178w interfaceC1519178w) {
        C62082rd c62082rd;
        C24750yX.A0I(context, interfaceC1519178w);
        if (!C9IB.A00(5, interfaceC1519178w) || (c62082rd = this.A01) == null) {
            return;
        }
        C205579p5 c205579p5 = (C205579p5) AbstractC272018e.A05(69400);
        FbUserSession fbUserSession = this.A00;
        Uri uriA0G = AbstractC93734aB.A0G(AbstractC22351AkC.A00(154));
        C24750yX.A0G(fbUserSession, 0);
        if (C18N.A1X(C273418w.A09(c205579p5.A00), 36316619957873944L)) {
            new EducationInterstitialBottomSheetFragment().A0x(c62082rd.mFragmentManager, "E2eeNoticeCallToActionHandler");
        } else {
            AbstractC165627oS.A0c().A01(context, uriA0G, fbUserSession);
        }
    }
}
