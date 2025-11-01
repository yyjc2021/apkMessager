package p000X;

import java.util.Map;

/* loaded from: classes9.dex */
public final class NKa {
    public final C273418w A00;

    public NKa(int i) {
    }

    public static final void A00(NKa nKa, String str, String str2, String str3, String str4, Map map) {
        C56332fO c56332fOA0I = ECF.A0I(C18O.A0A(C273418w.A03(nKa.A00), C18M.A00(1349)), 62);
        if (C0JZ.A00(c56332fOA0I)) {
            c56332fOA0I.A0C("fx_unified_launcher_logger_event", str);
            c56332fOA0I.A0C("unified_launcher_error_message", str2);
            c56332fOA0I.A0C("unified_launcher_product_flow", str3);
            c56332fOA0I.A0C("unified_launcher_app_id", str4);
            c56332fOA0I.A00.A6Z("debug_test_data", map);
            c56332fOA0I.Beo();
        }
    }

    public NKa() {
        this.A00 = AbstractC93734aB.A0X();
    }
}
