package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class C73 extends AbstractC25831CFz implements InterfaceC36323HNy {
    public static final String __redex_internal_original_name = "AiVoiceSettingsFragment";
    public InterfaceC30151EAl A00;
    public InterfaceC30127E9n A01;
    public MigColorScheme A02;
    public Integer A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C273418w A06;
    public final C273418w A07;
    public final C0K4 A08;

    public C73() {
        C0K4 c0k4A00 = C22392Aks.A00(C0RG.A0C, this, 35);
        this.A08 = c0k4A00;
        this.A07 = AbstractC22358AkJ.A0R(c0k4A00, 82584);
        this.A06 = C273518x.A00(67782);
        this.A05 = AbstractC22354AkF.A0H();
        this.A04 = AbstractC22354AkF.A0Q();
    }

    public static final void A01(LithoView lithoView, C73 c73) {
        BQM bqm = (BQM) ((C26198CYe) C273418w.A0D(c73.A07)).A08.getValue();
        C0M4 c0m4 = c73.A05.A00;
        C45401z8 c45401z8 = (C45401z8) c0m4.get();
        C0K4 c0k4 = c73.A08;
        boolean zA0O = c45401z8.A0O(AbstractC165607oQ.A0C(c0k4));
        C45401z8 c45401z82 = (C45401z8) c0m4.get();
        c0k4.getValue();
        boolean zA1W = C18N.A1W(C45401z8.A03(c45401z82), C45401z8.A05(c45401z82).A00("meta_ai_background_voice_enabled"));
        FbUserSession fbUserSessionA0C = AbstractC165607oQ.A0C(c0k4);
        MigColorScheme migColorSchemeA1a = c73.A1a();
        C0M4 c0m4A0I = AbstractC165607oQ.A0I(c73.A06);
        boolean zA03 = C40501pk.A03(AbstractC165607oQ.A0C(c0k4));
        boolean z = !zA0O;
        C22431AlV c22431AlV = new C22431AlV(7, lithoView, c73, zA0O);
        C22392Aks c22392Aks = new C22392Aks(c73, 36);
        c0m4A0I.get();
        boolean zA02 = C40501pk.A02(AbstractC165607oQ.A0C(c0k4));
        C22431AlV c22431AlV2 = new C22431AlV(8, lithoView, c73, zA1W);
        C22615AoZ c22615AoZA0w = AbstractC22352AkD.A0w(c73, 73);
        C18P.A1I(fbUserSessionA0C, migColorSchemeA1a);
        C24804Blh c24804Blh = new C24804Blh();
        c24804Blh.A00 = fbUserSessionA0C;
        c24804Blh.A02 = migColorSchemeA1a;
        c24804Blh.A01 = bqm;
        c24804Blh.A0A = zA03;
        c24804Blh.A08 = z;
        c24804Blh.A04 = c22431AlV;
        c24804Blh.A05 = c22392Aks;
        c24804Blh.A09 = zA02;
        c24804Blh.A07 = zA1W;
        c24804Blh.A03 = c22431AlV2;
        c24804Blh.A06 = c22615AoZA0w;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        lithoView.A10(c24804Blh);
    }

    @Override // p000X.InterfaceC36323HNy
    public void Cvx(InterfaceC30151EAl interfaceC30151EAl) {
        this.A00 = interfaceC30151EAl;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        C24750yX.A0G(context, 0);
        super.onAttach(context);
        A1d();
    }

    @Override // p000X.LT4, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA05 = AbstractC22358AkJ.A05(layoutInflater, 966504050);
        super.onCreateView(layoutInflater, viewGroup, bundle);
        LithoView lithoViewA08 = AbstractC25831CFz.A08(layoutInflater, viewGroup, this);
        C0DX.A08(-795251320, iA05);
        return lithoViewA08;
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        int iA02 = C0DX.A02(1145761388);
        super.onStart();
        InterfaceC30151EAl interfaceC30151EAl = this.A00;
        if (interfaceC30151EAl != null) {
            interfaceC30151EAl.Cr9(2132034499);
        }
        C0DX.A08(-739773188, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        ((C26198CYe) C273418w.A0D(this.A07)).A01(requireContext(), AbstractC22355AkG.A0E(this));
        C22429AlT.A0D(this, AbstractC22355AkG.A0E(this), 20);
    }
}
