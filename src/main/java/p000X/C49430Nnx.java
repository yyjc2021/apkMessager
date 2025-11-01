package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.Nnx, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49430Nnx implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(C49430Nnx c49430Nnx) {
        C99824lL c99824lL = c49430Nnx.A00;
        if (c99824lL != null) {
            ECF.A1a("VestaServerRegisterFinishMutationResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(c49430Nnx.A01, new C84803wu(SDA.class, "VestaServerRegisterFinishMutation", null, "input", "encrypted-backups-android", -429597616, 384, 1516465281L, 1516465281L, false, true));
        c49430Nnx.A00 = c99824lLA0f;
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
