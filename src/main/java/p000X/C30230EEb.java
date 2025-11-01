package p000X;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.DexStore;
import com.facebook.litho.LithoView;
import com.facebook.messaging.search.litho.listfragment.SearchListItemFragmentConfig;
import com.google.common.collect.ImmutableList;
import kotlin.enums.EnumEntries;

/* renamed from: X.EEb */
/* loaded from: classes7.dex */
public final class C30230EEb extends C62082rd {
    public static final String __redex_internal_original_name = "SearchListItemFragment";
    public C0M4 A02;
    public LithoView A03;
    public C44101wk A04;
    public C51982Sb A05;
    public C32731FaG A06;
    public C30233EEf A07;
    public C5TV A08;
    public G8S A09;
    public C33881FxW A0A;
    public G65 A0B;
    public C30231EEc A0C;
    public SearchListItemFragmentConfig A0D;
    public HPP A0E;
    public C33329Fnj A0F;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0M;
    public boolean A0N;
    public static final Integer A0W = C0RG.A0N;
    public static final Integer A0V = C0RG.A01;
    public final FbUserSession A0P = C18P.A0L(this);
    public final AbstractC89334Eq A0O = new C30471EOy(this, 9);
    public final InterfaceC36305HNg A0T = new C35420Grk(this, 4);
    public final C33894Fxj A0S = new C33894Fxj(this);
    public final C4GZ A0U = new GwR(this, 11);
    public final C33893Fxi A0R = new C33893Fxi(this);
    public int A01 = -1;
    public ImmutableList A0G = C18N.A0c();
    public boolean A0L = true;
    public int A00 = -328966;
    public final C273418w A0Q = ECG.A0H();
    public String A0H = "";

