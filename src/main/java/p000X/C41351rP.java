package p000X;

/* renamed from: X.1rP */
/* loaded from: classes2.dex */
public final class C41351rP {
    public static boolean A00;

    public static void A00(boolean z, String str) {
        if (A00) {
            return;
        }
        A00 = true;
        C62112rg c62112rgA00 = C1NF.A00((C1NF) AbstractC187008qz.A01(), z ? C1OD.A03 : C1OD.A04, "messenger_app_start_event");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("event", "msgr_app_cold_start");
            c62112rgA00.A7f("entry_point", str);
            c62112rgA00.Beo();
        }
    }
}
