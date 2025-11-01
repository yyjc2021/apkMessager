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
public final class B5G extends C62082rd implements C0LR {
    public static final String __redex_internal_original_name = "UgcProfileCreationLoadingFragment";
    public LithoView A00;
    public AbstractC27651CzM A01;
    public final C0K4 A05 = C29683Dwc.A00(C0RG.A0C, this, 27);
    public final C93784aG A04 = AbstractC22358AkJ.A0l();
    public final C0K4 A06 = AbstractC22352AkD.A0C(C29683Dwc.A01(this, 28), C29683Dwc.A01(this, 29), C29676DwV.A00(this, null, 9), AbstractC22355AkG.A10());
    public final C273418w A02 = AbstractC22354AkF.A0G();
    public final C273418w A03 = AbstractC22354AkF.A0V(this);

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        C29037Dlz.A01(this, AbstractC22355AkG.A0E(this), 45);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(691015927);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0F = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        this.A00 = lithoViewA0F;
        frameLayoutA08.addView(lithoViewA0F);
        C0DX.A08(-1503114963, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(708077920);
        this.A00 = null;
        super.onDestroyView();
        C0DX.A08(435113572, iA02);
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
        this.A01 = new C0C(contextRequireContext, c0x0A09, AbstractC22356AkH.A0H(bundle2 != null ? bundle2.getSerializable("UgcProfileCreationLoadingFragment.entry_point") : null), fbUserSessionA0C, interfaceC875145mA00, enumC25885CIf, aiBotCreationViewModelA0Z, "UgcProfileCreationLoadingFragment.listener_key", __redex_internal_original_name);
        C29037Dlz.A01(this, AbstractC22355AkG.A0E(this), 45);
    }
}
