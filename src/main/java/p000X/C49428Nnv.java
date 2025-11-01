package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.Nnv, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C49428Nnv implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(C49428Nnv c49428Nnv) {
        C99824lL c99824lL = c49428Nnv.A00;
        if (c99824lL != null) {
            ECF.A1a("VestaServerLoginFinishMutationResponse");
            return c99824lL;
        }
        C99824lL c99824lLA0f = AbstractC36437HSs.A0f(c49428Nnv.A01, new C84803wu(SCx.class, "VestaServerLoginFinishMutation", null, "input", "encrypted-backups-android", 1045429304, 384, 2628548444L, 2628548444L, false, true));
        c49428Nnv.A00 = c99824lLA0f;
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
