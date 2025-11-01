package p000X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.aibot.botpicker.ugcbot.creation.viewmodels.AiBotCreationViewModel;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.prefs.shared.FbSharedPreferences;
import com.facebook.proxygen.TraceFieldType;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes6.dex */
public final class C75 extends AbstractC25831CFz implements InterfaceC36323HNy {
    public static final C27384Cu1 A0A = new C27384Cu1();
    public static final String __redex_internal_original_name = "UGCInsightsFragment";
    public InterfaceC875145m A00;
    public AbstractC27651CzM A01;
    public boolean A02;
    public InterfaceC30151EAl A03;
    public final C273418w A04 = AbstractC22354AkF.A0G();
    public final C273418w A05 = C18N.A0L();
    public final C0K4 A07 = C29684Dwd.A00(C0RG.A0C, this, 48);
    public final C0K4 A08 = AbstractC22352AkD.A0C(C29684Dwd.A01(this, 49), C29683Dwc.A01(this, 1), C29676DwV.A00(this, null, 0), AbstractC93734aB.A1G(C23108AxF.class));
    public final C0K4 A09 = AbstractC22352AkD.A0C(C29683Dwc.A01(this, 0), C29683Dwc.A01(this, 2), C29676DwV.A00(this, null, 1), AbstractC22355AkG.A10());
    public final C273418w A06 = C273318u.A00(82351);

    public final ThreadKey A1e() {
        Bundle bundle = this.mArguments;
        return (ThreadKey) AbstractC22359AkK.A0x(bundle != null ? bundle.getParcelable("UGCInsightsFragment.thread_key") : null);
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A03 = interfaceC30151EAl;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Activity activity;
        Window window;
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, -1008526563);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        Context context = getContext();
        if (context != null && (context instanceof Activity) && (activity = (Activity) context) != null && (window = activity.getWindow()) != null) {
            MigColorScheme migColorSchemeA0Y = AbstractC93754aD.A0Y(context);
            C271918d c271918dA00 = C271918d.A00(49152);
            C272118f.A01(68296);
            AbstractC22364AkP.A0i(context, window, c271918dA00, migColorSchemeA0Y, this.A07);
        }
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(-1410532491, iA05);
        return lithoViewA08;
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public void onDestroy() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int iA02 = C0DX.A02(-1130366061);
        super.onDestroy();
        AbstractC22356AkH.A1U(((C23108AxF) this.A08.getValue()).A08, EnumC25998CMs.A04);
        C0DX.A08(-700461903, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(-775538059);
        super.onStart();
        InterfaceC30151EAl interfaceC30151EAl = this.A03;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.Cr9(2132034305);
        }
        C0DX.A08(357327292, iA02);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0072  */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onViewCreated(View view, Bundle bundle) {
        boolean z;
        String string;
        String string2;
        String string3;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = AbstractC44921yC.A00(view);
        Context contextRequireContext = requireContext();
        C0K4 c0k4 = this.A07;
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
        C0X0 c0x0A09 = AbstractC22352AkD.A09(this);
        InterfaceC875145m interfaceC875145m = this.A00;
        if (interfaceC875145m == null) {
            AbstractC22352AkD.A16();
            throw C0RU.createAndThrow();
        }
        AiBotCreationViewModel aiBotCreationViewModelA0Z = AbstractC22353AkE.A0Z(this.A09);
        EnumC25885CIf enumC25885CIf = EnumC25885CIf.A02;
        C2ON c2on = C2ON.A06;
        this.A01 = new C0C(contextRequireContext, c0x0A09, c2on, fbUserSessionA0C, interfaceC875145m, enumC25885CIf, aiBotCreationViewModelA0Z, "UGCInsightsFragment.view_listener_key", __redex_internal_original_name);
        A1d();
        C0M4 c0m4 = this.A05.A00;
        boolean zAc7 = C18N.A0R(c0m4).Ac7(C1DM.A54, false);
        C0M4 c0m42 = this.A04.A00;
        if (C18N.A1X(AbstractC22359AkK.A0k(AbstractC22355AkG.A0R(c0m42), c0k4.getValue()), 72340890083006594L)) {
            z = zAc7 ? false : true;
        }
        C0K4 c0k42 = this.A08;
        AbstractC22355AkG.A1W(((C23108AxF) c0k42.getValue()).A07, z);
        if (z) {
            C56332fO c56332fOA01 = D9Z.A01(this.A06);
            if (C0JZ.A00(c56332fOA01)) {
                AbstractC22359AkK.A1E(c2on, c56332fOA01, "insights_update_audience_button_shown");
                c56332fOA01.Beo();
            }
            FbSharedPreferences fbSharedPreferencesA0R = C18N.A0R(c0m4);
            C28051Cd c28051Cd = C1DM.A0E;
            int iAtr = fbSharedPreferencesA0R.Atr(c28051Cd, 0);
            C18O.A1H(C18P.A0U(c0m4), c28051Cd, iAtr);
            long j = iAtr;
            c0m42.get();
            if (j >= C18N.A0B(AbstractC93734aB.A0o(c0k4.getValue(), 0), 72622365059843100L)) {
                this.A02 = true;
            }
        }
        Bundle bundle2 = this.mArguments;
        if (bundle2 != null && (string2 = bundle2.getString("UGCInsightsFragment.persona_id")) != null) {
            C23108AxF c23108AxF = (C23108AxF) c0k42.getValue();
            Bundle bundle3 = this.mArguments;
            if (bundle3 == null || (string3 = bundle3.getString("UGCInsightsFragment.bot_name")) == null) {
                string3 = "";
            }
            InterfaceC09350Kg interfaceC09350KgA0z = AbstractC22355AkG.A0z(c23108AxF.A09, new BTS(new BSX(string3, string2), C17700kr.A00));
            C23108AxF.A02(c23108AxF);
            ViewModel viewModelA0J = AbstractC22353AkE.A0J(c0k42);
            AbstractC42681u7.A02(null, AbstractC22353AkE.A14(), new C22550AnU(viewModelA0J, string2, interfaceC09350KgA0z, 14), ViewModelKt.getViewModelScope(viewModelA0J), 2);
        }
        D9Z d9z = (D9Z) C273418w.A0D(this.A06);
        c0k4.getValue();
        Bundle bundle4 = this.mArguments;
        long j2 = (bundle4 == null || (string = bundle4.getString("UGCInsightsFragment.persona_id")) == null) ? 0L : Long.parseLong(string);
        String strA02 = ((EnumC25998CMs) C23108AxF.A01(c0k42)).A02();
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(d9z.A00), "gen_ai_studio_msgr_creation_client_event");
        if (c62112rgA0A.isSampled()) {
            AbstractC22361AkM.A1A(c62112rgA0A, "insights_screen_shown", j2);
            AbstractC22363AkO.A1G(c62112rgA0A, TraceFieldType.Duration, strA02);
        }
    }
}
