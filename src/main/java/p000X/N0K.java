package p000X;

import java.util.UUID;

/* loaded from: classes9.dex */
public final class N0K {
    public final C273418w A00;
    public final MKO A01;
    public final String A02;
    public final UUID A03;

    public N0K(MKO mko, String str) {
        this.A02 = str;
        this.A01 = mko;
        UUID uuidA00 = AbstractC066106z.A00();
        C24750yX.A0C(uuidA00);
        this.A03 = uuidA00;
        this.A00 = AbstractC93734aB.A0X();
    }

    public final void A00(EnumC46648MKa enumC46648MKa, String str) {
        C24750yX.A0G(enumC46648MKa, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), C18M.A00(1352));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A6X("app_id", C18O.A0c(this.A02));
            AbstractC22352AkD.A1D(c62112rgA0A, str);
            c62112rgA0A.A7f("consent_type", "sandbox1.1_android_native");
            c62112rgA0A.A5q(this.A01, "surface");
            c62112rgA0A.A5q(enumC46648MKa, C18M.A00(587));
            c62112rgA0A.A7f("session_hash", this.A03.toString());
            c62112rgA0A.Beo();
        }
    }
}
