package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.montage.composer.CanvasOverlayCropViewFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbLinearLayout;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4F extends C62082rd {
    public static final String __redex_internal_original_name = "SelectProfilePictureFragment";
    public ViewGroup A00;
    public FbUserSession A01;
    public C93814aK A02;
    public C27684Czt A03;
    public CET A04;
    public CanvasOverlayCropViewFragment A05;
    public LithoView A06;
    public MigColorScheme A07;
    public FbLinearLayout A08;
    public final C0K4 A0A = C22396Akw.A00(this, 42);
    public final DOP A09 = new DOP(this);

    /* JADX WARN: Removed duplicated region for block: B:18:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(B4F b4f, boolean z) {
        boolean zBooleanValue;
        LithoView lithoView = b4f.A06;
        if (lithoView != null) {
            String strA0x = AbstractC22354AkF.A0x(b4f, z ? 2132019728 : 2132018541);
            CET cet = b4f.A04;
            if (cet != null) {
                AbstractC165637oT.A12(cet.getContext());
                Boolean boolA00 = cet.A03.A00();
                zBooleanValue = boolA00 != null ? boolA00.booleanValue() : false;
            }
            C93934aX c93934aXA05 = C93914aV.A05(lithoView.A0A);
            c93934aXA05.A2S(2132033877);
            int i = AbstractC93944aY.A00;
            LightColorScheme.A00();
            MigColorScheme migColorScheme = b4f.A07;
            if (migColorScheme != null) {
                c93934aXA05.A2W(new C93954aZ(null, new DS2(1, b4f, z), migColorScheme, strA0x, null, strA0x, null, zBooleanValue));
                c93934aXA05.A2P();
                C28261DSh.A03(c93934aXA05, b4f, 39);
                c93934aXA05.A2a(false);
                MigColorScheme migColorScheme2 = b4f.A07;
                if (migColorScheme2 != null) {
                    c93934aXA05.A2T(migColorScheme2);
                    AbstractC22355AkG.A1M(lithoView, c93934aXA05);
                    return;
                }
            }
            C24750yX.A0O("migColorScheme");
            throw C0RU.createAndThrow();
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A01 = C18P.A0L(this);
        Context contextRequireContext = requireContext();
        this.A07 = AbstractC93754aD.A0Y(contextRequireContext);
        this.A03 = (C27684Czt) AbstractC272018e.A05(82688);
        this.A02 = AbstractC22359AkK.A0K().A00(contextRequireContext);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(1152299264);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0704, false);
        C0DX.A08(996732296, iA02);
        return viewA0F;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(746832776);
        super.onDestroy();
        C273418w.A0C(((C27742D2d) this.A0A.getValue()).A00).markerEnd(744822533, (short) 4);
        C0DX.A08(-745477883, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = (ViewGroup) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0591);
        this.A06 = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b0c9f);
        this.A08 = (FbLinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0923);
        ViewGroup viewGroup = this.A00;
        if (viewGroup != null) {
            MigColorScheme migColorScheme = this.A07;
            if (migColorScheme == null) {
                C24750yX.A0O("migColorScheme");
                throw C0RU.createAndThrow();
            }
            C18P.A11(viewGroup, migColorScheme);
        }
        Context contextRequireContext = requireContext();
        CET cet = new CET(contextRequireContext, null, 0);
        C6HV c6hv = C6HV.A1A;
        cet.A01 = C273318u.A00(82689);
        DKU dku = new DKU(cet);
        cet.A02 = dku;
        cet.A04 = new FbFrameLayout(cet.getContext());
        C273418w c273418wA01 = C273318u.A01(contextRequireContext, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(c273418wA01);
        cet.A00 = fbUserSessionA04;
        C273418w.A0G(cet.A01);
        FbFrameLayout fbFrameLayout = cet.A04;
        C24750yX.A0G(fbUserSessionA04, 1);
        C26199CYf c26199CYf = new C26199CYf();
        c26199CYf.A02 = fbUserSessionA04;
        c26199CYf.A00 = contextRequireContext;
        c26199CYf.A01 = this;
        c26199CYf.A08 = fbFrameLayout;
        c26199CYf.A07 = c6hv;
        c26199CYf.A05 = dku;
        c26199CYf.A04 = C273318u.A01(contextRequireContext, 49243);
        c26199CYf.A03 = C273318u.A01(contextRequireContext, 546);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        cet.A03 = c26199CYf;
        cet.setOrientation(1);
        cet.addView(cet.A04, -1, -1);
        c26199CYf.A08.setVisibility(0);
        c26199CYf.A01(C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(contextRequireContext, 65552)));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = cet;
        cet.A08 = C22557Anc.A01(this, 5);
        cet.A07 = new C22396Akw(this, 39);
        cet.A06 = new C22396Akw(this, 40);
        cet.A05 = new C22396Akw(this, 41);
        AbstractC22355AkG.A15(cet, -1);
        FbLinearLayout fbLinearLayout = this.A08;
        if (fbLinearLayout != null) {
            fbLinearLayout.addView(this.A04);
        }
        A01(this, false);
    }
}
