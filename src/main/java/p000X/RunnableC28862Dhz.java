package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.base.activity.parcel.OpaqueParcelable;
import com.facebook.interstitial.triggers.InterstitialTrigger;
import com.facebook.messaging.quickpromotion.interstitial.p059ui.bottomsheet.MessengerQpBottomSheetFragment;
import com.facebook.messaging.quickpromotion.model.MessengerQuickPromotionViewModel;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;
import redex.C$StoreFenceHelper;

/* renamed from: X.Dhz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28862Dhz implements Runnable {
    public static final String __redex_internal_original_name = "MessengerQuickPromotionInterstitialManager$launchMsysInterstitialBottomSheet$1";
    public final /* synthetic */ C0X0 A00;
    public final /* synthetic */ FbUserSession A01;
    public final /* synthetic */ InterstitialTrigger A02;
    public final /* synthetic */ C86253zw A03;

    public RunnableC28862Dhz(C0X0 c0x0, FbUserSession fbUserSession, InterstitialTrigger interstitialTrigger, C86253zw c86253zw) {
        this.A01 = fbUserSession;
        this.A00 = c0x0;
        this.A02 = interstitialTrigger;
        this.A03 = c86253zw;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CHG chg = MigBottomSheetDialogFragment.A00;
        C0X0 c0x0 = this.A00;
        InterstitialTrigger interstitialTrigger = this.A02;
        C86253zw c86253zw = this.A03;
        new C22490AmU(37, (Object) null, c86253zw).invoke();
        Bundle bundleA0G = C18N.A0G();
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        bundleA0G.putParcelable("qp_view_model", new OpaqueParcelable(new MessengerQuickPromotionViewModel(interstitialTrigger.A01, c86253zw)));
        bundleA0G.putParcelable("qp_trigger", new OpaqueParcelable(interstitialTrigger));
        MessengerQpBottomSheetFragment messengerQpBottomSheetFragment = new MessengerQpBottomSheetFragment();
        messengerQpBottomSheetFragment.setArguments(bundleA0G);
        C0A7 c0a7 = new C0A7(c0x0);
        c0a7.A0R(messengerQpBottomSheetFragment, "MessengerInterstitialBaseFragment");
        c0a7.A07();
    }
}
