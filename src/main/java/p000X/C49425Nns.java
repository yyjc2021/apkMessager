package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.Nns, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49425Nns implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(C49425Nns c49425Nns) {
        C99824lL c99824lL = c49425Nns.A00;
        if (c99824lL != null) {
            ECF.A1a("OAuthAccountLinkingGetLoginURLQueryResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(c49425Nns.A01, new C84803wu(C45917LmP.class, "OAuthAccountLinkingGetLoginURLQuery", null, null, "fbpay-android", -2061991575, 0, 3015089459L, 3015089459L, false, true));
        c49425Nns.A00 = c99824lLA0f;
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
