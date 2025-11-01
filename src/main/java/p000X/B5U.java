package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;

/* loaded from: classes6.dex */
public final class B5U extends C62082rd implements C0LR {
    public static final String __redex_internal_original_name = "UgcVisualStyleSelectionFragment";
    public C34820Gfu A00;
    public LithoView A01;
    public AbstractC27651CzM A02;
    public final C0K4 A05 = C29683Dwc.A00(C0RG.A0C, this, 30);
    public final C0K4 A06 = AbstractC22352AkD.A0C(C29683Dwc.A01(this, 31), C29683Dwc.A01(this, 34), C29676DwV.A00(this, null, 10), AbstractC22355AkG.A10());
    public final C273418w A03 = AbstractC22354AkF.A0V(this);
    public final C273418w A04 = AbstractC22354AkF.A0R();

    public static final void A01(B5U b5u) {
        C0X0 c0x0 = b5u.mFragmentManager;
        if (c0x0.A0T() > 0) {
            c0x0.A0w(((C0A7) c0x0.A0d(0)).A07, false);
        }
        if (b5u.getActivity() != null) {
            C0K4 c0k4 = b5u.A05;
            FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
            C22456Alw c22456AlwA03 = AiBotCreationViewModel.A03(AbstractC22353AkE.A0Z(b5u.A06));
            String str = c22456AlwA03 != null ? c22456AlwA03.A0I : null;
            c0k4.getValue();
            AbstractC26265Caa.A00(b5u.requireContext(), fbUserSessionA0C, str);
        }
    }

    public static final void A02(B5U b5u, String str, String str2) {
        C23061AwO c23061AwOA0V = AbstractC22355AkG.A0V(b5u, AbstractC22358AkJ.A0l());
        c23061AwOA0V.A0P(str);
        c23061AwOA0V.A0J(str2);
        c23061AwOA0V.A04();
        c23061AwOA0V.A0F(DC1.A00, AbstractC93744aC.A05(b5u).getString(2132018346));
        AbstractC22355AkG.A17(c23061AwOA0V);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        C29037Dlz.A01(this, AbstractC22355AkG.A0E(this), 48);
        C22436Ala.A03(this, AbstractC22355AkG.A0E(this), 0);
        C22436Ala.A03(this, AbstractC22355AkG.A0E(this), 2);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-954603810);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0F = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        this.A01 = lithoViewA0F;
        frameLayoutA08.addView(lithoViewA0F);
        C0DX.A08(-2114210364, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-404021606);
        this.A01 = null;
        super.onDestroyView();
        C0DX.A08(-276167332, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(this.A05);
        C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
        AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(this.A06);
        EnumC25885CIf enumC25885CIf = EnumC25885CIf.A03;
        Bundle bundle2 = this.mArguments;
        this.A02 = new C0C(contextRequireContext, c0x0A09, AbstractC22356AkH.A0H(bundle2 != null ? bundle2.getSerializable("UgcVisualStyleSelectionFragment.entry_point") : null), fbUserSessionA0C, interfaceC875145mA00, enumC25885CIf, aiBotCreationViewModelA0Z, "UgcVisualStyleSelectionFragment.listener_key", __redex_internal_original_name);
        C29037Dlz.A01(this, AbstractC22355AkG.A0E(this), 48);
        C22436Ala.A03(this, AbstractC22355AkG.A0E(this), 0);
        C22436Ala.A03(this, AbstractC22355AkG.A0E(this), 2);
    }
}
