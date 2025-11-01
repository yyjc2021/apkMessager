package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.Nnu, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49427Nnu implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(C49427Nnu c49427Nnu) {
        C99824lL c99824lL = c49427Nnu.A00;
        if (c99824lL != null) {
            ECF.A1a("VestaServerLoginBeginMutationResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(c49427Nnu.A01, new C84803wu(SCt.class, "VestaServerLoginBeginMutation", null, "input", "encrypted-backups-android", -1285381473, 384, 1611127441L, 1611127441L, false, true));
        c49427Nnu.A00 = c99824lLA0f;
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
