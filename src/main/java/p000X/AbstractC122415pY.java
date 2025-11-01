package p000X;

/* renamed from: X.5pY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC122415pY {
    public static String A00;
    public static final C273418w A01 = AbstractC93734aB.A0X();

    public static final void A00(C2KL c2kl, Long l) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) A01.A00.get()), C1OD.A02, "messenger_jewel_notification_event");
        if (c62112rgA00.isSampled()) {
            C122425pZ c122425pZ = new C122425pZ();
            c122425pZ.A01(C2KN.A0C, "major_surface");
            c122425pZ.A01(C2KO.A0i, "minor_surface");
            c122425pZ.A01(null, "entry_point");
            C122435pa c122435pa = new C122435pa();
            c122435pa.A06("count", l);
            C122445pb c122445pb = new C122445pb();
            c122445pb.A01(EnumC81693qi.A13, "type");
            C122455pc c122455pc = new C122455pc();
            c122455pc.A01(C2KS.A06, "type");
            c122455pc.A02(c122435pa, "badging");
            c122455pc.A02(c122445pb, "button");
            c122455pc.A06("num_items", null);
            c62112rgA00.A5q(c2kl, "event_type");
            c62112rgA00.A7h(c122425pZ, "surface");
            c62112rgA00.A7h(c122455pc, "target");
            c62112rgA00.Beo();
        }
    }

    public static final void A01(String str) {
        C62112rg c62112rgA00 = C1NF.A00((C1NF) ((InterfaceC12540aG) A01.A00.get()), C1OD.A02, "messenger_jewel_notification_client_events");
        if (c62112rgA00.isSampled()) {
            c62112rgA00.A7f("event", str);
            c62112rgA00.A7f("exception_message", null);
            c62112rgA00.A7f("exception_trace", null);
            c62112rgA00.A7f("exception_type", null);
            c62112rgA00.A6X("reason_code", null);
            c62112rgA00.A7f("status", "success");
            c62112rgA00.Beo();
        }
    }
}
