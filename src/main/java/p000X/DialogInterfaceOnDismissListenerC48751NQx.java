package p000X;

import android.content.DialogInterface;
import androidx.fragment.app.Fragment;
import com.facebook.base.activity.FbFragmentActivity;
import com.facebookpay.logging.LoggingContext;
import com.facebookpay.paypal.model.PaypalConsentLaunchParams;

/* renamed from: X.NQx */
/* loaded from: classes9.dex */
public final class DialogInterfaceOnDismissListenerC48751NQx implements DialogInterface.OnDismissListener {

    /* renamed from: $t */
    public final int f2806$t;
    public final Object A00;

    public DialogInterfaceOnDismissListenerC48751NQx(Object obj, int i) {
        this.f2806$t = i;
        this.A00 = obj;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Object obj;
        String str;
        switch (this.f2806$t) {
            case 0:
                LLK llk = (LLK) this.A00;
                if (llk.A0S != null) {
                    llk.A0T(MJR.A1Q, C0RG.A01);
                    return;
                }
                return;
            case 1:
                LT7 lt7 = (LT7) this.A00;
                lt7.A08 = false;
                if (!lt7.isAdded() || (obj = lt7.A05) == null) {
                    return;
                }
                break;
            case 2:
                ((LT7) this.A00).A08 = false;
                return;
            case 3:
                obj = this.A00;
                break;
            case 4:
                ((C125325v6) this.A00).A00 = null;
                return;
            default:
                O1H o1h = C95914eP.A08().A02;
                LLJ llj = (LLJ) this.A00;
                LoggingContext loggingContext = llj.A05;
                if (loggingContext == null) {
                    str = "loggingContext";
                } else {
                    PaypalConsentLaunchParams paypalConsentLaunchParams = llj.A06;
                    if (paypalConsentLaunchParams != null) {
                        o1h.A01(loggingContext, "cancel", Long.parseLong(paypalConsentLaunchParams.A05));
                        llj.A09.setValue(NPO.A03(null, new OKF()));
                        Fragment fragment = llj.mParentFragment;
                        C24750yX.A0K(fragment, "null cannot be cast to non-null type com.facebookpay.widget.bottomsheet.base.FBPayBottomSheetDialogFragment");
                        ((C09Z) fragment).onDismiss(dialogInterface);
                        return;
                    }
                    str = "launchParams";
                }
                C24750yX.A0O(str);
                throw C0RU.createAndThrow();
        }
        ((FbFragmentActivity) obj).finish();
    }
}
