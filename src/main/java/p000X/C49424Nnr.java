package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.Nnr, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49424Nnr implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(C49424Nnr c49424Nnr) {
        C99824lL c99824lL = c49424Nnr.A00;
        if (c99824lL != null) {
            ECF.A1a("OAuthAccountLinkingGetAccessTokenResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(c49424Nnr.A01, new C84803wu(C45915LmN.class, "OAuthAccountLinkingGetAccessToken", null, null, "fbpay-android", 1508016387, 0, 4178074732L, 4178074732L, false, true));
        c49424Nnr.A00 = c99824lLA0f;
        return c99824lLA0f;
    }

    @Override // p000X.InterfaceC50457OTn
    public /* bridge */ /* synthetic */ InterfaceC89604Fx ACQ() {
        return A00(this);
    }

    @Override // p000X.InterfaceC50832Of0
    public /* bridge */ /* synthetic */ InterfaceC76663fk ACR() {
        return A00(this);
    }
}
