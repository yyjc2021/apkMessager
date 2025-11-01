package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class B5N extends C62082rd implements C0LR {
    public static final String __redex_internal_original_name = "UgcProfileImageEditFragment";
    public InterfaceC875145m A00;
    public LithoView A01;
    public final C273418w A02 = AbstractC22354AkF.A0V(this);
    public final C0K4 A05 = C29693Dwm.A01(C0RG.A0C, this, 25);
    public final C0K4 A06 = AbstractC22352AkD.A0C(C29693Dwm.A02(this, 26), C29693Dwm.A02(this, 27), new C22532AnB(47, null, this), AbstractC22355AkG.A10());
    public final C273418w A03 = AbstractC22354AkF.A0R();
    public final C45441zC A04 = new C45441zC(C18O.A0Z());

    public static final EnumC25885CIf A01(B5N b5n) {
        Bundle bundle = b5n.mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable("UgcProfileImageEditFragment.creation_mode") : null;
        C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.aibot.botpicker.ugcbot.creation.uistate.AiEditorCreationMode");
        return (EnumC25885CIf) serializable;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(953470973);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0N = AbstractC22356AkH.A0N(contextRequireContext);
        this.A01 = lithoViewA0N;
        frameLayoutA08.addView(lithoViewA0N);
        C0DX.A08(-120742340, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(2123120297);
        super.onDestroyView();
        Integer num = C0RG.A0C;
        C24750yX.A0G(num, 0);
        AbstractC26261CaW.A00(num, 400896062);
        this.A01 = null;
        C0DX.A08(-225287329, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-582658763);
        super.onResume();
        C0DX.A08(-1246399883, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = AbstractC44921yC.A00(view);
        C0K4 c0k4 = this.A06;
        AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(c0k4);
        C0WC c0wc = aiBotCreationViewModelA0Z.A0M;
        while (!c0wc.AH4(c0wc.getValue(), aiBotCreationViewModelA0Z.A0N.getValue())) {
        }
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 35);
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 36);
        int iOrdinal = A01(this).ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                throw C18N.A16();
            }
            DA3 da3A0X = AbstractC22358AkJ.A0X(this.A03);
            String strA06 = AiBotCreationViewModel.A06(c0k4);
            C56332fO c56332fOA01 = DA3.A01(da3A0X);
            if (C0JZ.A00(c56332fOA01)) {
                AbstractC22356AkH.A18(c56332fOA01, AbstractC22361AkM.A0k(c56332fOA01, "settings_main_screen_edit_profile_picture_screen_shown", strA06));
                return;
            }
            return;
        }
        DA3 da3A0X2 = AbstractC22358AkJ.A0X(this.A03);
        this.A05.getValue();
        String strA08 = AiBotCreationViewModel.A08(c0k4);
        Bundle bundle2 = this.mArguments;
        C2ON c2onA0H = AbstractC22356AkH.A0H(bundle2 != null ? bundle2.getSerializable("UgcProfileImageEditFragment.entry_point") : null);
        Bundle bundle3 = this.mArguments;
        String string = bundle3 != null ? bundle3.getString("UgcProfileImageEditFragment.creation_type") : null;
        C62112rg c62112rgA02 = DA3.A02(da3A0X2);
        if (c62112rgA02.isSampled()) {
            AbstractC22361AkM.A16(c2onA0H, c62112rgA02, "edit_ai_details_avatar_screen_shown", strA08);
            if (string != null) {
                AbstractC22362AkN.A1I(c62112rgA02, string);
            }
            AbstractC22359AkK.A1G(c62112rgA02);
        }
    }
}
