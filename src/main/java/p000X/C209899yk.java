package p000X;

/* renamed from: X.9yk */
/* loaded from: classes5.dex */
public final class C209899yk {
    public static void A00(String str, String str2, String str3) {
        C62112rg c62112rgA0A = C18O.A0A(AbstractC93754aD.A0K(), "services_booking_mobile_client_event");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("event", str2);
            c62112rgA0A.A7f("page_id", str);
            c62112rgA0A.A7f("referrer_ui_component", str3);
            c62112rgA0A.A7f("referrer_ui_surface", "message");
            c62112rgA0A.Beo();
        }
    }
}
