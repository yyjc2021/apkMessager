package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.aiplugins.subscriptions.dialog.AiSingleSubscriptionBottomSheetDialogFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class DR2 implements E8F {
    public final /* synthetic */ AiSingleSubscriptionBottomSheetDialogFragment A00;

    public DR2(AiSingleSubscriptionBottomSheetDialogFragment aiSingleSubscriptionBottomSheetDialogFragment) {
        this.A00 = aiSingleSubscriptionBottomSheetDialogFragment;
    }

    @Override // p000X.E8F
    public void CQR(List list) {
        C24750yX.A0G(list, 0);
        if (list.isEmpty()) {
            return;
        }
        AiSingleSubscriptionBottomSheetDialogFragment aiSingleSubscriptionBottomSheetDialogFragment = this.A00;
        BQY bqy = (BQY) list.get(0);
        C27383Ctz c27383Ctz = AiSingleSubscriptionBottomSheetDialogFragment.A03;
        LithoView lithoView = aiSingleSubscriptionBottomSheetDialogFragment.A01;
        if (lithoView != null) {
            String str = bqy.A0A;
            if (str == null) {
                str = "";
            }
            MigColorScheme migColorSchemeA1U = aiSingleSubscriptionBottomSheetDialogFragment.A1U();
            C24750yX.A0G(migColorSchemeA1U, 2);
            C24099BaK c24099BaK = new C24099BaK();
            c24099BaK.A01 = str;
            c24099BaK.A00 = migColorSchemeA1U;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView.A11(c24099BaK);
        }
        LithoView lithoView2 = aiSingleSubscriptionBottomSheetDialogFragment.A00;
        if (lithoView2 != null) {
            FbUserSession fbUserSession = aiSingleSubscriptionBottomSheetDialogFragment.fbUserSession;
            MigColorScheme migColorSchemeA1U2 = aiSingleSubscriptionBottomSheetDialogFragment.A1U();
            C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(aiSingleSubscriptionBottomSheetDialogFragment, 2);
            AbstractC22360AkL.A0x(1, 2, fbUserSession, bqy, migColorSchemeA1U2);
            C24317Bdq c24317Bdq = new C24317Bdq();
            c24317Bdq.A00 = fbUserSession;
            c24317Bdq.A01 = bqy;
            c24317Bdq.A02 = migColorSchemeA1U2;
            c24317Bdq.A03 = c22615AoZA0w;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView2.A11(c24317Bdq);
        }
    }
}
