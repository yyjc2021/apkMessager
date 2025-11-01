package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;

/* loaded from: classes6.dex */
public final class B5F extends C62082rd implements C0LR {
    public static final String __redex_internal_original_name = "UgcCreationInitialDescriptionFragment";
    public LithoView A00;
    public AbstractC27651CzM A01;
    public final C273418w A03 = AbstractC22354AkF.A0V(this);
    public final C0K4 A05 = C29693Dwm.A01(C0RG.A0C, this, 17);
    public final C273418w A04 = AbstractC22354AkF.A0R();
    public final C0K4 A06 = AbstractC22352AkD.A0C(C29693Dwm.A02(this, 18), C29693Dwm.A02(this, 20), new C22532AnB(45, null, this), AbstractC22355AkG.A10());
    public final C273418w A02 = AbstractC22354AkF.A0G();

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1086906671);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0F = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        this.A00 = lithoViewA0F;
        frameLayoutA08.addView(lithoViewA0F);
        C0DX.A08(-26152834, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-2098616301);
        super.onDestroyView();
        this.A00 = null;
        C0DX.A08(1625735372, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1248908602);
        super.onResume();
        View view = this.mView;
        if (view != null) {
            view.requestFocus();
        }
        C0DX.A08(-1486337742, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        Context contextRequireContext = requireContext();
        C0K4 c0k4 = this.A05;
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
        C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
        C0K4 c0k42 = this.A06;
        AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(c0k42);
        EnumC25885CIf enumC25885CIf = EnumC25885CIf.A02;
        Bundle bundle2 = this.mArguments;
        this.A01 = new C0C(contextRequireContext, c0x0A09, AbstractC22356AkH.A0H(bundle2 != null ? bundle2.getSerializable("UgcCreationInitialDescriptionFragment.entry_point") : null), fbUserSessionA0C, interfaceC875145mA00, enumC25885CIf, aiBotCreationViewModelA0Z, "UgcCreationInitialDescriptionFragment.listener_key", __redex_internal_original_name);
        if (AbstractC22357AkI.A0P(this.A02).A1D(AbstractC165607oQ.A0C(c0k4))) {
            ViewModel viewModelA0J = AbstractC22353AkE.A0J(c0k42);
            C29038Dm0.A00(this, viewModelA0J, ViewModelKt.getViewModelScope(viewModelA0J), 19);
        }
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 31);
        DA3 da3A0X = AbstractC22358AkJ.A0X(this.A04);
        c0k4.getValue();
        String strA08 = AiBotCreationViewModel.A08(c0k42);
        Bundle bundle3 = this.mArguments;
        C2ON c2onA0H = AbstractC22356AkH.A0H(bundle3 != null ? bundle3.getSerializable("UgcCreationInitialDescriptionFragment.entry_point") : null);
        C62112rg c62112rgA02 = DA3.A02(da3A0X);
        if (c62112rgA02.isSampled()) {
            AbstractC22352AkD.A1D(c62112rgA02, "ai_custom_creation_screen_shown");
            AbstractC22363AkO.A18(c2onA0H, c62112rgA02, strA08);
        }
    }
}
