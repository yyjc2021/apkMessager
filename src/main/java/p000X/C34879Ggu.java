package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.Ggu, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C34879Ggu implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(C34879Ggu c34879Ggu) {
        C99824lL c99824lL = c34879Ggu.A00;
        if (c99824lL != null) {
            ECF.A1a("AckPushIrisCursorMutationResponse");
            return c99824lL;
        }
        C84803wu c84803wu = new C84803wu(C30742EbF.class, "AckPushIrisCursorMutation", null, null, "pushsdk-android-subconfig", 1475949361, 0, 3094361566L, 3094361566L, false, true);
        c84803wu.A03(c34879Ggu.A01);
        C99824lL c99824lL2 = new C99824lL(c84803wu);
        c34879Ggu.A00 = c99824lL2;
        return c99824lL2;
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
