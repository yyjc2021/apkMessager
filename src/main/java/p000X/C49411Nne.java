package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.Nne, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49411Nne implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(C49411Nne c49411Nne) {
        C99824lL c99824lL = c49411Nne.A00;
        if (c99824lL != null) {
            ECF.A1a("FBPayAuthFactorLoggedOutVerificationResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(c49411Nne.A01, new C84803wu(C46024LoD.class, "FBPayAuthFactorLoggedOutVerification", null, "data", "fbpay-android", 416603565, 32, 2817989002L, 2817989002L, false, true));
        c49411Nne.A00 = c99824lLA0f;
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