    /* JADX WARN: Removed duplicated region for block: B:126:0x0070 A[PHI: r8
      0x0070: PHI (r8v2 boolean) = (r8v0 boolean), (r8v3 boolean) binds: [B:131:0x007e, B:125:0x006e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0191 A[PHI: r0
      0x0191: PHI (r0v43 com.facebook.messaging.search.litho.listfragment.SearchListItemFragmentConfig) = 
      (r0v42 com.facebook.messaging.search.litho.listfragment.SearchListItemFragmentConfig)
      (r0v47 com.facebook.messaging.search.litho.listfragment.SearchListItemFragmentConfig)
     binds: [B:167:0x017f, B:169:0x018f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x00a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A01(G65 g65, C30230EEb c30230EEb, ImmutableList immutableList, boolean z) {
        C0M4 c0m4;
        C126125wc c126125wc;
        NetworkInfo networkInfoA0B;
        boolean z2;
        boolean z3;
        View view;
        InterfaceC875145m interfaceC875145mA00;
        FbUserSession fbUserSession;
        C0M4 c0m42;
        C126125wc c126125wc2;
        NetworkInfo networkInfoA0B2;
        if (c30230EEb.A03 != null) {
            C2SV c2svA2N = null;
            if (c30230EEb.A04 != null) {
                C33329Fnj c33329Fnj = c30230EEb.A0F;
                c30230EEb.A0G.isEmpty();
                if ((c30230EEb.A0M || (c0m42 = c30230EEb.A02) == null || (c126125wc2 = (C126125wc) c0m42.get()) == null || (networkInfoA0B2 = c126125wc2.A00.A0B(2000L, false)) == null || !networkInfoA0B2.isConnected()) && c33329Fnj != null && (c0m4 = c30230EEb.A02) != null && (c126125wc = (C126125wc) c0m4.get()) != null && (networkInfoA0B = c126125wc.A00.A0B(2000L, false)) != null) {
                    networkInfoA0B.isConnected();
                }
                boolean zA1G = AbstractC93764aE.A1G();
                boolean z4 = false;
                if (c30230EEb.A0I && zA1G && c30230EEb.A0H.length() == 0 && !c30230EEb.A0N && c30230EEb.A0G.isEmpty() && c30230EEb.A0P != null && (c30230EEb.A0K || ECH.A0R(c30230EEb.A0Q).A03())) {
                    z2 = true;
                } else {
                    z2 = false;
                    if (!zA1G) {
                        z3 = false;
                        view = c30230EEb.mView;
                        if (view == null) {
                            try {
                                interfaceC875145mA00 = AbstractC44921yC.A00(view);
                            } catch (IllegalStateException e) {
                                interfaceC875145mA00 = null;
                                InterfaceC09250Jq interfaceC09250JqACl = C18P.A0X().ACl("MSGR SearchList ContentViewManager", 5511971);
                                interfaceC09250JqACl.A8d("is_content_view_null", false);
                                interfaceC09250JqACl.CxF(e);
                                interfaceC09250JqACl.report();
                            }
                        } else {
                            InterfaceC09250Jq interfaceC09250JqACl2 = C18P.A0X().ACl("MSGR SearchList ContentViewManager", 5511971);
                            interfaceC09250JqACl2.A8d("is_content_view_null", true);
                            interfaceC09250JqACl2.report();
                            interfaceC875145mA00 = null;
                        }
                        C2Sd c2SdA05 = C2SV.A05(c30230EEb.A04);
                        C32119EzJ c32119EzJ = new C32119EzJ();
                        fbUserSession = c30230EEb.A0P;
                        if (fbUserSession != null) {
                            throw AnonymousClass001.A0O();
                        }
                        c32119EzJ.A00 = fbUserSession;
                        c32119EzJ.A0B = (c30230EEb.A06 == null || z) ? c30230EEb.A0G : ImmutableList.m410of();
                        c32119EzJ.A0J = c30230EEb.A0N;
                        c32119EzJ.A06 = c30230EEb.A0R;
                        c32119EzJ.A09 = AbstractC22361AkM.A0V(c30230EEb);
                        c32119EzJ.A0D = c30230EEb.A0J;
                        c32119EzJ.A05 = new G8Z(c30230EEb);
                        c32119EzJ.A0F = true;
                        c32119EzJ.A03 = c30230EEb.A08;
                        c32119EzJ.A08 = c30230EEb.A0T;
                        c32119EzJ.A07 = c30230EEb.A0S;
                        c32119EzJ.A0E = c30230EEb.A0M;
                        c32119EzJ.A02 = z ? null : c30230EEb.A06;
                        c32119EzJ.A0H = z2;
                        c32119EzJ.A0G = z3;
                        if (!c30230EEb.A0I && c30230EEb.A0G.isEmpty() && (!c30230EEb.A0N || c30230EEb.A0J)) {
                            z4 = true;
                        }
                        c32119EzJ.A0I = z4;
                        c32119EzJ.A01 = interfaceC875145mA00;
                        c32119EzJ.A0C = c30230EEb.A0H;
                        c32119EzJ.A0A = immutableList;
                        c32119EzJ.A04 = g65;
                        c2SdA05.A2W(c32119EzJ);
                        C51982Sb c51982SbACS = c30230EEb.A05;
                        if (c51982SbACS == null) {
                            C2SW c2sw = new C2SW();
                            c2sw.A07 = new C2SX().A00();
                            c2sw.A06 = C34962GiF.A00;
                            c51982SbACS = c2sw.ACS();
                            c30230EEb.A05 = c51982SbACS;
                        }
                        C24750yX.A0F(c51982SbACS);
                        c2SdA05.A2Y(c51982SbACS);
                        c2SdA05.A2P(new C1520479l());
                        c2SdA05.A2R(c30230EEb.A0O);
                        c2SdA05.A2a(true);
                        c2SdA05.A15(c30230EEb.A00);
                        c2SdA05.A0K();
                        SearchListItemFragmentConfig searchListItemFragmentConfig = c30230EEb.A0D;
                        if (searchListItemFragmentConfig == null) {
                            searchListItemFragmentConfig = (SearchListItemFragmentConfig) c30230EEb.requireArguments().getParcelable(DexStore.CONFIG_FILENAME);
                            c30230EEb.A0D = searchListItemFragmentConfig;
                            String str = searchListItemFragmentConfig != null ? searchListItemFragmentConfig.A00 : null;
                            c2SdA05.A2A(AbstractC10760Rg.A0Z("search_results_list_", str));
                            c2svA2N = c2SdA05.A2N();
                        }
                    }
                }
                z3 = true;
                if (c30230EEb.A0N) {
                }
                view = c30230EEb.mView;
                if (view == null) {
                }
                C2Sd c2SdA052 = C2SV.A05(c30230EEb.A04);
                C32119EzJ c32119EzJ2 = new C32119EzJ();
                fbUserSession = c30230EEb.A0P;
                if (fbUserSession != null) {
                }
            }
            C26u c26uA00 = C26D.A00(c30230EEb.A04);
            c26uA00.A2P(c2svA2N);
            EnumEntries enumEntries = FN5.A01;
            if (c2svA2N != null) {
                LithoView lithoView = c30230EEb.A03;
                C24750yX.A0F(lithoView);
                lithoView.A15(new C1071551n(c30230EEb));
                LithoView lithoView2 = c30230EEb.A03;
                C24750yX.A0F(lithoView2);
                lithoView2.A0z(c30230EEb);
                LithoView lithoView3 = c30230EEb.A03;
                C24750yX.A0F(lithoView3);
                lithoView3.A10(c26uA00.A00);
            }
        }
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A02 = C273518x.A00(65825);
        FbUserSession fbUserSession = this.A0P;
        if (fbUserSession != null) {
            this.A07 = (C30233EEf) C1C7.A05(fbUserSession, 99219);
        }
    }

    public final ImmutableList A1X() {
        C30231EEc c30231EEc = this.A0C;
        return AbstractC30232EEd.A00((c30231EEc == null || this.A0P == null) ? C18N.A0c() : c30231EEc.A01(this.A0G));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x001a A[PHI: r0
      0x001a: PHI (r0v1 com.facebook.messaging.search.litho.listfragment.SearchListItemFragmentConfig) = 
      (r0v0 com.facebook.messaging.search.litho.listfragment.SearchListItemFragmentConfig)
      (r0v7 com.facebook.messaging.search.litho.listfragment.SearchListItemFragmentConfig)
     binds: [B:13:0x0002, B:15:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A1Y() {
        String str;
        SearchListItemFragmentConfig searchListItemFragmentConfig = this.A0D;
        if (searchListItemFragmentConfig == null) {
            searchListItemFragmentConfig = (SearchListItemFragmentConfig) requireArguments().getParcelable(DexStore.CONFIG_FILENAME);
            this.A0D = searchListItemFragmentConfig;
            str = searchListItemFragmentConfig == null ? null : searchListItemFragmentConfig.A00;
        }
        return String.valueOf(str);
    }

    public final void A1Z(G65 g65, ImmutableList immutableList, ImmutableList immutableList2) {
        C24750yX.A0G(immutableList, 0);
        this.A0G = immutableList;
        this.A0B = g65;
        this.A01 = -1;
        A01(g65, this, immutableList2, false);
    }

    public final void A1a(String str) {
        C24750yX.A0G(str, 0);
        C30231EEc c30231EEc = this.A0C;
        if (c30231EEc != null) {
            if (this.A0P == null) {
                throw AnonymousClass001.A0O();
            }
            c30231EEc.A00.A00.A08();
        }
        this.A0H = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x000f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A1b(boolean z) {
        boolean z2;
        String str;
        this.A0N = z;
        if (z || (str = this.A0H) == null) {
            z2 = false;
        } else {
            boolean zA0Q = AbstractC18130li.A0Q(str);
            z2 = true;
            if (zA0Q) {
            }
        }
        this.A0J = z2;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-63489752);
        Context context = getContext();
        if (context == null) {
            IllegalStateException illegalStateExceptionA0O = AnonymousClass001.A0O();
            C0DX.A08(1825636020, iA02);
            throw illegalStateExceptionA0O;
        }
        C41681s6 c41681s6A0L = AbstractC22352AkD.A0L(context);
        this.A03 = new LithoView(c41681s6A0L);
        this.A04 = new C44101wk(c41681s6A0L);
        FrameLayout frameLayout = new FrameLayout(context);
        AbstractC22356AkH.A15(frameLayout, -1);
        LithoView lithoView = this.A03;
        if (lithoView != null) {
            frameLayout.addView(lithoView);
        }
        C0DX.A08(-677820457, iA02);
        return frameLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(-351444279);
        super.onDestroyView();
        this.A03 = null;
        this.A04 = null;
        HPP hpp = this.A0E;
        if (hpp != null) {
            hpp.CeF(this);
        }
        this.A0E = null;
        this.A09 = null;
        this.A08 = null;
        C0DX.A08(-110818861, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(189885327);
        super.onStop();
        C30233EEf c30233EEf = this.A07;
        if (c30233EEf != null) {
            C30233EEf.A03(c30233EEf, (short) 615);
        }
        C0DX.A08(935892926, iA02);
    }

    @Override // p000X.C62082rd, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C24750yX.A0G(view, 0);
        super.onViewCreated(view, bundle);
        A01(null, this, null, false);
        HPP hpp = this.A0E;
        if (hpp != null) {
            hpp.CeD(this);
        }
        ECI.A0a().A01(this, this.A0U);
    }
}
