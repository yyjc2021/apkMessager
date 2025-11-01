package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;
import com.facebook.pando.TreeWithGraphQL;
import java.util.Collections;
import java.util.Map;

/* renamed from: X.NcJ, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C48862NcJ implements C0L8 {
    public final /* synthetic */ N2K A00;
    public final /* synthetic */ C46905MVr A01;
    public final /* synthetic */ String A02;
    public final /* synthetic */ String A03;
    public final /* synthetic */ String A04;

    public C48862NcJ(N2K n2k, C46905MVr c46905MVr, String str, String str2, String str3) {
        this.A00 = n2k;
        this.A03 = str;
        this.A02 = str2;
        this.A04 = str3;
        this.A01 = c46905MVr;
    }

    @Override // p000X.C0L8
    public /* bridge */ /* synthetic */ Object apply(Object obj) {
        C82663sU c82663sU = (C82663sU) obj;
        C7S5 c7s5 = this.A00.A00;
        C0TY c0ty = (C0TY) c82663sU.A01;
        String str = this.A03;
        Object obj2 = c82663sU.A00;
        C06D.A02(obj2);
        String str2 = this.A02;
        String str3 = this.A04;
        Map mapUnmodifiableMap = Collections.unmodifiableMap(this.A01.A07);
        EZI ezi = new EZI(67);
        AbstractC44813L6s.A11(ezi, str);
        ezi.A0A("actor_id", AbstractC44814L6t.A0l(c7s5));
        ezi.A0A("logging_id", AbstractC104534v3.A03(mapUnmodifiableMap));
        ezi.A0A("platform_trust_token", (String) obj2);
        C58472je c58472jeA0H = AbstractC22352AkD.A0H(97);
        c58472jeA0H.A0A("sensitive_string_value", str3);
        ezi.A06(c58472jeA0H, "new_pin");
        C58472je c58472jeA0H2 = AbstractC22352AkD.A0H(97);
        c58472jeA0H2.A0A("sensitive_string_value", str2);
        ezi.A06(c58472jeA0H2, "password");
        GraphQlQueryParamSet graphQlQueryParamSetA0U = AbstractC93734aB.A0U();
        graphQlQueryParamSetA0U.A01(ezi, "input");
        C99824lL c99824lLA02 = C99824lL.A02(graphQlQueryParamSetA0U, new C84803wu(C45506Lf2.class, TreeWithGraphQL.class, "FBUpdatePINMutation", null, "input", "fbandroid", C50316OLy.A00, 434991493, 384, 496234974L, 496234974L, false, true));
        C1OB c1obA02 = C1O9.A02(c7s5.A01);
        AbstractC93734aB.A1N(c99824lLA02, 2009528403206174L);
        return C49872O1y.A00(c0ty, L7T.A00(c1obA02.A04(c99824lLA02), new L7T(c7s5, 13), 14));
    }
}
