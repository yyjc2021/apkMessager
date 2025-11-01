package p000X;

import com.facebook.graphql.query.GraphQlQueryParamSet;

/* loaded from: classes6.dex */
public final class DJ0 implements InterfaceC50832Of0 {
    public C99824lL A00;
    public final GraphQlQueryParamSet A01 = AbstractC93734aB.A0U();

    public static C99824lL A00(DJ0 dj0) {
        C99824lL c99824lL = dj0.A00;
        if (c99824lL != null) {
            C18960nH.A0G("EbPinReminderDeleteAllRemindersResponse", "Incorrect usage of query builder. Query should only be built once.");
            return c99824lL;
        }
        C84803wu c84803wu = new C84803wu(C23430B7z.class, "EbPinReminderDeleteAllReminders", null, null, "encrypted-backups-android", 1161758731, 0, 3713921327L, 3713921327L, false, true);
        c84803wu.A03(dj0.A01);
        C99824lL c99824lL2 = new C99824lL(c84803wu);
        dj0.A00 = c99824lL2;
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
