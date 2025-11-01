package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public abstract class JG2 {
    public static final C39296IlU A00(C36881iW c36881iW, String str, String str2, boolean z, boolean z2) {
        C18P.A1K(c36881iW, str2);
        C39296IlU c39296IlU = new C39296IlU("", z2, true);
        c39296IlU.A00 = AbstractC10760Rg.A0Z("zbd_", C18M.A00(1220));
        c39296IlU.A09 = AbstractC10760Rg.A0Z("zbd_", "user_already_in_free");
        c39296IlU.A05 = AbstractC10760Rg.A0Z("zbd_", "switch_to_free_mode");
        c39296IlU.A07 = AbstractC10760Rg.A0Z("zbd_", C18M.A00(2150));
        c39296IlU.A08 = AbstractC10760Rg.A0Z("zbd_", "switch_to_paid_mode_start");
        c39296IlU.A06 = AbstractC10760Rg.A0Z("zbd_", "switch_to_paid_mode_end");
        c39296IlU.A04 = AbstractC10760Rg.A0Z("zbd_", C18M.A00(1915));
        c39296IlU.A03 = AbstractC10760Rg.A0Z("zbd_", C18M.A00(1914));
        c39296IlU.A02 = AbstractC10760Rg.A0Z("zbd_", C18M.A00(1913));
        c39296IlU.A01 = AbstractC10760Rg.A0Z("zbd_", C18M.A00(1912));
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c39296IlU.A01();
        c39296IlU.A02(c36881iW, str2);
        c39296IlU.A5J("zbd_result", z ? "data_balance" : "zero_balance");
        c39296IlU.A5J("optin_type_flow", str);
        return c39296IlU;
    }
}
