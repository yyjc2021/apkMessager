package p000X;

import android.os.Bundle;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.payments.dialog.PaymentsConfirmDialogFragment;
import com.facebook.payments.p2p.model.verification.ScreenData;

/* loaded from: classes9.dex */
public final class LSk extends C62082rd {
    public static final String __redex_internal_original_name = "RiskFailureFragment";
    public FbUserSession A00;
    public final C0M4 A05 = AbstractC93744aC.A0G();
    public final C0M4 A01 = AbstractC36439HSu.A0Q();
    public final HQK A03 = new NvK(this, 7);
    public final HQK A04 = new NvK(this, 8);
    public final HQK A02 = new NvK(this, 9);

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = ECJ.A09(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        String str;
        PaymentsConfirmDialogFragment paymentsConfirmDialogFragmentA06;
        HQK hqk;
        int iA02 = C0DX.A02(-1292491930);
        super.onActivityCreated(bundle);
        Bundle bundle2 = this.mArguments;
        AnonymousClass066.A00(bundle2);
        ScreenData screenData = (ScreenData) bundle2.get("screen_data");
        if (bundle == null) {
            AnonymousClass066.A00(screenData);
            boolean z = screenData.mVerificationSucceeded;
            boolean z2 = screenData.mHasThrownException;
            if (!z) {
                C0X0 childFragmentManager = getChildFragmentManager();
                if (z2) {
                    str = "unexpected_exception";
                    if (childFragmentManager.A0a("unexpected_exception") == null) {
                        paymentsConfirmDialogFragmentA06 = PaymentsConfirmDialogFragment.A06(getString(2132031856), screenData.mErrorMessage, getString(2132021612), null);
                        hqk = this.A03;
                        paymentsConfirmDialogFragmentA06.A00 = hqk;
                        paymentsConfirmDialogFragmentA06.A0x(getChildFragmentManager(), str);
                    }
                } else {
                    str = "verification_failure";
                    if (childFragmentManager.A0a("verification_failure") == null) {
                        paymentsConfirmDialogFragmentA06 = PaymentsConfirmDialogFragment.A06(getString(2132031856), getString(2132031855), getString(2132021612), getString(2132031854));
                        hqk = this.A04;
                        paymentsConfirmDialogFragmentA06.A00 = hqk;
                        paymentsConfirmDialogFragmentA06.A0x(getChildFragmentManager(), str);
                    }
                }
            } else if (z2) {
                str = "payment_error";
                if (getChildFragmentManager().A0a("payment_error") == null) {
                    paymentsConfirmDialogFragmentA06 = PaymentsConfirmDialogFragment.A06(getString(2132031853), AbstractC22356AkH.A0q(this, screenData.mErrorMessage, 2132031852), getString(2132021612), null);
                    hqk = this.A02;
                    paymentsConfirmDialogFragmentA06.A00 = hqk;
                    paymentsConfirmDialogFragmentA06.A0x(getChildFragmentManager(), str);
                }
            } else {
                C18N.A0I(this.A05).DBR(__redex_internal_original_name, AnonymousClass001.A0Z(screenData, "Invalid ScreenData received for FAILURE screen: ", AnonymousClass001.A0k()));
            }
        }
        PaymentsConfirmDialogFragment paymentsConfirmDialogFragment = (PaymentsConfirmDialogFragment) getChildFragmentManager().A0a("unexpected_exception");
        if (paymentsConfirmDialogFragment != null) {
            paymentsConfirmDialogFragment.A00 = this.A03;
        }
        PaymentsConfirmDialogFragment paymentsConfirmDialogFragment2 = (PaymentsConfirmDialogFragment) getChildFragmentManager().A0a("verification_failure");
        if (paymentsConfirmDialogFragment2 != null) {
            paymentsConfirmDialogFragment2.A00 = this.A04;
        }
        PaymentsConfirmDialogFragment paymentsConfirmDialogFragment3 = (PaymentsConfirmDialogFragment) getChildFragmentManager().A0a("payment_error");
        if (paymentsConfirmDialogFragment3 != null) {
            paymentsConfirmDialogFragment3.A00 = this.A02;
        }
        C0DX.A08(-12566839, iA02);
    }
}
