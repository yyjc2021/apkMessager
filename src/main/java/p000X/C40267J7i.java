package p000X;

/* renamed from: X.J7i, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40267J7i {
    public InterfaceC12540aG A00;
    public EnumC77263iL A01;
    public EnumC40037IzD A02;
    public EnumC40058IzY A03;
    public EnumC56836SXz A04;
    public AnonymousClass473 A05;
    public String A06;
    public String A07;
    public String A08;

    public void A00(EnumC40062Izc enumC40062Izc, Boolean bool) {
        C62112rg c62112rgA0A = C18O.A0A(this.A00, "memu_client_interaction_events");
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A5q(this.A04, "surface");
            c62112rgA0A.A5q(enumC40062Izc, "event_type");
            c62112rgA0A.A5q(this.A02, "entry_point");
            c62112rgA0A.A7f("session_id", this.A07);
            c62112rgA0A.A7f("bottom_sheet_session_id", this.A06);
            EnumC77263iL enumC77263iL = this.A01;
            c62112rgA0A.A7f("thread_type", String.valueOf(enumC77263iL));
            c62112rgA0A.A5q(this.A03, "thread_type_enum");
            c62112rgA0A.A5q(enumC77263iL, "thread_type_ls");
            c62112rgA0A.A7f("thread_id", this.A08);
            c62112rgA0A.A5N("is_icebreaker", bool);
            c62112rgA0A.Beo();
        }
    }
}
