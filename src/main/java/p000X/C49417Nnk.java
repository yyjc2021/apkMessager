package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.Nnk, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49417Nnk implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(C49417Nnk c49417Nnk) {
        C99824lL c99824lL = c49417Nnk.A00;
        if (c99824lL != null) {
            ECF.A1a("FBPayGetLoggedOutServerEncryptionKeyResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(c49417Nnk.A01, new C84803wu(C46036LoP.class, "FBPayGetLoggedOutServerEncryptionKey", null, "data", "fbpay-android", -945516514, 32, 3208907982L, 3208907982L, false, true));
        c49417Nnk.A00 = c99824lLA0f;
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
