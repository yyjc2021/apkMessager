package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import java.util.List;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EVh extends C62082rd {
    public static final String __redex_internal_original_name = "HiddenContactListSearchFragment";
    public FbUserSession A00;
    public FvE A01;
    public List A02;
    public boolean A03;
    public InterfaceC875145m A04;
    public LithoView A05;
    public final C273418w A08;
    public final C35380Gr1 A0G;
    public final C273418w A07 = AbstractC22354AkF.A0V(this);
    public final C273418w A09 = C273318u.A00(99257);
    public final C273418w A0B = C27791Ba.A01(this, 131209);
    public final C273418w A0D = C273318u.A00(99255);
    public final C273418w A0E = C273318u.A00(98585);
    public final C273418w A0C = C273318u.A02(this, 99254);
    public final C273418w A0F = C273318u.A00(98582);
    public final C273418w A0A = C273318u.A00(147806);
    public final C35292GpZ A0H = new C35292GpZ(this, 1);
    public final C30471EOy A06 = new C30471EOy(this, 3);

    public EVh() {
        FvG fvG = new FvG(this);
        C35380Gr1 c35380Gr1 = new C35380Gr1();
        c35380Gr1.A00 = new DQC(fvG);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0G = c35380Gr1;
        this.A08 = AbstractC22354AkF.A0C();
        this.A02 = C17700kr.A00;
        this.A03 = true;
    }

    public static final void A01(EVh eVh) {
        InterfaceC875145m interfaceC875145m = eVh.A04;
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return;
            }
            InterfaceC875145m interfaceC875145m2 = eVh.A04;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh(__redex_internal_original_name);
                return;
            }
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
    }

    public static final void A02(EVh eVh) {
        InputMethodManager inputMethodManager = (InputMethodManager) C273418w.A0D(eVh.A0B);
        LithoView lithoView = eVh.A05;
        if (lithoView == null) {
            C24750yX.A0O("lithoView");
            throw C0RU.createAndThrow();
        }
        AbstractC22359AkK.A1A(lithoView, inputMethodManager);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1903550323);
        this.A05 = ECI.A0J(this);
        C27537Cwt c27537Cwt = (C27537Cwt) C273418w.A0D(this.A09);
        LithoView lithoView = this.A05;
        if (lithoView != null) {
            MigColorScheme migColorSchemeA0o = AbstractC165627oS.A0o(this.A07);
            GwU gwUA00 = GwU.A00(this, 13);
            C35292GpZ c35292GpZ = this.A0H;
            C18P.A1J(migColorSchemeA0o, c35292GpZ);
            c27537Cwt.A00 = lithoView;
            c27537Cwt.A02 = migColorSchemeA0o;
            c27537Cwt.A03 = gwUA00;
            c27537Cwt.A01 = c35292GpZ;
            LithoView lithoView2 = this.A05;
            if (lithoView2 != null) {
                C0DX.A08(-1945340950, iA02);
                return lithoView2;
            }
        }
        C24750yX.A0O("lithoView");
        throw C0RU.createAndThrow();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        int iA02 = C0DX.A02(1651564044);
        super.onPause();
        A02(this);
        C0DX.A08(1286003796, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A04 = AbstractC44921yC.A00(view);
        C27537Cwt c27537Cwt = (C27537Cwt) C273418w.A0D(this.A09);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        c27537Cwt.A00(this.A06, fbUserSession, null, true);
        F3M f3m = new F3M(this, 1);
        C273418w.A0G(this.A0E);
        Context contextRequireContext = requireContext();
        C0M4 c0m4 = this.A08.A00;
        FbUserSession fbUserSessionA02 = ((C19p) c0m4.get()).A02();
        C35380Gr1 c35380Gr1 = this.A0G;
        EMP empA00 = C34265GFj.A00(contextRequireContext, fbUserSessionA02, null, null, new C35236Gnv(0), null, null, c35380Gr1, null);
        C273418w.A0G(this.A0D);
        List listA07 = C24750yX.A07(f3m);
        Context contextRequireContext2 = requireContext();
        FbUserSession fbUserSessionA022 = ((C19p) c0m4.get()).A02();
        C24750yX.A0G(fbUserSessionA022, 3);
        AbstractC272018e.A05(164215);
        C2B8 c2b8 = C2B8.A0D;
        C30242EEp c30242EEpA00 = C34266GFl.A00(contextRequireContext2, fbUserSessionA022, c2b8);
        C35332GqE c35332GqE = new C35332GqE();
        c35332GqE.A00 = fbUserSessionA022;
        c35332GqE.A01 = new C30424EMn(c35332GqE, 2);
        c35332GqE.A02 = new EEX(c35332GqE, 7);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        GLC glcA00 = GLC.A00(empA00, listA07, "hidden_contacts_search_null_state");
        glcA00.A08.add((Object) c35332GqE);
        glcA00.A02(C24750yX.A07(c30242EEpA00));
        AbstractC272018e.A05(99232);
        C34259GFd.A00(contextRequireContext2, fbUserSessionA022, glcA00).A0E(new C34222GDf(null, null, null, 0, 40, false, false));
        C273418w.A0G(this.A0F);
        C35347GqU c35347GqU = new C35347GqU(requireContext(), null, ((C19p) c0m4.get()).A02(), null, FN5.A0P, c2b8, null, c35380Gr1, null, null, null);
        C35309Gpr c35309Gpr = new C35309Gpr(this, 0);
        F3M f3m2 = new F3M(this, 0);
        FZA fza = (FZA) C273418w.A0D(this.A0C);
        List listA072 = C24750yX.A07(f3m2);
        FbUserSession fbUserSessionA023 = ((C19p) c0m4.get()).A02();
        Context contextRequireContext3 = requireContext();
        C24750yX.A0G(fbUserSessionA023, 3);
        ECF.A1Q(fza.A00, 147795);
        C35334GqG c35334GqG = new C35334GqG();
        c35334GqG.A00 = fbUserSessionA023;
        c35334GqG.A05 = ((FbUserSessionImpl) fbUserSessionA023).A00;
        c35334GqG.A01 = new C30424EMn(c35334GqG, 1);
        c35334GqG.A03 = new EEX(c35334GqG, 5);
        c35334GqG.A02 = new C35393GrH(c35334GqG, 1);
        c35334GqG.A04 = new EEX(c35334GqG, 6);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ImmutableMap immutableMapA00 = F3T.A00(fbUserSessionA023, c2b8, ((GCG) C273418w.A0D(fza.A01)).A02(fbUserSessionA023, c2b8, false, true), C273418w.A0D(fza.A02));
        C273418w.A0G(fza.A03);
        GLC glcA002 = GLC.A00(c35347GqU, listA072, c2b8._loggingName);
        glcA002.A02(C05A.A04(immutableMapA00).keySet());
        ImmutableList.Builder builder = glcA002.A08;
        builder.add((Object) c35334GqG);
        builder.add((Object) F3L.A01);
        glcA002.A09.add((Object) c35309Gpr);
        this.A01 = new FvE(C34259GFd.A00(contextRequireContext3, fbUserSessionA023, glcA002));
    }
}
