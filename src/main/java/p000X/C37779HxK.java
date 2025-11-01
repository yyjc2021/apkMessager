package p000X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.graphql.calls.GraphQlCallInput;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.inject.FbInjector;
import com.facebook.orca.R;
import com.facebook.orca.R$layout.C01932;
import com.facebook.widget.FbSwipeRefreshLayout;
import java.util.List;
import java.util.concurrent.ExecutorService;

/* renamed from: X.HxK, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C37779HxK extends C62082rd implements InterfaceC83863v3 {
    public static final String __redex_internal_original_name = "NativeTemplatesFragment";
    public View A00;
    public View A01;
    public View A02;
    public View A03;
    public ProgressBar A04;
    public C38020I4n A05;
    public C37763Hx3 A06;
    public C37777HxI A07;
    public C37766Hx6 A08;
    public FbSwipeRefreshLayout A09;
    public String A0A;
    public View A0B;
    public FbUserSession A0C;
    public String A0D;
    public final C0M4 A0H = ECG.A0B();
    public final C0M4 A0F = C271818c.A00(16618);
    public final C0M4 A0G = C271818c.A00(115282);
    public final C0M4 A0I = C271818c.A00(81950);
    public final C0M4 A0E = new C27801Bb(this, 115319);

    public static Bundle A01(String str, String str2, String str3, boolean z, boolean z2) {
        Bundle bundleA0G = C18N.A0G();
        bundleA0G.putString("id", C42033JuD.A02(str));
        bundleA0G.putBoolean("search", z);
        bundleA0G.putString("title", C42033JuD.A02(str2));
        bundleA0G.putString("mode", C42033JuD.A02(str3));
        bundleA0G.putBoolean(AbstractC22351AkC.A00(62), z2);
        return bundleA0G;
    }

    public static void A02(View view, C37779HxK c37779HxK) {
        View view2 = c37779HxK.A0B;
        if (view2 != view) {
            AbstractC93754aD.A17(view2);
            view.setVisibility(0);
            c37779HxK.A0B = view;
        }
    }

    public static void A03(C38020I4n c38020I4n, C37779HxK c37779HxK) {
        String str = c37779HxK.A0A;
        C37777HxI c37777HxI = new C37777HxI();
        c37777HxI.A00 = c38020I4n;
        c37777HxI.A01 = str;
        c37779HxK.A07 = c37777HxI;
    }

    public static void A04(C37779HxK c37779HxK) {
        try {
            ((C40905JXi) c37779HxK.A0G.get()).A00(c37779HxK.A0A, C18M.A00(805));
            String str = c37779HxK.A0A;
            C58472je c58472jeA00 = ((C84883x4) c37779HxK.A0I.get()).A00();
            FbUserSession fbUserSession = c37779HxK.A0C;
            AnonymousClass066.A00(fbUserSession);
            if (c37779HxK.getContext() != null) {
                c37779HxK.getContext();
            } else {
                FbInjector.A00();
            }
            C1OB c1obA02 = C1O9.A02(fbUserSession);
            ExecutorService executorService = (ExecutorService) c37779HxK.A0H.get();
            String string = c37779HxK.requireArguments().getString("custom_story_render_location");
            InterfaceC44309KuU interfaceC44309KuU = (InterfaceC44309KuU) c37779HxK.A0E.get();
            C64352vo c64352voA00 = C64352vo.A00(90);
            C06T c06tA0Q = AbstractC93734aB.A0Q(GraphQlCallInput.A02, str, "query");
            AbstractC36436HSr.A1J(c06tA0Q, c58472jeA00, "nt_context");
            GraphQlQueryParamSet.A00(c06tA0Q, c64352voA00.A00, "params");
            if (string != null) {
                c64352voA00.A08("feed_story_render_location", string);
            }
            c64352voA00.A07(AbstractC22351AkC.A00(79), Integer.valueOf((AbstractC84813wv.A00() * 94) / 160));
            C84793wt c84793wtA0e = AbstractC36438HSt.A0e(c64352voA00);
            c84793wtA0e.A0F(false);
            AbstractC93734aB.A1N(c84793wtA0e, 700740894025229L);
            C1E6.A0E(new KJI(interfaceC44309KuU, c37779HxK, 11), c1obA02.A06(c84793wtA0e), executorService);
        } catch (Exception e) {
            FbSwipeRefreshLayout fbSwipeRefreshLayout = c37779HxK.A09;
            if (fbSwipeRefreshLayout != null) {
                fbSwipeRefreshLayout.A08(false);
            }
            ((KER) c37779HxK.A0E.get()).BQM(e, __redex_internal_original_name);
        }
    }

    public static void A05(C37779HxK c37779HxK, List list) {
        String str = c37779HxK.A0A;
        C37766Hx6 c37766Hx6 = new C37766Hx6();
        c37766Hx6.A05 = list;
        c37766Hx6.A04 = str;
        c37779HxK.A08 = c37766Hx6;
        c37779HxK.A06 = new C37763Hx3();
    }

    @Override // p000X.C62082rd
    public void A1S(Bundle bundle) {
        this.A0C = ECJ.A09(this);
        this.A0A = C42033JuD.A01(requireArguments().getString("id"));
        C40905JXi c40905JXi = (C40905JXi) this.A0G.get();
        String strSubstring = this.A0A;
        int iHashCode = strSubstring.hashCode();
        int iIndexOf = strSubstring.indexOf(63);
        if (iIndexOf != -1) {
            strSubstring = strSubstring.substring(0, iIndexOf);
        }
        C18N.A0V(c40905JXi.A00).markerStart(12845071, iHashCode, "vc_path", strSubstring);
        A04(this);
    }

    @Override // p000X.InterfaceC83863v3
    public String AYw() {
        String str = this.A0D;
        if (str != null) {
            return str;
        }
        String string = requireArguments().getString(C18M.A00(467));
        if (string != null) {
            this.A0D = C0C4.A04(string).getQueryParameter(AnonymousClass000.A00(195));
        }
        String str2 = this.A0D;
        if (str2 != null) {
            return str2;
        }
        this.A0D = XplatRemoteAsset.UNKNOWN;
        return XplatRemoteAsset.UNKNOWN;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int iA02 = C0DX.A02(-745396118);
        View viewA0C = ECF.A0C(layoutInflater, viewGroup, C01932._name_removed__res_0x7f1e0524);
        this.A09 = (FbSwipeRefreshLayout) viewA0C.findViewById(R.id._name_removed__res_0x7f0b0f96);
        this.A00 = viewA0C.findViewById(R.id._name_removed__res_0x7f0b0f9f);
        this.A02 = viewA0C.findViewById(R.id._name_removed__res_0x7f0b0fa4);
        this.A03 = viewA0C.findViewById(R.id._name_removed__res_0x7f0b0fa6);
        this.A04 = (ProgressBar) viewA0C.findViewById(R.id._name_removed__res_0x7f0b0fa3);
        int i = C1287264r.A03;
        this.A01 = viewA0C.findViewById(R.id._name_removed__res_0x7f0b0fa0);
        this.A04.setLayoutParams(new FrameLayout.LayoutParams(i, i, 17));
        this.A0B = this.A04;
        if (!"ACTION_SHEET".equals(requireArguments().getString("mode"))) {
            this.A09.setEnabled(true);
        }
        C38020I4n c38020I4n = this.A05;
        if (c38020I4n == null || !c38020I4n.A0c(3552126, C58462jc.class, -1765679730).isEmpty()) {
            C38020I4n c38020I4n2 = this.A05;
            if (c38020I4n2 == null) {
                A02(this.A04, this);
                A03(null, this);
                A05(this, null);
            } else if (c38020I4n2.A0L(1463800466, C58462jc.class, 1432255612) != null) {
                A02(this.A03, this);
                A03(null, this);
                String str = this.A0A;
                C37766Hx6 c37766Hx6 = new C37766Hx6();
                c37766Hx6.A05 = null;
                c37766Hx6.A04 = str;
                this.A08 = c37766Hx6;
                C38020I4n c38020I4n3 = this.A05;
                C37763Hx3 c37763Hx3 = new C37763Hx3();
                c37763Hx3.A00 = c38020I4n3;
                this.A06 = c37763Hx3;
            } else {
                A02(this.A00, this);
                A03(null, this);
                A05(this, this.A05.A0c(3552126, C58462jc.class, -1765679730));
            }
        } else {
            A02(this.A02, this);
            A03(this.A05, this);
            A05(this, null);
        }
        C0A7 c0a7A0L = AbstractC22358AkJ.A0L(this);
        c0a7A0L.A0P(this.A07, R.id._name_removed__res_0x7f0b0f9f);
        c0a7A0L.A0P(this.A08, R.id._name_removed__res_0x7f0b0fa4);
        c0a7A0L.A0P(this.A06, R.id._name_removed__res_0x7f0b0fa6);
        c0a7A0L.A06();
        this.A05 = null;
        this.A09.A0C = new C42319K2y(this);
        C0DX.A08(-1126345700, iA02);
        return viewA0C;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        int iA02 = C0DX.A02(1946452489);
        super.onDestroy();
        C0DX.A08(367778626, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        int iA02 = C0DX.A02(1762992323);
        super.onDestroyView();
        C0DX.A08(1257791154, iA02);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        int iA02 = C0DX.A02(1345262480);
        super.onStop();
        ((C40905JXi) this.A0G.get()).A01(this.A0A, (short) 4);
        C0DX.A08(688546107, iA02);
    }
}
