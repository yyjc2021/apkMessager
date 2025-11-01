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
public final class B3i extends C62082rd {
    public static final String __redex_internal_original_name = "CampusCommunityEmailVerificationFragment";
    public FbUserSession A00;
    public InterfaceC875145m A01;
    public String A02;
    public final C0K4 A03 = AnonymousClass016.A00(C0RG.A0C, C29673DwS.A00(this, 29));

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A00 = C18P.A0L(this);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-988369816);
        View viewA0A = AbstractC22364AkP.A0A(layoutInflater, viewGroup);
        C0DX.A08(694228294, iA02);
        return viewA0A;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A01 = AbstractC44921yC.A00(view);
        LithoView lithoViewA0D = AbstractC22362AkN.A0D(this.A03);
        MigColorScheme migColorSchemeA0V = AbstractC22361AkM.A0V(this);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        C28261DSh c28261DShA00 = C28261DSh.A00(this, 47);
        DSI dsiA01 = DSI.A01(this, 31);
        C26783CjU c26783CjU = new C26783CjU(this);
        C24750yX.A0G(migColorSchemeA0V, 2);
        C24479BgS c24479BgS = new C24479BgS();
        c24479BgS.A00 = fbUserSession;
        c24479BgS.A03 = migColorSchemeA0V;
        c24479BgS.A04 = c28261DShA00;
        c24479BgS.A02 = dsiA01;
        c24479BgS.A01 = c26783CjU;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoViewA0D.A10(c24479BgS);
    }
}
