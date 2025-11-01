package p000X;

import android.app.Dialog;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.messaging.rtc.incall.impl.widgets.CallStatusView;
import com.facebook.messaging.rtc.safetywarning.SafetyWarningInterstitialDialogFragment;
import com.facebook.messaging.rtc.safetywarning.SafetyWarningInterstitialViewState;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.9Bt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C193619Bt extends C62082rd implements InterfaceC21975AdY {
    public static final String __redex_internal_original_name = "SafetyWarningInterstitialFragment";
    public SafetyWarningInterstitialDialogFragment A00;
    public final C0K4 A01 = C187098rB.A01(this, 39);

    @NeverInline
    public C193619Bt() {
    }

    @Override // p000X.InterfaceC21975AdY
    public /* bridge */ /* synthetic */ void Cpq(InterfaceC21880Abz interfaceC21880Abz) {
        SafetyWarningInterstitialViewState safetyWarningInterstitialViewState = (SafetyWarningInterstitialViewState) interfaceC21880Abz;
        C24750yX.A0G(safetyWarningInterstitialViewState, 0);
        if (this.mFragmentManager.A0a("SafetyWarningInterstitial") == null) {
            Bundle bundleA0G = C18N.A0G();
            bundleA0G.putParcelable("safety_warning_interstitial_view_state", safetyWarningInterstitialViewState);
            SafetyWarningInterstitialDialogFragment safetyWarningInterstitialDialogFragment = new SafetyWarningInterstitialDialogFragment();
            safetyWarningInterstitialDialogFragment.setArguments(bundleA0G);
            this.A00 = safetyWarningInterstitialDialogFragment;
            safetyWarningInterstitialDialogFragment.A01 = new C9RR(this);
            safetyWarningInterstitialDialogFragment.A0x(this.mFragmentManager, "SafetyWarningInterstitial");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-743914010);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e06ec, viewGroup, false);
        C0DX.A08(15514087, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        Dialog dialog;
        int iA02 = C0DX.A02(1206535999);
        super.onDestroy();
        SafetyWarningInterstitialDialogFragment safetyWarningInterstitialDialogFragment = this.A00;
        if (safetyWarningInterstitialDialogFragment != null && (dialog = safetyWarningInterstitialDialogFragment.mDialog) != null) {
            dialog.dismiss();
        }
        C0DX.A08(-774726268, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(-1223947837);
        super.onPause();
        C8r3.A0R(this.A01);
        C0DX.A08(1147230824, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws Resources.NotFoundException, NumberFormatException {
        int iA02 = C0DX.A02(-1679914837);
        super.onResume();
        C8r3.A0Q(this, this.A01);
        C0DX.A08(859374001, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        C176138Kc c176138Kc = (C176138Kc) C18N.A0q(((CallStatusView) C62082rd.A0U(this, R.id._name_removed__res_0x7f0b0398)).A0O);
        if (C24750yX.areEqual(c176138Kc.A01, "")) {
            return;
        }
        c176138Kc.A01 = "";
        C176138Kc.A05(c176138Kc);
    }
}
