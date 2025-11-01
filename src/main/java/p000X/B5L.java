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
import java.io.Serializable;
import java.util.List;

/* loaded from: classes6.dex */
public final class B5L extends C62082rd implements C0LR {
    public static final String __redex_internal_original_name = "UgcEnhancedCreationAdvancedSettingsFragment";
    public LithoView A00;
    public AbstractC27651CzM A01;
    public final C273418w A03 = AbstractC22354AkF.A0V(this);
    public final C0K4 A05 = C29693Dwm.A01(C0RG.A0C, this, 42);
    public final C0K4 A06 = AbstractC22352AkD.A0C(C29693Dwm.A02(this, 43), C29693Dwm.A02(this, 44), C29692Dwl.A00(this, null, 2), AbstractC22355AkG.A10());
    public final C273418w A02 = AbstractC22354AkF.A0G();
    public final C273418w A04 = AbstractC22354AkF.A0R();

    public static final EnumC25885CIf A01(B5L b5l) {
        Bundle bundle = b5l.mArguments;
        Serializable serializable = bundle != null ? bundle.getSerializable("UgcEnhancedCreationAdvancedSettingsFragment.creation_mode") : null;
        C24750yX.A0K(serializable, "null cannot be cast to non-null type com.facebook.messaging.aibot.botpicker.ugcbot.creation.uistate.AiEditorCreationMode");
        return (EnumC25885CIf) serializable;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-463469287);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0F = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        this.A00 = lithoViewA0F;
        frameLayoutA08.addView(lithoViewA0F);
        C0DX.A08(-1172195201, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(695903778);
        this.A00 = null;
        super.onDestroyView();
        C0DX.A08(349030630, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C22456Alw c22456AlwA0Y;
        C22454Alu c22454Alu;
        Object value;
        String str2;
        List list;
        List list2;
        List list3;
        List list4;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        View view2 = this.mView;
        if (view2 != null) {
            AbstractC22363AkO.A11(view2);
        }
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(this.A05);
        C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
        C0K4 c0k4 = this.A06;
        AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(c0k4);
        this.A01 = new C0C(contextRequireContext, c0x0A09, aiBotCreationViewModelA0Z != null ? aiBotCreationViewModelA0Z.A01 : null, fbUserSessionA0C, interfaceC875145mA00, A01(this), aiBotCreationViewModelA0Z, "UgcEnhancedCreationAdvancedSettingsFragment.listener_key", __redex_internal_original_name);
        AiBotCreationViewModel aiBotCreationViewModelA0Z2 = AbstractC22353AkE.A0Z(c0k4);
        C0WC c0wc = aiBotCreationViewModelA0Z2.A0G;
        C22456Alw c22456AlwA0Y2 = AbstractC22353AkE.A0Y(c0wc);
        if (c22456AlwA0Y2 != null && (str = c22456AlwA0Y2.A0J) != null && (c22456AlwA0Y = AbstractC22353AkE.A0Y(c0wc)) != null && (c22454Alu = c22456AlwA0Y.A04) != null) {
            C0WC c0wc2 = aiBotCreationViewModelA0Z2.A0F;
            do {
                value = c0wc2.getValue();
                str2 = c22454Alu.A07;
                list = (List) c22454Alu.A04;
                list2 = (List) c22454Alu.A05;
                list3 = (List) c22454Alu.A03;
                list4 = (List) c22454Alu.A01;
                AbstractC93764aE.A0k(2, list, list2, list3);
                C24750yX.A0G(list4, 5);
            } while (!c0wc2.AH4(value, new C22455Alv(str, str2, list, list2, list3, list4)));
        }
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 40);
        DA3 da3A0X = AbstractC22358AkJ.A0X(this.A04);
        String string = A01(this).toString();
        String strA08 = AiBotCreationViewModel.A08(c0k4);
        C2ON c2onA01 = AiBotCreationViewModel.A01(c0k4);
        String strA06 = AiBotCreationViewModel.A06(c0k4);
        String strA07 = AiBotCreationViewModel.A07(c0k4);
        C24750yX.A0G(string, 0);
        C62112rg c62112rgA02 = DA3.A02(da3A0X);
        if (c62112rgA02.isSampled()) {
            AbstractC22352AkD.A1D(c62112rgA02, "enhanced_creation_advanced_settings_screen_shown");
            AbstractC22352AkD.A1C(c62112rgA02, AbstractC22358AkJ.A0t(strA06));
            AbstractC22356AkH.A17(c2onA01, c62112rgA02, "session_id", strA08);
            AbstractC22362AkN.A1J(c62112rgA02, "creation_mode", string, C18N.A17("flow_type", strA07));
            AbstractC22359AkK.A1G(c62112rgA02);
        }
    }
}
