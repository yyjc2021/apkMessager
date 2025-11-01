package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;

/* loaded from: classes6.dex */
public final class B5J extends C62082rd implements C0LR {
    public static final String __redex_internal_original_name = "UgcEnhancedCreationPersonalityFragment";
    public LithoView A00;
    public AbstractC27651CzM A01;
    public InterfaceC875145m A02;
    public final C273418w A04 = AbstractC22354AkF.A0V(this);
    public final C0K4 A07 = C29682Dwb.A00(C0RG.A0C, this, 9);
    public final C0K4 A08 = AbstractC22352AkD.A0C(C29682Dwb.A01(this, 10), C29682Dwb.A01(this, 11), C29692Dwl.A00(this, null, 8), AbstractC22355AkG.A10());
    public final C273418w A05 = AbstractC22354AkF.A0R();
    public final C45441zC A06 = new C45441zC(C18O.A0Z());
    public final C273418w A03 = AbstractC22354AkF.A0G();

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-626379706);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        LithoView lithoViewA0F = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        this.A00 = lithoViewA0F;
        frameLayoutA08.addView(lithoViewA0F);
        C0DX.A08(1710091632, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1459304437);
        Integer num = C0RG.A0C;
        C24750yX.A0G(num, 0);
        AbstractC26261CaW.A00(num, 400885141);
        this.A00 = null;
        super.onDestroyView();
        C0DX.A08(1612388501, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        View currentFocus;
        int iA02 = C0DX.A02(1553066646);
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null && (currentFocus = activity.getCurrentFocus()) != null) {
            AbstractC22363AkO.A10(currentFocus);
            currentFocus.clearFocus();
        }
        C0DX.A08(197413442, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:93:0x0134  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        BTM btm;
        Object value;
        C22456Alw c22456Alw;
        BTM btm2;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        AbstractC22363AkO.A11(view);
        this.A02 = AbstractC44921yC.A00(view);
        Context contextRequireContext = requireContext();
        C0K4 c0k4 = this.A07;
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
        C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
        InterfaceC875145m interfaceC875145m = this.A02;
        if (interfaceC875145m == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        C0K4 c0k42 = this.A08;
        AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(c0k42);
        this.A01 = new C0C(contextRequireContext, c0x0A09, aiBotCreationViewModelA0Z != null ? aiBotCreationViewModelA0Z.A01 : null, fbUserSessionA0C, interfaceC875145m, EnumC25885CIf.A02, aiBotCreationViewModelA0Z, "UgcEnhancedCreationPersonalityFragment.listener_key", __redex_internal_original_name);
        c0k4.getValue();
        C27855DAk.A00(400885141);
        AiBotCreationViewModel aiBotCreationViewModelA0Z2 = AbstractC22353AkE.A0Z(c0k42);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        String string = requireArguments().getString("UgcEnhancedCreationPersonalityFragment.description");
        if (string == null) {
            throw AnonymousClass001.A0O();
        }
        C0WC c0wc = aiBotCreationViewModelA0Z2.A0G;
        C22456Alw c22456AlwA0Y = AbstractC22353AkE.A0Y(c0wc);
        String str = null;
        if (c22456AlwA0Y == null || c22456AlwA0Y.A0G == null || !C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(aiBotCreationViewModelA0Z2.A03), aiBotCreationViewModelA0Z2.A02), 72341650291695002L)) {
            aiBotCreationViewModelA0Z2.A0i = true;
            AbstractC42681u7.A02(null, null, new C29050DmC(viewLifecycleOwner, aiBotCreationViewModelA0Z2, string, (InterfaceC09350Kg) null), ViewModelKt.getViewModelScope(aiBotCreationViewModelA0Z2), 3);
        } else {
            C22456Alw c22456AlwA0Y2 = AbstractC22353AkE.A0Y(c0wc);
            if (c22456AlwA0Y2 != null && (btm2 = c22456AlwA0Y2.A06) != null) {
                str = btm2.A03;
            }
            if (!(!C24750yX.areEqual(str, string))) {
                aiBotCreationViewModelA0Z2.A0K(viewLifecycleOwner);
            }
        }
        C0WC c0wc2 = aiBotCreationViewModelA0Z2.A0G;
        C22456Alw c22456AlwA0Y3 = AbstractC22353AkE.A0Y(c0wc2);
        if (c22456AlwA0Y3 != null && (btm = c22456AlwA0Y3.A06) != null) {
            BTM btm3 = new BTM(btm.A00, btm.A01, btm.A02, string, 0);
            do {
                value = c0wc2.getValue();
                c22456Alw = (C22456Alw) value;
            } while (!c0wc2.AH4(value, c22456Alw != null ? C22456Alw.A00(null, null, null, null, btm3, null, c22456Alw, null, null, null, null, null, null, null, null, null, null, -33, 1, false, false, false, false, false, false, false) : null));
        }
        C23896BPy c23896BPy = AbstractC22353AkE.A0Z(c0k42).A07;
        if (c23896BPy == null) {
            throw AnonymousClass001.A0O();
        }
        AbstractC42681u7.A02(null, null, new C29013Dl9(this, null, AbstractC27814D5p.A00(c23896BPy, EnumC25960CLg.A06), AnonymousClass001.A01(AbstractC22353AkE.A0Z(c0k42).A0Y.getValue()), 8), AbstractC22355AkG.A0E(this), 3);
        C22672ApY.A03(this, AbstractC22355AkG.A0E(this), 45);
        DA3 da3A0X = AbstractC22358AkJ.A0X(this.A05);
        c0k4.getValue();
        C2ON c2onA01 = AiBotCreationViewModel.A01(c0k42);
        String strA08 = AiBotCreationViewModel.A08(c0k42);
        String strA07 = AiBotCreationViewModel.A07(c0k42);
        C24750yX.A0G(strA07, 3);
        C62112rg c62112rgA02 = DA3.A02(da3A0X);
        if (c62112rgA02.isSampled()) {
            AbstractC22363AkO.A17(c2onA01, c62112rgA02, strA07, "enhanced_creation_personality_screen_shown", strA08);
        }
    }
}
