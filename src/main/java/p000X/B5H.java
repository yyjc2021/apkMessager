package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;

/* loaded from: classes6.dex */
public final class B5H extends C62082rd implements C0LR {
    public static final String __redex_internal_original_name = "UgcEnhancedCreationIntroFragment";
    public LithoView A00;
    public AbstractC27651CzM A01;
    public final C273418w A03 = AbstractC22354AkF.A0V(this);
    public final C0K4 A06 = C29682Dwb.A00(C0RG.A0C, this, 1);
    public final C273418w A04 = AbstractC22354AkF.A0R();
    public final C45441zC A05 = new C45441zC(C18O.A0Z());
    public final C0K4 A07 = AbstractC22352AkD.A0C(C29682Dwb.A01(this, 2), C29682Dwb.A01(this, 3), C29692Dwl.A00(this, null, 5), AbstractC22355AkG.A10());
    public final C273418w A02 = AbstractC22354AkF.A0G();

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(266100514);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0F = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        this.A00 = lithoViewA0F;
        frameLayoutA08.addView(lithoViewA0F);
        C0DX.A08(1267790614, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(303351609);
        super.onDestroyView();
        C27855DAk.A01.A04(C0RG.A0C);
        this.A00 = null;
        C0DX.A08(403834806, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-635977074);
        super.onResume();
        View view = this.mView;
        if (view != null) {
            view.requestFocus();
        }
        C0DX.A08(1275683554, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        EZI eziA02;
        Object value;
        BTD btd;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        InterfaceC875145m interfaceC875145mA00 = AbstractC44921yC.A00(view);
        Context contextRequireContext = requireContext();
        C0K4 c0k4 = this.A06;
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
        C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
        C0K4 c0k42 = this.A07;
        AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(c0k42);
        this.A01 = new C0C(contextRequireContext, c0x0A09, aiBotCreationViewModelA0Z != null ? aiBotCreationViewModelA0Z.A01 : null, fbUserSessionA0C, interfaceC875145mA00, EnumC25885CIf.A02, aiBotCreationViewModelA0Z, "UgcEnhancedCreationIntroFragment.listener_key", __redex_internal_original_name);
        C27855DAk c27855DAk = C27855DAk.A01;
        c0k4.getValue();
        EnumC25960CLg enumC25960CLg = EnumC25960CLg.A04;
        String string = enumC25960CLg.toString();
        C23896BPy c23896BPy = AbstractC22353AkE.A0Z(c0k42).A07;
        if (c23896BPy == null) {
            throw AnonymousClass001.A0O();
        }
        c27855DAk.A05(string, String.valueOf(AbstractC27814D5p.A02(c23896BPy, enumC25960CLg)));
        AiBotCreationViewModel aiBotCreationViewModelA0Z2 = AbstractC22353AkE.A0Z(c0k42);
        C22456Alw c22456AlwA03 = AiBotCreationViewModel.A03(aiBotCreationViewModelA0Z2);
        if (c22456AlwA03 != null && (str = c22456AlwA03.A0G) != null && (eziA02 = AiBotCreationViewModel.A02(enumC25960CLg, aiBotCreationViewModelA0Z2, str)) != null) {
            C0WC c0wc = aiBotCreationViewModelA0Z2.A0I;
            do {
                value = c0wc.getValue();
                btd = (BTD) value;
            } while (!c0wc.AH4(value, new BTD(btd.A01, btd.A00, btd.A02, 1, true)));
            AbstractC42681u7.A02(null, null, new C22938AuA(aiBotCreationViewModelA0Z2, eziA02, this, (InterfaceC09350Kg) null, 1), ViewModelKt.getViewModelScope(aiBotCreationViewModelA0Z2), 3);
        }
        C23896BPy c23896BPy2 = AbstractC22353AkE.A0Z(c0k42).A07;
        if (c23896BPy2 == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC42681u7.A02(null, null, new C29013Dl9(this, null, AbstractC27814D5p.A00(c23896BPy2, enumC25960CLg), AnonymousClass001.A01(AbstractC22353AkE.A0Z(c0k42).A0Y.getValue()), 4), AbstractC22355AkG.A0E(this), 3);
        DA3 da3A0X = AbstractC22358AkJ.A0X(this.A04);
        C2ON c2onA01 = AiBotCreationViewModel.A01(c0k42);
        String strA08 = AiBotCreationViewModel.A08(c0k42);
        String strA07 = AiBotCreationViewModel.A07(c0k42);
        C24750yX.A0G(strA07, 2);
        C62112rg c62112rgA02 = DA3.A02(da3A0X);
        if (c62112rgA02.isSampled()) {
            AbstractC22363AkO.A17(c2onA01, c62112rgA02, strA07, "enhanced_creation_introduction_screen_shown", strA08);
        }
    }
}
