package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.mapbox.mapboxsdk.style.layers.Property;

/* renamed from: X.Nyv */
/* loaded from: classes9.dex */
public final class C49792Nyv implements InterfaceC50473OUk {
    public final String A00;
    public final String A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final boolean A09;
    public final /* synthetic */ C48377N0v A0A;

    public C49792Nyv(C48377N0v c48377N0v, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, boolean z) {
        this.A0A = c48377N0v;
        this.A06 = str;
        this.A01 = str2;
        this.A03 = str3;
        this.A02 = str4;
        this.A04 = str5;
        this.A08 = str6;
        this.A05 = str7;
        this.A00 = str8;
        this.A07 = str9;
        this.A09 = z;
    }

    @Override // p000X.InterfaceC50473OUk
    public C2AH AJ9() {
        FbUserSession fbUserSession = C19p.A07;
        C48377N0v c48377N0v = this.A0A;
        FbUserSession fbUserSessionA04 = C273418w.A04(c48377N0v.A06);
        C273418w.A0G(c48377N0v.A04);
        String str = C18N.A1V(C1DO.A0A, ECJ.A0S(), 36322796120657272L) ? null : this.A01;
        String str2 = this.A06;
        String str3 = this.A03;
        String str4 = this.A02;
        String str5 = this.A04;
        String str6 = this.A08;
        String str7 = this.A05;
        String str8 = this.A00;
        String str9 = this.A07;
        Boolean boolValueOf = Boolean.valueOf(this.A09);
        G2m g2m = (G2m) c48377N0v.A00.get();
        C24750yX.A0F(boolValueOf);
        C24750yX.A0G(fbUserSessionA04, 0);
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A06("defer_tos_version", "android_v0");
        graphQlQueryParamSetA0U.A06("app_id", str2);
        if (str3 != null) {
            graphQlQueryParamSetA0U.A06("context_type", str3);
        }
        if (str4 != null) {
            graphQlQueryParamSetA0U.A06("context_source_id", str4);
        }
        if (str5 != null) {
            graphQlQueryParamSetA0U.A06("entry_point_data", str5);
        }
        if (str6 != null) {
            graphQlQueryParamSetA0U.A06(Property.SYMBOL_Z_ORDER_SOURCE, str6);
        }
        if (str7 != null) {
            graphQlQueryParamSetA0U.A06("environment_type", str7);
        }
        if (str != null) {
            graphQlQueryParamSetA0U.A06("session_id", str);
        }
        if (str8 != null) {
            graphQlQueryParamSetA0U.A06("cloud_binary_id", str8);
        }
        if (str9 != null) {
            graphQlQueryParamSetA0U.A06("play_type", str9);
        }
        graphQlQueryParamSetA0U.A04("add_dma_query", boolValueOf);
        C84793wt c84793wtA0F = C18O.A0F(graphQlQueryParamSetA0U, new C84783ws(Lm0.class, null, "QuicksilverGameInfo", null, "fbandroid", null, -1224243274, 0, 572506448L, 572506448L, false, true));
        C24750yX.A0F(c84793wtA0F);
        G2m.A00(c84793wtA0F, g2m);
        C1OB c1obA02 = C1O9.A02(fbUserSessionA04);
        AbstractC36438HSt.A1N(c84793wtA0F);
        return L7T.A00(c1obA02.A06(c84793wtA0F), c48377N0v, 57);
    }
}
