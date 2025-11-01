package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.immersive.preview.viewmodel.AiBotImmersivePreviewTabViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4l extends C62082rd implements InterfaceC876245z, C0LR {
    public static final String __redex_internal_original_name = "AiBotImmersivePreviewTabFragment";
    public LithoView A00;
    public LithoView A01;
    public C0E A02;
    public final C273418w A03 = AbstractC22354AkF.A0V(this);
    public final C273418w A04;
    public final C0K4 A05;
    public final C0K4 A06;
    public final C0K4 A07;

    public B4l() {
        Integer num = C0RG.A0C;
        this.A06 = C29684Dwd.A00(num, this, 34);
        this.A05 = C29684Dwd.A00(num, this, 33);
        C29684Dwd c29684DwdA01 = C29684Dwd.A01(this, 41);
        C0K4 c0k4A00 = C29684Dwd.A00(num, C29684Dwd.A01(this, 38), 39);
        this.A07 = AbstractC22352AkD.A0C(C29684Dwd.A01(c0k4A00, 40), c29684DwdA01, C29692Dwl.A00(c0k4A00, null, 38), AbstractC93734aB.A1G(AiBotImmersivePreviewTabViewModel.class));
        this.A04 = AbstractC22358AkJ.A0R(this.A06, 82613);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        DN0.A00(this, 1);
    }

    @Override // p000X.InterfaceC876245z
    public boolean Bqr() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1079418305);
        C24750yX.A0G(layoutInflater, 0);
        View viewInflate = layoutInflater.inflate(C01932._name_removed__res_0x7f1e005d, viewGroup, false);
        AbstractC22364AkP.A0q(viewInflate, this.A03.A00);
        this.A01 = (LithoView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b11f9);
        this.A00 = (LithoView) viewInflate.requireViewById(R.id._name_removed__res_0x7f0b11f5);
        C0DX.A08(-1295474196, iA02);
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-962407726);
        super.onDestroyView();
        this.A01 = null;
        this.A02 = null;
        this.A00 = null;
        C0DX.A08(1209130970, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C0E c0e;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        LithoView lithoView = this.A01;
        if (lithoView != null) {
            this.A02 = new C0E(lithoView, this);
        }
        LithoView lithoView2 = this.A01;
        if (lithoView2 != null && (c0e = this.A02) != null) {
            FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(this.A06);
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A03);
            AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModelA0Q = AbstractC22356AkH.A0Q(this);
            C18Q.A0W(fbUserSessionA0C, migColorSchemeA0o, aiBotImmersivePreviewTabViewModelA0Q);
            C24321Bdu c24321Bdu = new C24321Bdu();
            c24321Bdu.A00 = fbUserSessionA0C;
            c24321Bdu.A03 = migColorSchemeA0o;
            c24321Bdu.A02 = aiBotImmersivePreviewTabViewModelA0Q;
            c24321Bdu.A01 = c0e;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView2.A11(c24321Bdu);
        }
        LithoView lithoView3 = this.A00;
        if (lithoView3 != null) {
            FbUserSession fbUserSessionA0C2 = AbstractC165607oQ.A0C(this.A06);
            MigColorScheme migColorSchemeA0o2 = AbstractC165627oS.A0o(this.A03);
            AiBotImmersivePreviewTabViewModel aiBotImmersivePreviewTabViewModelA0Q2 = AbstractC22356AkH.A0Q(this);
            C29684Dwd c29684DwdA01 = C29684Dwd.A01(this, 35);
            C29684Dwd c29684DwdA012 = C29684Dwd.A01(this, 36);
            C29684Dwd c29684DwdA013 = C29684Dwd.A01(this, 37);
            C18Q.A0W(fbUserSessionA0C2, migColorSchemeA0o2, aiBotImmersivePreviewTabViewModelA0Q2);
            C24574Bhz c24574Bhz = new C24574Bhz();
            c24574Bhz.A00 = fbUserSessionA0C2;
            c24574Bhz.A02 = migColorSchemeA0o2;
            c24574Bhz.A01 = aiBotImmersivePreviewTabViewModelA0Q2;
            c24574Bhz.A04 = c29684DwdA01;
            c24574Bhz.A03 = c29684DwdA012;
            c24574Bhz.A05 = c29684DwdA013;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            lithoView3.A11(c24574Bhz);
        }
        C29037Dlz.A01(this, AbstractC22355AkG.A0D(this), 28);
        AbstractC30195ECn.A00().A01(requireContext(), C2ON.A0W, AbstractC165607oQ.A0C(this.A06));
    }
}
