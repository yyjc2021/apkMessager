package p000X;

import android.os.Parcelable;
import com.facebook.litho.LithoView;
import com.facebook.messaging.rtc.incall.impl.widgets.useractions.creating.UserActionsDialogFragment;
import com.facebook.user.model.UserKey;

/* loaded from: classes8.dex */
public final class KGV implements InterfaceC76243eo {
    public final /* synthetic */ UserActionsDialogFragment A00;

    public KGV(UserActionsDialogFragment userActionsDialogFragment) {
        this.A00 = userActionsDialogFragment;
    }

    @Override // p000X.InterfaceC76243eo
    public void CJC(C8MC c8mc) {
    }

    @Override // p000X.InterfaceC76243eo
    public void CJF(C8MC c8mc, C8MC c8mc2) {
        LithoView lithoView;
        UserActionsDialogFragment userActionsDialogFragment = this.A00;
        Parcelable parcelable = userActionsDialogFragment.requireArguments().getParcelable("participant_key");
        if (parcelable == null) {
            throw AnonymousClass001.A0O();
        }
        UserKey userKey = (UserKey) parcelable;
        C8MA c8ma = c8mc2.A03;
        if (c8ma.A03.equals(userKey.f3830id)) {
            if (c8ma.A00() == C1q6.DISCONNECTED) {
                UserActionsDialogFragment.A08(userActionsDialogFragment);
                return;
            }
            IUG iugA06 = UserActionsDialogFragment.A06(AbstractC22357AkI.A0I(userActionsDialogFragment), userActionsDialogFragment, userKey);
            DialogC39082Ift dialogC39082Ift = userActionsDialogFragment.A01;
            if (dialogC39082Ift == null || !dialogC39082Ift.isShowing() || (lithoView = userActionsDialogFragment.A08) == null) {
                return;
            }
            lithoView.A10(iugA06);
        }
    }

    public KGV() {
    }
}
