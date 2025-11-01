package p000X;

import android.content.Context;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.util.TriState;
import com.facebook.litho.LithoView;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.orca.R$style.C01942;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.EVn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C30599EVn extends C62082rd {
    public static final String __redex_internal_original_name = "MessengerGlobalSearchFragment";
    public Context A00;
    public View A01;
    public FbUserSession A02;
    public C0M4 A03;
    public LithoView A04;
    public C44811xz A05;
    public InterfaceC36377HQc A06;
    public G8T A07;
    public C69563Gi A08;
    public C34104G5l A09;
    public HRI A0B;
    public C30230EEb A0C;
    public C30230EEb A0D;
    public ELO A0E;
    public C43961wV A0F;
    public HSX A0H;
    public C33903Fxs A0I;
    public final HNW A0L;
    public final InterfaceC36401HRb A0M;
    public final boolean A0N;
    public final C33882FxX A0O;
    public final HNW A0Q;
    public EnumC32441FKi A0A = EnumC32441FKi.A02;
    public String A0G = "";
    public final Go3 A0K = new Go3();
    public final C35415Grf A0P = new C35415Grf(this);
    public final C0M4 A0J = C271918d.A00(98638);

    public C30599EVn() {
        this.A0N = ((C41321rL) C272118f.A01(66086)).A07();
        this.A0M = GwU.A00(this, 24);
        this.A0L = new C35309Gpr(this, 4);
        this.A0Q = new C35309Gpr(this, 5);
        this.A0O = new C33882FxX(this);
    }

    private HSX A01() {
        HSX hsx = this.A0H;
        if (hsx != null) {
            return hsx;
        }
        GAG gag = (GAG) AbstractC272018e.A05(99167);
        Context contextRequireContext = requireContext();
        HNW hnw = this.A0L;
        C113275Td c113275Td = ((C5TV) ECG.A0t(this.A03)).A0G;
        ImmutableList.Builder builder = ImmutableList.builder();
        AbstractC272018e.A05(98582);
        Context context = this.A00;
        FbUserSession fbUserSessionA09 = this.A02;
        if (fbUserSessionA09 == null) {
            fbUserSessionA09 = ECJ.A09(this);
            this.A02 = fbUserSessionA09;
        }
        FN5 fn5 = FN5.A0H;
        ImmutableList immutableListA14 = ECF.A14(builder, new C35352GqZ(this.A02, new C35347GqU(context, null, fbUserSessionA09, C30236EEi.A00((C30236EEi) this.A0J.get(), fn5.loggingName).A00, fn5, null, null, this.A0B, null, null, null), new C35386GrA(this)));
        C2B8 c2b8 = C2B8.A0W;
        FbUserSession fbUserSessionA092 = this.A02;
        if (fbUserSessionA092 == null) {
            fbUserSessionA092 = ECJ.A09(this);
            this.A02 = fbUserSessionA092;
        }
        C35364Gql c35364GqlA00 = gag.A00(contextRequireContext, fbUserSessionA092, c113275Td, c2b8, hnw, immutableListA14);
        this.A0H = c35364GqlA00;
        return c35364GqlA00;
    }

    private C33903Fxs A02() {
        C33903Fxs c33903Fxs = this.A0I;
        if (c33903Fxs != null) {
            return c33903Fxs;
        }
        Context contextA02 = AbstractC22354AkF.A02(this, 148025);
        FbUserSession fbUserSessionA09 = this.A02;
        if (fbUserSessionA09 == null) {
            fbUserSessionA09 = ECJ.A09(this);
            this.A02 = fbUserSessionA09;
        }
        GRS grs = new GRS(fbUserSessionA09, contextA02);
        AbstractC272018e.A05(98585);
        Context context = this.A00;
        FbUserSession fbUserSessionA092 = this.A02;
        if (fbUserSessionA092 == null) {
            fbUserSessionA092 = ECJ.A09(this);
            this.A02 = fbUserSessionA092;
        }
        HRI hri = this.A0B;
        EMP empA00 = C34265GFj.A00(context, fbUserSessionA092, C30236EEi.A00((C30236EEi) this.A0J.get(), FN5.A0I.loggingName).A00, this.A05, this.A06, null, C2B8.A0W, hri, null);
        F3M f3m = new F3M(this, 5);
        HNW hnw = this.A0Q;
        FbUserSession fbUserSessionA093 = this.A02;
        if (fbUserSessionA093 == null) {
            fbUserSessionA093 = ECJ.A09(this);
            this.A02 = fbUserSessionA093;
        }
        C24750yX.A0J(hnw, fbUserSessionA093);
        GLC glc = new GLC(empA00, "universal_search_null_state");
        glc.A01(f3m);
        glc.A09.add((Object) hnw);
        C33903Fxs c33903FxsA00 = GRS.A00(fbUserSessionA093, glc, grs);
        this.A0I = c33903FxsA00;
        return c33903FxsA00;
    }

    public static ImmutableList A03(C30599EVn c30599EVn) {
        C30230EEb c30230EEb;
        EnumC32441FKi enumC32441FKi = c30599EVn.A0A;
        if (enumC32441FKi == EnumC32441FKi.A04 && (c30230EEb = c30599EVn.A0D) != null) {
            return c30230EEb.A1X();
        }
        if (enumC32441FKi != EnumC32441FKi.A03 || c30599EVn.A0C == null) {
            return null;
        }
        ELO elo = c30599EVn.A0E;
        return ECH.A0n((elo == null || elo.A01() == null) ? ImmutableList.m410of() : c30599EVn.A0E.A01(), c30599EVn.A0C.A1X());
    }

    public static void A04(C30599EVn c30599EVn, String str) {
        ImmutableList immutableListA03;
        ELO elo;
        if (!((C5TV) ECG.A0t(c30599EVn.A03)).A0Q() || (immutableListA03 = A03(c30599EVn)) == null) {
            return;
        }
        EnumC32533FOj enumC32533FOjA00 = EEe.A00(c30599EVn.A0A == EnumC32441FKi.A03 ? FN5.A0I : FN5.A0H);
        ((C5TV) ECG.A0t(c30599EVn.A03)).A0E(null, immutableListA03, null, str);
        if (enumC32533FOjA00 != EnumC32533FOj.A04 || (elo = c30599EVn.A0E) == null) {
            return;
        }
        elo.A02.clear();
    }

    public static void A05(C30599EVn c30599EVn, String str, boolean z) {
        int i;
        String str2 = c30599EVn.A0G;
        String strTrim = str.trim();
        boolean z2 = !AbstractC29281Ij.A0B(str2, strTrim);
        c30599EVn.A0G = strTrim;
        if (z2) {
            A04(c30599EVn, str2);
            c30599EVn.A0B.D3n(c30599EVn.A0G);
            C30230EEb c30230EEb = c30599EVn.A0D;
            if (c30230EEb != null) {
                c30230EEb.A1a(c30599EVn.A0G);
            }
        }
        boolean zA0A = AbstractC29281Ij.A0A(c30599EVn.A0G);
        boolean z3 = !zA0A;
        if (!z) {
            if (c30599EVn.A0C == null) {
                C0X0 childFragmentManager = c30599EVn.getChildFragmentManager();
                if (childFragmentManager.A0a("null_state_fragment_tag") == null) {
                    c30599EVn.A0C = ECJ.A0M(FN5.A0I);
                    C0A7 c0a7A0F = ECF.A0F(childFragmentManager);
                    c0a7A0F.A0S(c30599EVn.A0C, "null_state_fragment_tag", R.id._name_removed__res_0x7f0b0e26);
                    c0a7A0F.A06();
                }
            }
            C33903Fxs c33903FxsA02 = c30599EVn.A02();
            C34222GDf c34222GDf = new C34222GDf(null, null, null, 8, c30599EVn.A0N ? 0 : 10, false, false);
            C30415EMd c30415EMd = c33903FxsA02.A00;
            c30415EMd.A00 = -1;
            c30415EMd.A0E(c34222GDf);
        }
        EnumC32441FKi enumC32441FKi = z3 ? EnumC32441FKi.A04 : EnumC32441FKi.A03;
        if (c30599EVn.A0A != enumC32441FKi) {
            c30599EVn.A0A = enumC32441FKi;
            EnumC32441FKi enumC32441FKi2 = EnumC32441FKi.A04;
            View view = c30599EVn.A01;
            if (enumC32441FKi == enumC32441FKi2) {
                if (view != null) {
                    i = 0;
                    view.setVisibility(i);
                }
            } else if (view != null) {
                i = 8;
                view.setVisibility(i);
            }
        }
        if (zA0A) {
            Preconditions.checkNotNull(c30599EVn.A0D);
            c30599EVn.A0D.A1Z(null, C18N.A0c(), null);
            c30599EVn.A01().D03(null, null, null, C2B8.A0W.A00(), false);
        } else {
            c30599EVn.A01().D03(str, null, null, C2B8.A0W.A00(), false);
        }
        ((C5TV) ECG.A0t(c30599EVn.A03)).A0O(str);
    }

    @Override // p000X.C62082rd, p000X.AbstractC883449r
    public void A1G() {
        super.A1G();
        A04(this, this.A0G);
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        FbUserSession fbUserSessionA09 = ECJ.A09(this);
        this.A02 = fbUserSessionA09;
        this.A03 = AbstractC93734aB.A0L(fbUserSessionA09, 49281);
        this.A00 = requireContext();
        ELO elo = (ELO) AbstractC272018e.A05(98590);
        this.A0E = elo;
        AnonymousClass066.A00(this.A02);
        ELO.A00(elo);
        C44811xz c44811xz = elo.A00;
        Preconditions.checkNotNull(c44811xz);
        c44811xz.A04(false);
        elo.A00.A05(false);
        ELO elo2 = this.A0E;
        AnonymousClass066.A00(this.A02);
        ELO.A00(elo2);
        this.A05 = elo2.A00;
        AbstractC272018e.A05(98599);
        Context context = this.A00;
        C0X0 parentFragmentManager = getParentFragmentManager();
        C5TV c5tv = (C5TV) ECG.A0t(this.A03);
        C33882FxX c33882FxX = this.A0O;
        FbUserSession fbUserSession = this.A02;
        Go3 go3 = this.A0K;
        G8T g8t = this.A07;
        InterfaceC36377HQc interfaceC36377HQc = this.A06;
        C24750yX.A0G(context, 1);
        AbstractC22363AkO.A0u(3, c5tv, c33882FxX, fbUserSession, go3);
        Gr7 gr7 = new Gr7();
        gr7.A00 = context;
        gr7.A01 = parentFragmentManager;
        gr7.A06 = c5tv;
        gr7.A0A = c33882FxX;
        gr7.A02 = fbUserSession;
        gr7.A08 = go3;
        gr7.A09 = g8t;
        gr7.A07 = interfaceC36377HQc;
        gr7.A0C = "";
        gr7.A03 = C273318u.A00(98595);
        gr7.A05 = C273318u.A00(147483);
        gr7.A04 = AbstractC29061Hl.A02(fbUserSession, 49244);
        gr7.A0B = (C33320Fna) AbstractC272018e.A05(98625);
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A0B = gr7;
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onAttachFragment(Fragment fragment) {
        super.onAttachFragment(fragment);
        if (fragment instanceof C30230EEb) {
            ((C30230EEb) fragment).A0E = this.A0P;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-354348524);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0412);
        C0DX.A08(403844843, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(972100637);
        super.onDestroy();
        C30415EMd c30415EMd = A02().A00;
        C4GG it = c30415EMd.A0H.iterator();
        while (it.hasNext()) {
            ((InterfaceC36393HQs) it.next()).CoM(c30415EMd.A0E);
        }
        this.A0I = null;
        C0DX.A08(2049699990, iA02);
    }

    /* JADX WARN: Finally extract failed */
    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.A04 = (LithoView) AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0e28);
        this.A0F = AbstractC93754aD.A0e(this.mView, R.id._name_removed__res_0x7f0b0e27);
        LithoView lithoView = this.A04;
        if (lithoView != null) {
            C93934aX c93934aXA0X = AbstractC22355AkG.A0X(lithoView.A0A, false);
            c93934aXA0X.A2T(ECH.A0V(requireContext()));
            c93934aXA0X.A2S(2132023260);
            c93934aXA0X.A2P();
            c93934aXA0X.A2V(this.A0M);
            c93934aXA0X.A2a(false);
            AbstractC22355AkG.A1M(lithoView, c93934aXA0X);
            C4MP c4mp = (C4MP) AbstractC272018e.A05(719);
            Context contextRequireContext = requireContext();
            C43961wV c43961wV = this.A0F;
            FbUserSession fbUserSession = this.A02;
            C33883FxY c33883FxY = new C33883FxY(this);
            AbstractC272018e.A0F(c4mp);
            try {
                C24750yX.A0J(c43961wV, fbUserSession);
                C34104G5l c34104G5l = new C34104G5l();
                c34104G5l.A01 = contextRequireContext;
                c34104G5l.A02 = fbUserSession;
                c34104G5l.A08 = c33883FxY;
                C35285GpS c35285GpS = new C35285GpS(c34104G5l);
                c34104G5l.A06 = c35285GpS;
                c34104G5l.A03 = TriState.UNSET;
                c34104G5l.A05 = C273318u.A00(718);
                c34104G5l.A04 = AbstractC93734aB.A0d();
                c34104G5l.A09 = c43961wV;
                View viewA02 = c43961wV.A02();
                C24750yX.A0K(viewA02, C18M.A00(4));
                ViewStub viewStub = (ViewStub) viewA02;
                c34104G5l.A07 = ((HTL) C273418w.A0D(c34104G5l.A05)).A0v(contextRequireContext, fbUserSession, c35285GpS, C2B8.A0W, c43961wV);
                viewStub.setLayoutResource(C01932._name_removed__res_0x7f1e05b4);
                ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(viewStub.getContext(), C01942._name_removed__res_0x7f1f0367);
                LayoutInflater layoutInflater = viewStub.getLayoutInflater();
                if (layoutInflater == null) {
                    throw AnonymousClass001.A0O();
                }
                viewStub.setLayoutInflater(layoutInflater.cloneInContext(contextThemeWrapper));
                C34104G5l.A00(c34104G5l);
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                AbstractC272018e.A0D();
                this.A09 = c34104G5l;
            } catch (Throwable th) {
                AbstractC272018e.A0D();
                throw th;
            }
        }
        this.A01 = AbstractC07540Bh.A02(view, R.id._name_removed__res_0x7f0b0e29);
        C0X0 childFragmentManager = getChildFragmentManager();
        if (childFragmentManager.A0a("query_state_fragment_tag") == null) {
            this.A0D = ECJ.A0M(FN5.A0H);
            C0A7 c0a7A0F = ECF.A0F(childFragmentManager);
            c0a7A0F.A0S(this.A0D, "query_state_fragment_tag", R.id._name_removed__res_0x7f0b0e29);
            c0a7A0F.A06();
        }
        GwR.A00(this, (C40461pg) C272118f.A01(65982), 8);
        C69563Gi c69563Gi = this.A08;
        if (c69563Gi != null) {
            c69563Gi.A00.A07 = this.A09;
        }
    }
}
