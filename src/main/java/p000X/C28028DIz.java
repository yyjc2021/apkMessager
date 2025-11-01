package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* renamed from: X.DIz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C28028DIz implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(C28028DIz c28028DIz) {
        C99824lL c99824lL = c28028DIz.A00;
        if (c99824lL != null) {
            C18960nH.A0G("EBUpdateMinosUploadEnabledMutationResponse", "Incorrect usage of query builder. Query should only be built once.");
            return c99824lL;
        }
        C84803wu c84803wu = new C84803wu(C23399B6u.class, "EBUpdateMinosUploadEnabledMutation", null, null, "encrypted-backups-android", -216125304, 0, 3011536604L, 3011536604L, false, true);
        c84803wu.A03(c28028DIz.A01);
        C99824lL c99824lL2 = new C99824lL(c84803wu);
        c28028DIz.A00 = c99824lL2;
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
