package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* renamed from: X.B5d, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23357B5d extends C62082rd implements C0LR, InterfaceC36323HNy {
    public static final C26266Cab A0D = new C26266Cab();
    public static final String __redex_internal_original_name = "UGCRemixFragment";
    public InterfaceC875145m A00;
    public C34820Gfu A01;
    public AbstractC27651CzM A02;
    public AbstractC26190CXq A03;
    public LithoView A04;
    public InterfaceC30151EAl A05;
    public final C273418w A07 = AbstractC22354AkF.A0V(this);
    public final C0K4 A0B = C29683Dwc.A00(C0RG.A0C, this, 36);
    public final C45441zC A08 = new C45441zC(C18O.A0Z());
    public final C273418w A06 = AbstractC22354AkF.A0G();
    public final C0K4 A0C = AbstractC22352AkD.A0C(C29683Dwc.A01(this, 37), C29683Dwc.A01(this, 39), C29676DwV.A00(this, null, 11), AbstractC93734aB.A1G(C23086Awr.class));
    public final C0K4 A0A = AbstractC22352AkD.A0C(C29683Dwc.A01(this, 38), C29683Dwc.A01(this, 35), C29676DwV.A00(this, null, 12), AbstractC22355AkG.A10());
    public final D8F A09 = (D8F) AbstractC272018e.A05(82352);

    public static final C2ON A01(C23357B5d c23357B5d) {
        String string;
        Bundle bundle = c23357B5d.mArguments;
        if (bundle == null || (string = bundle.getString("arg_entry_point")) == null) {
            return null;
        }
        return C2ON.valueOf(string);
    }

    public final String A1X() {
        Bundle bundle = this.mArguments;
        if (bundle != null) {
            return bundle.getString("UGCRemixFragment.persona_id");
        }
        return null;
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A05 = interfaceC30151EAl;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Activity activity;
        Window window;
        int iA02 = C0DX.A02(756573033);
        Context contextRequireContext = requireContext();
        FrameLayout frameLayoutA08 = AbstractC22352AkD.A08(contextRequireContext);
        this.A04 = AbstractC22361AkM.A0F(contextRequireContext, frameLayoutA08);
        Context context = getContext();
        if (context != null && (context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null) {
            MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
            C271918d c271918dA00 = C271918d.A00(49152);
            C272118f.A01(68296);
            AbstractC22364AkP.A0i(context, window, c271918dA00, migColorSchemeA0Y, this.A0B);
        }
        frameLayoutA08.addView(this.A04);
        C0DX.A08(-1188129601, iA02);
        return frameLayoutA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-188533322);
        super.onDestroyView();
        C34820Gfu c34820Gfu = this.A01;
        if (c34820Gfu != null) {
            c34820Gfu.DDQ();
        }
        this.A04 = null;
        C0DX.A08(-630409723, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Object value;
        C23957BSu c23957BSu;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = AbstractC44921yC.A00(view);
        C0K4 c0k4 = this.A0C;
        C23086Awr c23086Awr = (C23086Awr) c0k4.getValue();
        C0K4 c0k42 = this.A0A;
        AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(c0k42);
        C0M4 c0m4 = this.A06.A00;
        C34781ei c34781eiA0R = AbstractC22355AkG.A0R(c0m4);
        C24750yX.A0G(c34781eiA0R, 3);
        C0H c0h = new C0H();
        ((AbstractC26190CXq) c0h).A00 = __redex_internal_original_name;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c0h.A01 = c23086Awr;
        c0h.A00 = aiBotCreationViewModelA0Z;
        c0h.A02 = c34781eiA0R;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A03 = c0h;
        Context contextRequireContext = requireContext();
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(this.A0B);
        C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
        InterfaceC875145m interfaceC875145m = this.A00;
        if (interfaceC875145m == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        AiBotCreationViewModel aiBotCreationViewModelA0Z2 = AbstractC22353AkE.A0Z(c0k42);
        this.A02 = new C0C(contextRequireContext, c0x0A09, A01(this), fbUserSessionA0C, interfaceC875145m, EnumC25885CIf.A02, aiBotCreationViewModelA0Z2, "UGCRemixFragment.listener_key", __redex_internal_original_name);
        String strA1X = A1X();
        if (strA1X != null) {
            C23086Awr c23086Awr2 = (C23086Awr) c0k4.getValue();
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            C0WC c0wc = c23086Awr2.A03;
            do {
                value = c0wc.getValue();
                c23957BSu = (C23957BSu) value;
            } while (!c0wc.AH4(value, new C23957BSu(c23957BSu.A02, c23957BSu.A01, c23957BSu.A03, 1, c23957BSu.A00, true, c23957BSu.A04)));
            AbstractC42681u7.A02(null, null, C29053DmF.A01(c23086Awr2, viewLifecycleOwner, strA1X, null, 9), ViewModelKt.getViewModelScope(c23086Awr2), 3);
        }
        String strA1X2 = A1X();
        if (strA1X2 != null) {
            ((C23086Awr) c0k4.getValue()).A00(getViewLifecycleOwner(), AbstractC22355AkG.A0R(c0m4), strA1X2, true);
        }
        LithoView lithoView = this.A04;
        AbstractC42681u7.A02(null, null, new C22434AlY(lithoView, this, null, 11), AbstractC22355AkG.A0E(this), 3);
        AbstractC42681u7.A02(null, null, new C22436Ala(this, null, 4), AbstractC22355AkG.A0E(this), 3);
        AbstractC42681u7.A02(null, null, new C22434AlY(lithoView, this, null, 14), AbstractC22355AkG.A0E(this), 3);
        AbstractC42681u7.A02(null, null, new C22434AlY(lithoView, this, null, 16), AbstractC22355AkG.A0E(this), 3);
        D8F d8f = this.A09;
        long jA0A = AbstractC22360AkL.A0A(A1X());
        C2ON c2onA01 = A01(this);
        C56332fO c56332fOA01 = D8F.A01(d8f);
        if (C0JZ.A00(c56332fOA01)) {
            AbstractC22352AkD.A1B(c56332fOA01, "remix_creation_screen_shown");
            AbstractC22361AkM.A14(c2onA01, c56332fOA01, Long.valueOf(jA0A));
        }
    }
}
