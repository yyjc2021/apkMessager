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
public final class B59 extends C62082rd implements C0LR {
    public static final String __redex_internal_original_name = "UgcVoiceSelectionFragment";
    public LithoView A00;
    public AbstractC27651CzM A01;
    public InterfaceC875145m A02;
    public final C273418w A03 = AbstractC22354AkF.A0V(this);
    public final C0K4 A05 = C29693Dwm.A01(C0RG.A0C, this, 28);
    public final C0K4 A06 = AbstractC22352AkD.A0C(C29693Dwm.A02(this, 29), C29693Dwm.A02(this, 30), C29692Dwl.A00(this, null, 0), AbstractC22355AkG.A10());
    public final C273418w A04 = AbstractC22354AkF.A0R();

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1863703500);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(contextRequireContext);
        this.A00 = lithoViewA0N;
        frameLayoutA08.addView(lithoViewA0N);
        C0DX.A08(87972071, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-2117263283);
        super.onDestroyView();
        this.A00 = null;
        C0DX.A08(-1153495124, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A02 = AbstractC44921yC.A00(view);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(this.A05);
        C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
        InterfaceC875145m interfaceC875145m = this.A02;
        if (interfaceC875145m == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        C0K4 c0k4 = this.A06;
        AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(c0k4);
        Bundle bundle2 = this.mArguments;
        EnumC25885CIf enumC25885CIf = (bundle2 == null || !bundle2.getBoolean("UgcVoiceSelectionFragment.is_edit_mode")) ? EnumC25885CIf.A02 : EnumC25885CIf.A03;
        Bundle bundle3 = this.mArguments;
        this.A01 = new C0C(contextRequireContext, c0x0A09, AbstractC22356AkH.A0H(bundle3 != null ? bundle3.getSerializable("UgcVoiceSelectionFragment.entry_point") : null), fbUserSessionA0C, interfaceC875145m, enumC25885CIf, aiBotCreationViewModelA0Z, "UgcVoiceSelectionFragment.listener_key", __redex_internal_original_name);
        DA3 da3A0X = AbstractC22358AkJ.A0X(this.A04);
        String strA08 = AiBotCreationViewModel.A08(c0k4);
        Bundle bundle4 = this.mArguments;
        C2ON c2onA0H = AbstractC22356AkH.A0H(bundle4 != null ? bundle4.getSerializable("UgcVoiceSelectionFragment.entry_point") : null);
        Bundle bundle5 = this.mArguments;
        String str = (bundle5 == null || !bundle5.getBoolean("UgcVoiceSelectionFragment.is_edit_mode")) ? "Settings" : "Review";
        C62112rg c62112rgA02 = DA3.A02(da3A0X);
        if (c62112rgA02.isSampled()) {
            AbstractC22361AkM.A16(c2onA0H, c62112rgA02, "enhanced_creation_voice_selection_screen_shown", strA08);
            AbstractC22363AkO.A1G(c62112rgA02, "screen_entry_point", str);
        }
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 38);
    }
}
