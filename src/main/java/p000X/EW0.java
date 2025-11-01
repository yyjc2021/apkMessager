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
public final class EW0 extends C62082rd implements C4AH {
    public static final String __redex_internal_original_name = "TrendingChannelsSeeMoreFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public LithoView A02;
    public final C0K4 A04 = AnonymousClass016.A01(new C22450Alq(this, 32));
    public final C0K4 A05 = AnonymousClass016.A01(HJ6.A00);
    public final MutableLiveData A03 = AbstractC22352AkD.A0A();
    public final C0K4 A06 = AnonymousClass016.A01(new C22450Alq(this, 34));
    public final C0K4 A07 = AnonymousClass016.A01(new C22450Alq(this, 35));

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1F() {
        super.A1F();
        C0K4 c0k4 = this.A07;
        ((EE3) c0k4.getValue()).A00 = null;
        EE3 ee3 = (EE3) c0k4.getValue();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        ee3.A01(fbUserSession);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
        C0K4 c0k4 = this.A07;
        ((EE3) c0k4.getValue()).A00 = new C34993Gil(this, 0);
        EE3 ee3 = (EE3) c0k4.getValue();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            int i = 1 - C0RG.A01.intValue() != 0 ? 3 : 1;
            int iA08 = C18N.A08(C1CO.A08(), 36600744929400360L);
            if (this.A00 != null) {
                ee3.A02(fbUserSession, i, iA08, C18N.A08(C1CO.A08(), 36600744930055722L), false, true, false);
                return;
            }
        }
        C24750yX.A0O("fbUserSession");
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        InterfaceC875145m interfaceC875145m = this.A01;
        if (interfaceC875145m == null) {
            return true;
        }
        interfaceC875145m.Coh(__redex_internal_original_name);
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1085294097);
        Context contextRequireContext = requireContext();
        MigColorScheme migColorScheme = (MigColorScheme) this.A04.getValue();
        MutableLiveData mutableLiveData = this.A03;
        C34990Gii c34990Gii = (C34990Gii) this.A06.getValue();
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C22450Alq c22450Alq = new C22450Alq(this, 33);
        C18Q.A0W(migColorScheme, mutableLiveData, c34990Gii);
        C31910Evc c31910Evc = new C31910Evc();
        c31910Evc.A03 = migColorScheme;
        c31910Evc.A00 = mutableLiveData;
        c31910Evc.A02 = c34990Gii;
        c31910Evc.A01 = fbUserSession;
        c31910Evc.A04 = c22450Alq;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        LithoView lithoViewA00 = LithoView.A00(contextRequireContext, this, c31910Evc, new C1071551n(this));
        AbstractC22359AkK.A19(lithoViewA00);
        this.A02 = lithoViewA00;
        C0DX.A08(-1311844501, iA02);
        return lithoViewA00;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
    }
}
