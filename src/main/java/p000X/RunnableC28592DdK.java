package p000X;

import androidx.fragment.app.FragmentActivity;
import com.facebook.messaging.cuckoo.thirdpartychats.usernamerevocation.nux.ThirdPartyChatsUsernameRevocationNuxBottomSheet;
import com.facebook.mig.bottomsheet.MigBottomSheetDialogFragment;

/* renamed from: X.DdK */
/* loaded from: classes6.dex */
public final class RunnableC28592DdK implements Runnable {
    public static final String __redex_internal_original_name = "ThirdPartyChatsUsernameRevocationEventHandlerUtils$showNuxIfNeeded$2";
    public final /* synthetic */ FragmentActivity A00;

    public RunnableC28592DdK(FragmentActivity fragmentActivity) {
        this.A00 = fragmentActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CHG chg = MigBottomSheetDialogFragment.A00;
        C0X0 c0x0BH4 = this.A00.BH4();
        C24750yX.A0C(c0x0BH4);
        new ThirdPartyChatsUsernameRevocationNuxBottomSheet().A0x(c0x0BH4, "ThirdPartyChatsUsernameRevocationNuxBottomSheet");
    }
}
