package p000X;

/* loaded from: classes7.dex */
public final class GQ6 {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public static final void A00(Pil pil, GQ6 gq6, String str, String str2, String str3) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(gq6.A00), C18M.A00(1605));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("notif_id", str);
            c62112rgA0A.A5q(pil, "notif_event");
            c62112rgA0A.A7f(AbstractC76793hO.A00(42), str2);
            c62112rgA0A.A7f("notif_type", str3);
            c62112rgA0A.Beo();
        }
    }

    public static final void A01(Pim pim, GQ6 gq6, String str, String str2) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(gq6.A00), C18M.A00(1702));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(pim, "notif_event");
            c62112rgA0A.A5q(FNW.A01, "notif_type");
            c62112rgA0A.A7f("notif_id", str);
            c62112rgA0A.A7f(AbstractC76793hO.A00(42), str2);
            c62112rgA0A.Beo();
        }
    }

    public final void A02(EnumC32512FNo enumC32512FNo) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "os_settings_update");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(FNV.A01, "event");
            c62112rgA0A.A5q(enumC32512FNo, "friend_request_notif_os_setting");
            c62112rgA0A.Beo();
        }
    }
}
