package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class EW1 extends C62082rd implements C4AH {
    public static final String __redex_internal_original_name = "TrendingCommunitiesSeeMoreFragment";
    public FbUserSession A00;
    public LithoView A01;
    public InterfaceC875145m A02;
    public final C0K4 A04 = AnonymousClass016.A01(new C22450Alq(this, 36));
    public final C0K4 A05 = AnonymousClass016.A01(HJ7.A00);
    public final MutableLiveData A03 = AbstractC22352AkD.A0A();
    public final C0K4 A06 = AnonymousClass016.A01(new C22450Alq(this, 38));
    public final C0K4 A07 = AnonymousClass016.A01(new C22450Alq(this, 39));

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1F() {
        super.A1F();
        C0K4 c0k4 = this.A07;
        ((EE2) c0k4.getValue()).A00 = null;
        EE2 ee2 = (EE2) c0k4.getValue();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        ee2.A01(fbUserSession);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        C0K4 c0k4 = this.A07;
        ((EE2) c0k4.getValue()).A00 = new C34994Gim(this);
        EE2 ee2 = (EE2) c0k4.getValue();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C24750yX.A0O("fbUserSession");
            throw C0RU.createAndThrow();
        }
        ee2.A02(fbUserSession, C18N.A0B(C1CO.A08(), 36600744929400360L), false);
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        InterfaceC875145m interfaceC875145m = this.A02;
        if (interfaceC875145m == null) {
            return true;
        }
        interfaceC875145m.Coh(__redex_internal_original_name);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1799460480);
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        Context contextRequireContext = requireContext();
        MigColorScheme migColorScheme = (MigColorScheme) this.A04.getValue();
        MutableLiveData mutableLiveData = this.A03;
        C34992Gik c34992Gik = (C34992Gik) this.A06.getValue();
        C22450Alq c22450Alq = new C22450Alq(this, 37);
        AbstractC22363AkO.A1U(migColorScheme, fbUserSessionA0L, mutableLiveData, c34992Gik);
        C31911Evd c31911Evd = new C31911Evd();
        c31911Evd.A03 = migColorScheme;
        c31911Evd.A01 = fbUserSessionA0L;
        c31911Evd.A00 = mutableLiveData;
        c31911Evd.A02 = c34992Gik;
        c31911Evd.A04 = c22450Alq;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LithoView lithoViewA00 = LithoView.A00(contextRequireContext, this, c31911Evd, new C1071551n(this));
        AbstractC22359AkK.A19(lithoViewA00);
        this.A01 = lithoViewA00;
        C0DX.A08(1734319617, iA02);
        return lithoViewA00;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(846789702);
        super.onDestroyView();
        this.A01 = null;
        C0DX.A08(706423780, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A02 = AbstractC44921yC.A00(view);
    }
}
