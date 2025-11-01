package p000X;

import com.facebook.messaging.accountswitch.addaccount.AddAccountDialogFragment;
import com.facebook.messaging.accountswitch.fragment.BaseLoadingActionDialogFragment;

/* loaded from: classes9.dex */
public final class OBN implements Runnable {
    public static final String __redex_internal_original_name = "AddAccountDialogFragment$oAuthListener$1$onOauthError$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ AddAccountDialogFragment A01;

    public OBN(AddAccountDialogFragment addAccountDialogFragment, int i) {
        this.A01 = addAccountDialogFragment;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AddAccountDialogFragment addAccountDialogFragment = this.A01;
        C125865w9 c125865w9 = (C125865w9) AbstractC22356AkH.A0l(addAccountDialogFragment, 49309);
        GD1 gd1A00 = GRP.A00(addAccountDialogFragment.requireContext());
        boolean z = AddAccountDialogFragment.A0H;
        gd1A00.A00 = ((BaseLoadingActionDialogFragment) addAccountDialogFragment).A09.Ajy();
        gd1A00.A00(this.A00);
        GRP.A01(gd1A00, c125865w9);
    }
}
