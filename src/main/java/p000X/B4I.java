package p000X;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.messaging.communitymessaging.model.Community;
import com.facebook.messaging.montage.composer.CanvasOverlayCropViewFragment;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.resources.p103ui.FbFrameLayout;
import com.facebook.resources.p103ui.FbLinearLayout;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B4I extends C62082rd {
    public static final String __redex_internal_original_name = "ChooseProfileFromLibraryFragment";
    public ViewGroup A00;
    public FbUserSession A01;
    public C93814aK A02;
    public C27684Czt A03;
    public CES A04;
    public D4P A05;
    public Community A06;
    public CanvasOverlayCropViewFragment A07;
    public boolean A08;
    public boolean A09;
    public LithoView A0A;
    public MigColorScheme A0B;
    public FbLinearLayout A0C;
    public final C273418w A0D = AbstractC22354AkF.A0N();
    public final DOQ A0E = new DOQ(this);

    public static final void A01(B4I b4i, boolean z) {
        LithoView lithoView = b4i.A0A;
        if (lithoView != null) {
            String strA0x = AbstractC22354AkF.A0x(b4i, z ? 2132019728 : 2132018541);
            C93934aX c93934aXA05 = C93914aV.A05(lithoView.A0A);
            c93934aXA05.A2S(2132033877);
            int i = AbstractC93944aY.A00;
            DBA dba = new DBA(strA0x);
            MigColorScheme migColorScheme = b4i.A0B;
            if (migColorScheme != null) {
                dba.A02 = migColorScheme;
                dba.A03 = strA0x;
                dba.A01 = new DS2(2, b4i, z);
                DBA.A04(c93934aXA05, dba);
                c93934aXA05.A2P();
                C28261DSh.A03(c93934aXA05, b4i, 64);
                c93934aXA05.A2a(false);
                MigColorScheme migColorScheme2 = b4i.A0B;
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
        this.A0B = AbstractC93754aD.A0Y(contextRequireContext);
        this.A03 = (C27684Czt) AbstractC272018e.A05(82688);
        this.A02 = AbstractC22359AkK.A0K().A00(contextRequireContext);
        FbUserSession fbUserSession = this.A01;
        if (fbUserSession == null) {
            C18N.A1A();
            throw C0RU.createAndThrow();
        }
        this.A05 = (D4P) C1C7.A05(fbUserSession, 82695);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-1689588624);
        C24750yX.A0G(layoutInflater, 0);
        View viewA0F = AbstractC22353AkE.A0F(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0704, false);
        C0DX.A08(-397978914, iA02);
        return viewA0F;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(-1892767946);
        super.onDestroy();
        C0DX.A08(-1651132901, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        this.A00 = (ViewGroup) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0591);
        this.A0A = AbstractC22357AkI.A0J(this, R.id._name_removed__res_0x7f0b0c9f);
        this.A0C = (FbLinearLayout) AbstractC22352AkD.A07(this, R.id._name_removed__res_0x7f0b0923);
        ViewGroup viewGroup = this.A00;
        if (viewGroup != null) {
            MigColorScheme migColorScheme = this.A0B;
            if (migColorScheme == null) {
                C24750yX.A0O("migColorScheme");
                throw C0RU.createAndThrow();
            }
            C18P.A11(viewGroup, migColorScheme);
        }
        Context contextRequireContext = requireContext();
        CES ces = new CES(contextRequireContext, null, 0);
        C6HV c6hv = C6HV.A1A;
        ces.A01 = C273318u.A00(82689);
        DKV dkv = new DKV(ces);
        ces.A02 = dkv;
        FbFrameLayout fbFrameLayout = new FbFrameLayout(ces.getContext());
        ces.A04 = fbFrameLayout;
        C273418w c273418wA01 = C273318u.A01(contextRequireContext, 65552);
        FbUserSession fbUserSession = C19p.A07;
        FbUserSession fbUserSessionA04 = C273418w.A04(c273418wA01);
        ces.A00 = fbUserSessionA04;
        AbstractC165617oR.A19(ces.A01, fbUserSessionA04, 1);
        C26199CYf c26199CYf = new C26199CYf();
        c26199CYf.A02 = fbUserSessionA04;
        c26199CYf.A00 = contextRequireContext;
        c26199CYf.A01 = this;
        c26199CYf.A08 = fbFrameLayout;
        c26199CYf.A07 = c6hv;
        c26199CYf.A05 = dkv;
        c26199CYf.A04 = C273318u.A01(contextRequireContext, 49243);
        c26199CYf.A03 = C273318u.A01(contextRequireContext, 546);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        ces.A03 = c26199CYf;
        ces.setOrientation(1);
        ces.addView(fbFrameLayout, -1, -1);
        c26199CYf.A08.setVisibility(0);
        c26199CYf.A01(C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(contextRequireContext, 65552)));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A04 = ces;
        ces.A07 = C29968E3j.A00(this, 10);
        ces.A06 = C29673DwS.A00(this, 45);
        ces.A05 = C29673DwS.A00(this, 46);
        AbstractC22355AkG.A15(ces, -1);
        FbLinearLayout fbLinearLayout = this.A0C;
        if (fbLinearLayout != null) {
            fbLinearLayout.addView(this.A04);
        }
        Parcelable parcelable = requireArguments().getParcelable("community");
        if (parcelable == null) {
            throw AnonymousClass001.A0O();
        }
        this.A06 = (Community) parcelable;
        this.A08 = requireArguments().getBoolean("is_cover_photo");
        A01(this, false);
    }
}
