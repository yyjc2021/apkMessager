package p000X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.ViewModelProvider;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.LithoView;
import com.facebook.litho.sections.p019fb.fragment.LoggingConfiguration;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class B50 extends C62082rd implements C4AH {
    public static final String __redex_internal_original_name = "PreviewPhotoProfilePictureFragment";
    public FbUserSession A00;
    public C34820Gfu A01;
    public C23126Axd A02;
    public boolean A03;
    public final C273418w A04;
    public final C273418w A05;
    public final C0K4 A06;
    public final C0K4 A07;
    public final C0K4 A08;
    public final C0K4 A09;
    public final C0K4 A0A;
    public final C0K4 A0B;
    public final C0K4 A0C;

    public B50(int i) {
        this.A09 = C22396Akw.A00(this, 27);
        this.A0A = C22396Akw.A00(this, 28);
        this.A0C = C22396Akw.A00(this, 30);
        this.A0B = C22396Akw.A00(this, 29);
        this.A06 = AnonymousClass016.A01(C29232DpJ.A00);
    }

    public static final void A01(B50 b50, int i) {
        Context context = b50.getContext();
        if (context != null) {
            b50.A06.getValue();
            MigColorScheme migColorSchemeA0d = AbstractC22352AkD.A0d(b50.A0A);
            C24750yX.A0I(context, migColorSchemeA0d);
            C23061AwO c23061AwO = new C23061AwO(context, migColorSchemeA0d);
            c23061AwO.A0M(i);
            c23061AwO.A05(2132031078);
            c23061AwO.A0D(DC5.A00, 2132031072);
            c23061AwO.A03();
        }
    }

    public static final void A02(B50 b50, boolean z) {
        if (b50.getContext() != null) {
            AbstractC165627oS.A0N().A04(new RunnableC28698DfL(b50, z));
        }
        C0M4 c0m4 = b50.A04.A00;
        c0m4.get();
        if (b50.A00 == null) {
            C18N.A1A();
        } else {
            if (!C18N.A1X(C1CO.A03(), 72343376866846616L)) {
                return;
            }
            C27433Cv1 c27433Cv1 = (C27433Cv1) C273418w.A0D(b50.A05);
            EnumC81693qi enumC81693qi = EnumC81693qi.A0O;
            c0m4.get();
            FbUserSession fbUserSession = b50.A00;
            if (fbUserSession != null) {
                boolean zA1X = C18N.A1X(C1CO.A05(fbUserSession), 72343376866977690L);
                C23126Axd c23126Axd = b50.A02;
                if (c23126Axd != null) {
                    c27433Cv1.A00(enumC81693qi, zA1X, AbstractC22359AkK.A1U(c23126Axd.A01));
                    return;
                }
                AbstractC22352AkD.A14();
            } else {
                C18N.A1A();
            }
        }
        throw C0RU.createAndThrow();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x009f  */
    @Override // p000X.C62082rd, p000X.AbstractC883449r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void A1L(Bundle bundle) {
        C02M.A00(1148587928);
        C23126Axd c23126Axd = (C23126Axd) new ViewModelProvider(this, (DGN) AbstractC165617oR.A0l(this, 82828)).get(C23126Axd.class);
        this.A02 = c23126Axd;
        if (c23126Axd != null) {
            DGL.A00(this, c23126Axd.A00, AbstractC22352AkD.A0v(this, 32), 4);
            C23126Axd c23126Axd2 = this.A02;
            if (c23126Axd2 != null) {
                C0M4 c0m4A0I = AbstractC165607oQ.A0I(this.A04);
                FbUserSession fbUserSession = this.A00;
                if (fbUserSession != null) {
                    AbstractC22353AkE.A1C((C22G) c23126Axd2.A03.getValue(), c23126Axd2.A01, C18N.A1X(C1CO.A05(fbUserSession), 72343376866977690L));
                    C23126Axd c23126Axd3 = this.A02;
                    if (c23126Axd3 != null) {
                        c0m4A0I.get();
                        FbUserSession fbUserSession2 = this.A00;
                        if (fbUserSession2 != null) {
                            AbstractC22353AkE.A1C((C22G) c23126Axd3.A03.getValue(), c23126Axd3.A01, C18N.A1X(C1CO.A05(fbUserSession2), 72343376866977690L));
                            C145216qE c145216qE = (C145216qE) this.A07.getValue();
                            Context context = getContext();
                            FEW few = new FEW();
                            few.A00 = context.getApplicationContext();
                            c145216qE.A05(this, LoggingConfiguration.A00(__redex_internal_original_name).A00(), few);
                            return;
                        }
                        C18N.A1A();
                    } else {
                        C24750yX.A0O("viewModel");
                    }
                } else {
                    C18N.A1A();
                }
            }
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        FbUserSession fbUserSessionA0L = C18P.A0L(this);
        C24750yX.A0G(fbUserSessionA0L, 0);
        this.A00 = fbUserSessionA0L;
    }

    public C26T A1X(C41681s6 c41681s6) {
        C26u c26uA00 = C26D.A00(c41681s6);
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A2S(2132020696);
        C0K4 c0k4 = this.A0A;
        AbstractC22357AkI.A1M(AbstractC22352AkD.A0d(c0k4), c93934aXA05, false);
        C28261DSh.A03(c93934aXA05, this, 38);
        c93934aXA05.A0F();
        AbstractC22355AkG.A1E(c26uA00, c93934aXA05);
        FbUserSession fbUserSession = this.A00;
        if (fbUserSession != null) {
            MigColorScheme migColorSchemeA0d = AbstractC22352AkD.A0d(c0k4);
            Uri uri = (Uri) this.A08.getValue();
            C22396Akw c22396Akw = new C22396Akw(this, 33);
            C22557Anc c22557AncA01 = C22557Anc.A01(this, 4);
            C23126Axd c23126Axd = this.A02;
            if (c23126Axd != null) {
                boolean zA1U = AbstractC22359AkK.A1U(c23126Axd.A01);
                C24750yX.A0G(migColorSchemeA0d, 3);
                C24754Bkt c24754Bkt = new C24754Bkt();
                c24754Bkt.A01 = fbUserSession;
                c24754Bkt.A04 = c41681s6;
                c24754Bkt.A05 = migColorSchemeA0d;
                c24754Bkt.A00 = uri;
                c24754Bkt.A06 = c22396Akw;
                c24754Bkt.A07 = c22557AncA01;
                c24754Bkt.A08 = zA1U;
                c24754Bkt.A02 = C273518x.A00(66950);
                c24754Bkt.A03 = C273318u.A00(82830);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                c26uA00.A2P(c24754Bkt);
                c26uA00.A2E(true);
                return c26uA00.A00;
            }
            AbstractC22352AkD.A14();
        } else {
            C18N.A1A();
        }
        throw C0RU.createAndThrow();
    }

    @Override // p000X.C4AH
    public boolean Bqr() {
        C22396Akw c22396Akw = new C22396Akw(this, 34);
        this.A06.getValue();
        Context contextRequireContext = requireContext();
        MigColorScheme migColorSchemeA0d = AbstractC22352AkD.A0d(this.A0A);
        C24750yX.A0I(contextRequireContext, migColorSchemeA0d);
        C23061AwO c23061AwO = new C23061AwO(contextRequireContext, migColorSchemeA0d);
        c23061AwO.A0M(2132021702);
        c23061AwO.A05(2132021699);
        DDF.A04(c23061AwO, c22396Akw, 20, 2132021701);
        c23061AwO.A0B(DC6.A00, 2132021700);
        c23061AwO.A03();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(2070695032);
        C41681s6 c41681s6A0I = AbstractC22357AkI.A0I(this);
        C0K4 c0k4 = this.A09;
        if (((LithoView) c0k4.getValue()).A00 == null) {
            ((LithoView) c0k4.getValue()).A10(A1X(c41681s6A0I));
        }
        C18P.A11((View) c0k4.getValue(), AbstractC22352AkD.A0d(this.A0A));
        AbstractC22359AkK.A19((View) c0k4.getValue());
        View view = (View) c0k4.getValue();
        C0DX.A08(1771500014, iA02);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        int iA02 = C0DX.A02(-1891385199);
        super.onResume();
        View view = this.mView;
        if (view != null) {
            view.requestLayout();
        }
        C0DX.A08(856168423, iA02);
    }

    public B50() {
        this(0);
        this.A07 = AnonymousClass016.A01(C29233DpK.A00);
        this.A04 = C273518x.A00(66950);
        this.A05 = C273318u.A00(82830);
        this.A08 = C22396Akw.A00(this, 31);
    }
}
