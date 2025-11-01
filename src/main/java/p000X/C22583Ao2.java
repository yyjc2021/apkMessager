package p000X;

/* renamed from: X.Ao2 */
/* loaded from: classes6.dex */
public final class C22583Ao2 {
    public final C273418w A00 = AbstractC93734aB.A0X();

    public final void A00(Pj5 pj5, long j) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "friend_request_impression");
        if (c62112rgA0A.isSampled()) {
            AbstractC22363AkO.A16(pj5, c62112rgA0A, j);
        }
    }

    public final void A01(EnumC81693qi enumC81693qi, EnumC131656Hr enumC131656Hr, C2KO c2ko, String str, long j) {
        C24750yX.A0G(enumC131656Hr, 1);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_friending_event");
        if (c62112rgA0A.isSampled()) {
            C23278B0k c23278B0k = new C23278B0k();
            AbstractC76803hP.A0R(C2KN.A0B, c2ko, enumC131656Hr, c23278B0k);
            C23279B0l c23279B0l = new C23279B0l();
            c23279B0l.A01(enumC81693qi, "type");
            C23282B0o c23282B0o = new C23282B0o();
            c23282B0o.A06("id", Long.valueOf(j));
            C23281B0n c23281B0n = new C23281B0n();
            c23281B0n.A07("id", str);
            C23280B0m c23280B0m = new C23280B0m();
            AbstractC22355AkG.A18(C2KS.A06, c23280B0m, c23279B0l);
            c23280B0m.A02(c23282B0o, "user");
            c23280B0m.A02(c23281B0n, "message_thread");
            AbstractC22362AkN.A1F(c23278B0k, c23280B0m, c62112rgA0A);
        }
    }

    public final void A02(EnumC81693qi enumC81693qi, EnumC131656Hr enumC131656Hr, C2KO c2ko, String str, long j) {
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_friending_event");
        if (c62112rgA0A.isSampled()) {
            C23278B0k c23278B0k = new C23278B0k();
            AbstractC76803hP.A0R(C2KN.A0B, c2ko, enumC131656Hr, c23278B0k);
            C23279B0l c23279B0l = new C23279B0l();
            c23279B0l.A01(enumC81693qi, "type");
            C23282B0o c23282B0o = new C23282B0o();
            c23282B0o.A06("id", Long.valueOf(j));
            C23281B0n c23281B0n = new C23281B0n();
            c23281B0n.A07("id", str);
            C23280B0m c23280B0m = new C23280B0m();
            AbstractC22355AkG.A18(C2KS.A06, c23280B0m, c23279B0l);
            c23280B0m.A02(c23282B0o, "user");
            AbstractC22363AkO.A1A(c23280B0m, c23281B0n, c23278B0k, c62112rgA0A, "message_thread");
        }
    }

    public final void A03(EnumC81693qi enumC81693qi, C2KN c2kn, C2KO c2ko, C2KS c2ks, C2KL c2kl, long j, boolean z) {
        C24750yX.A0G(c2ko, 2);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_friending_event");
        EnumC22582Ao1 enumC22582Ao1 = z ? EnumC22582Ao1.MESSAGE_REQUEST : EnumC22582Ao1.REGULAR;
        if (c62112rgA0A.isSampled()) {
            C23278B0k c23278B0k = new C23278B0k();
            AbstractC22358AkJ.A15(c2kn, c2ko, c23278B0k);
            c62112rgA0A.A5q(c2kl, "event_type");
            C23279B0l c23279B0l = new C23279B0l();
            c23279B0l.A01(enumC81693qi, "type");
            C23282B0o c23282B0o = new C23282B0o();
            AbstractC22358AkJ.A16(c23282B0o, j);
            C23280B0m c23280B0m = new C23280B0m();
            AbstractC22355AkG.A18(c2ks, c23280B0m, c23279B0l);
            c23280B0m.A02(c23282B0o, "user");
            c62112rgA0A.A5q(c2kl, "event_type");
            C62112rg.A01(c23278B0k, c23280B0m, c62112rgA0A);
            c62112rgA0A.A5q(enumC22582Ao1, "thread_category");
            c62112rgA0A.Beo();
        }
    }

    public final void A04(EnumC81693qi enumC81693qi, C2KN c2kn, C2KO c2ko, boolean z) {
        C24750yX.A0I(c2kn, c2ko);
        C2KS c2ks = C2KS.A06;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_friending_event");
        EnumC22582Ao1 enumC22582Ao1 = EnumC22582Ao1.REGULAR;
        C2KL c2kl = z ? C2KL.ONE_PX_IMPRESSION : C2KL.SINGLE_CLICK;
        if (c62112rgA0A.isSampled()) {
            C23278B0k c23278B0k = new C23278B0k();
            AbstractC22358AkJ.A15(c2kn, c2ko, c23278B0k);
            c62112rgA0A.A5q(c2kl, "event_type");
            C23279B0l c23279B0l = new C23279B0l();
            c23279B0l.A01(enumC81693qi, "type");
            C23280B0m c23280B0m = new C23280B0m();
            AbstractC22355AkG.A18(c2ks, c23280B0m, c23279B0l);
            c62112rgA0A.A5q(c2kl, "event_type");
            C62112rg.A01(c23278B0k, c23280B0m, c62112rgA0A);
            c62112rgA0A.A5q(enumC22582Ao1, "thread_category");
            c62112rgA0A.Beo();
        }
    }

    public final void A05(C2KN c2kn, C2KO c2ko, C2KS c2ks) {
        C18P.A1I(c2kn, c2ko);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_friending_event");
        EnumC22582Ao1 enumC22582Ao1 = EnumC22582Ao1.REGULAR;
        if (c62112rgA0A.isSampled()) {
            C23278B0k c23278B0k = new C23278B0k();
            AbstractC22358AkJ.A15(c2kn, c2ko, c23278B0k);
            c62112rgA0A.A0B();
            C23279B0l c23279B0l = new C23279B0l();
            c23279B0l.A01(null, "type");
            C23280B0m c23280B0m = new C23280B0m();
            AbstractC22355AkG.A18(c2ks, c23280B0m, c23279B0l);
            c62112rgA0A.A0B();
            C62112rg.A01(c23278B0k, c23280B0m, c62112rgA0A);
            c62112rgA0A.A5q(enumC22582Ao1, "thread_category");
            c62112rgA0A.Beo();
        }
    }

    public final void A06(C2KN c2kn, C2KO c2ko, C2KS c2ks, boolean z) {
        C24750yX.A0G(c2ko, 2);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_friending_event");
        EnumC22582Ao1 enumC22582Ao1 = z ? EnumC22582Ao1.MESSAGE_REQUEST : EnumC22582Ao1.REGULAR;
        if (c62112rgA0A.isSampled()) {
            C23278B0k c23278B0k = new C23278B0k();
            AbstractC22358AkJ.A15(c2kn, c2ko, c23278B0k);
            c62112rgA0A.A0B();
            C23279B0l c23279B0l = new C23279B0l();
            c23279B0l.A01(null, "type");
            C23280B0m c23280B0m = new C23280B0m();
            AbstractC22355AkG.A18(c2ks, c23280B0m, c23279B0l);
            c62112rgA0A.A0B();
            C62112rg.A01(c23278B0k, c23280B0m, c62112rgA0A);
            c62112rgA0A.A5q(enumC22582Ao1, "thread_category");
            c62112rgA0A.Beo();
        }
    }

    public final void A07(C2KN c2kn, C2KO c2ko, C1CQ c1cq) {
        int iA04 = AbstractC93754aD.A04(c2kn, c2ko, 1);
        C24750yX.A0G(c1cq, 3);
        C2KS c2ks = C2KS.A06;
        int iOrdinal = c1cq.ordinal();
        EnumC81693qi enumC81693qi = iOrdinal != 5 ? iOrdinal != 4 ? iOrdinal != 3 ? iOrdinal != iA04 ? null : EnumC81693qi.A0v : EnumC81693qi.A1X : EnumC81693qi.A0O : EnumC81693qi.A05;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_friending_event");
        EnumC22582Ao1 enumC22582Ao1 = EnumC22582Ao1.REGULAR;
        if (c62112rgA0A.isSampled()) {
            C23278B0k c23278B0k = new C23278B0k();
            AbstractC22358AkJ.A15(c2kn, c2ko, c23278B0k);
            c62112rgA0A.A0B();
            C23279B0l c23279B0l = new C23279B0l();
            c23279B0l.A01(enumC81693qi, "type");
            C23280B0m c23280B0m = new C23280B0m();
            AbstractC22355AkG.A18(c2ks, c23280B0m, c23279B0l);
            c62112rgA0A.A0B();
            C62112rg.A01(c23278B0k, c23280B0m, c62112rgA0A);
            c62112rgA0A.A5q(enumC22582Ao1, "thread_category");
            c62112rgA0A.Beo();
        }
    }
}
