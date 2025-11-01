package p000X;

/* renamed from: X.GBx */
/* loaded from: classes7.dex */
public final class C34194GBx {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(Pih pih, String str, String str2, long j) {
        C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(this.A00), "msgr_mid_card"), 166);
        if (C0JZ.A00(c56332fO)) {
            c56332fO.A0C("action", "click");
            ECJ.A0x(c56332fO, str2, str, j);
            c56332fO.A08(pih, "view_name");
            c56332fO.Beo();
        }
    }

    public final void A01(String str, long j, String str2) {
        C56332fO c56332fO = new C56332fO(C18O.A0A(C273418w.A03(this.A00), "msgr_mid_card"), 166);
        if (C0JZ.A00(c56332fO)) {
            c56332fO.A0C("action", "dismiss");
            ECJ.A0x(c56332fO, "gallery", str, j);
            c56332fO.A0C("dismiss_type", str2);
            c56332fO.Beo();
        }
    }
}
