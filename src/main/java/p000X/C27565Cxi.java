package p000X;

/* renamed from: X.Cxi */
/* loaded from: classes6.dex */
public final class C27565Cxi {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(long j) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_friending_event");
        if (c62112rgA0A.isSampled()) {
            C23278B0k c23278B0k = new C23278B0k();
            c23278B0k.A01(C2KN.A0C, "major_surface");
            c23278B0k.A01(C2KO.A0B, "minor_surface");
            C23282B0o c23282B0o = new C23282B0o();
            AbstractC22358AkJ.A16(c23282B0o, j);
            C23280B0m c23280B0m = new C23280B0m();
            AbstractC22352AkD.A1A(C2KS.A12, c23280B0m);
            c23280B0m.A02(c23282B0o, "user");
            AbstractC22362AkN.A1F(c23278B0k, c23280B0m, c62112rgA0A);
        }
    }

    public final void A01(EnumC81693qi enumC81693qi, Long l) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_friending_event");
        if (c62112rgA0A.isSampled()) {
            C23278B0k c23278B0k = new C23278B0k();
            c23278B0k.A01(C2KN.A0C, "major_surface");
            c23278B0k.A01(C2KO.A0B, "minor_surface");
            C23279B0l c23279B0l = new C23279B0l();
            c23279B0l.A01(enumC81693qi, "type");
            C23282B0o c23282B0o = new C23282B0o();
            c23282B0o.A06("id", l);
            C23280B0m c23280B0m = new C23280B0m();
            AbstractC22355AkG.A18(C2KS.A06, c23280B0m, c23279B0l);
            AbstractC22363AkO.A1A(c23280B0m, c23282B0o, c23278B0k, c62112rgA0A, "user");
        }
    }
}
