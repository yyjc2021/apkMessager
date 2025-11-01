package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B3g extends C62082rd {
    public static final String __redex_internal_original_name = "CampusCommunitySecurityCodeFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public final C0K4 A02 = AnonymousClass016.A00(C0RG.A0C, C29673DwS.A00(this, 31));

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1006610125);
        View viewA0A = AbstractC22364AkP.A0A(layoutInflater, viewGroup);
        C0DX.A08(1000852881, iA02);
        return viewA0A;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String str;
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
        String string = requireArguments().getString("email");
        if (string == null) {
            string = "";
        }
        LithoView lithoViewA0D = AbstractC22362AkN.A0D(this.A02);
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            str = "fbUserSession";
        } else {
            InterfaceC875145m interfaceC875145m = this.A01;
            if (interfaceC875145m != null) {
                C28261DSh c28261DShA00 = C28261DSh.A00(this, 49);
                C24750yX.A0G(migColorSchemeA0V, 1);
                C24480BgT c24480BgT = new C24480BgT();
                c24480BgT.A02 = migColorSchemeA0V;
                c24480BgT.A04 = string;
                c24480BgT.A00 = fbUserSession;
                c24480BgT.A01 = interfaceC875145m;
                c24480BgT.A03 = c28261DShA00;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                lithoViewA0D.A11(c24480BgT);
                return;
            }
            str = "contentViewManager";
        }
        C24750yX.A0O(str);
        throw C0RU.createAndThrow();
    }
}
