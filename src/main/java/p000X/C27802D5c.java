package p000X;

import com.facebook.distribgw.client.presence.streamhandler.PresenceStreamHandler;

/* renamed from: X.D5c */
/* loaded from: classes6.dex */
public final class C27802D5c {
    public final C273418w A00 = AbstractC93734aB.A0X();
    public final C273418w A01 = C273518x.A00(65608);

    public static final C2KO A00(CLL cll) {
        switch (cll.ordinal()) {
            case 0:
                return C2KO.A0p;
            case 1:
                return C2KO.A0q;
            case 2:
                return C2KO.A0s;
            case 3:
                return C2KO.A0r;
            case 4:
                return C2KO.A0u;
            case 5:
                return C2KO.A0t;
            case 6:
                return C2KO.A0v;
            default:
                throw C18N.A16();
        }
    }

    public final void A01(C2RE c2re, EnumC81693qi enumC81693qi, EnumC81763qp enumC81763qp, C2KS c2ks, InterfaceC30048E6l interfaceC30048E6l, CLL cll, Integer num, Integer num2, String str) {
        Long lA0g;
        String strB90;
        InterfaceC78183kB interfaceC78183kB;
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_pymm_click_event");
        if (c62112rgA0A.isSampled()) {
            C2KO c2koA00 = A00(cll);
            B1C b1c = new B1C();
            AbstractC22358AkJ.A15(C2KN.A0O, c2koA00, b1c);
            B1F b1f = new B1F();
            b1f.A07("type", str);
            B1E b1e = new B1E();
            b1e.A01(enumC81693qi, "type");
            B1I b1i = new B1I();
            b1i.A01(enumC81763qp, "status");
            B1D b1d = new B1D();
            b1d.A01(c2re, "type");
            B1K b1k = new B1K();
            boolean z = interfaceC30048E6l instanceof C23976BVw;
            if (z) {
                String str2 = ((C23976BVw) interfaceC30048E6l).A02.f3830id;
                C24750yX.A0C(str2);
                lA0g = AbstractC18180ln.A0g(str2);
            } else {
                lA0g = null;
            }
            b1k.A06("id", lA0g);
            B1H b1h = new B1H();
            boolean z2 = interfaceC30048E6l instanceof BVv;
            b1h.A07("id", z2 ? AbstractC22353AkE.A0x(((BVv) interfaceC30048E6l).A01) : null);
            B1J b1j = new B1J();
            b1j.A06("relative_position", num != null ? C18O.A0b(num) : null);
            B1G b1g = new B1G();
            b1g.A01(c2ks, "type");
            b1g.A02(b1i, PresenceStreamHandler.STREAM_NAME);
            b1g.A02(b1d, "badging");
            b1g.A02(b1e, "button");
            b1g.A02(b1f, "context_line");
            b1g.A06("num_items", num2 != null ? C18O.A0b(num2) : null);
            b1g.A02(b1k, "user");
            b1g.A02(b1h, "message_thread");
            b1g.A02(b1j, "ranking");
            long jA07 = AbstractC93754aD.A07(AbstractC22360AkL.A1W(this.A01.A00) ? 1 : 0);
            c62112rgA0A.A0C();
            C62112rg.A01(b1c, b1g, c62112rgA0A);
            c62112rgA0A.A6X("is_presence_enabled", Long.valueOf(jA07));
            if (z) {
                interfaceC78183kB = ((C23976BVw) interfaceC30048E6l).A03;
            } else {
                if (!z2) {
                    strB90 = null;
                    c62112rgA0A.A7f("presence_text", strB90);
                    c62112rgA0A.Beo();
                }
                interfaceC78183kB = ((BVv) interfaceC30048E6l).A02;
            }
            strB90 = interfaceC78183kB.B90();
            c62112rgA0A.A7f("presence_text", strB90);
            c62112rgA0A.Beo();
        }
    }

    public final void A02(EnumC81693qi enumC81693qi, C2KO c2ko, C2KS c2ks) {
        C24750yX.A0G(c2ko, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_pymm_click_event");
        if (c62112rgA0A.isSampled()) {
            B1C b1c = new B1C();
            AbstractC22358AkJ.A15(C2KN.A0O, c2ko, b1c);
            B1E b1e = new B1E();
            b1e.A01(enumC81693qi, "type");
            B1G b1g = new B1G();
            b1g.A01(c2ks, "type");
            AbstractC22363AkO.A1A(b1g, b1e, b1c, c62112rgA0A, "button");
        }
    }

    public final void A03(EnumC81693qi enumC81693qi, C2KS c2ks, CLL cll) {
        C24750yX.A0G(cll, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_pymm_impression_event");
        if (c62112rgA0A.isSampled()) {
            C2KO c2koA00 = A00(cll);
            B1L b1l = new B1L();
            AbstractC22358AkJ.A15(C2KN.A0O, c2koA00, b1l);
            B1M b1m = new B1M();
            b1m.A01(enumC81693qi, "type");
            B1O b1o = new B1O();
            AbstractC22355AkG.A18(c2ks, b1o, b1m);
            AbstractC22362AkN.A1F(b1l, b1o, c62112rgA0A);
        }
    }

    public final void A04(EnumC81763qp enumC81763qp, InterfaceC30048E6l interfaceC30048E6l, CLL cll, Double d, String str, int i, int i2) {
        Long lA0g;
        String strB90;
        InterfaceC78183kB interfaceC78183kB;
        C24750yX.A0G(cll, 0);
        C62112rg c62112rgA0A = C18O.A0A(C273418w.A03(this.A00), "messenger_pymm_impression_event");
        if (c62112rgA0A.isSampled()) {
            C2KO c2koA00 = A00(cll);
            B1L b1l = new B1L();
            AbstractC22358AkJ.A15(C2KN.A0O, c2koA00, b1l);
            B1N b1n = new B1N();
            b1n.A07("type", str);
            B1Q b1q = new B1Q();
            b1q.A01(enumC81763qp, "status");
            B1S b1s = new B1S();
            boolean z = interfaceC30048E6l instanceof C23976BVw;
            if (z) {
                String str2 = ((C23976BVw) interfaceC30048E6l).A02.f3830id;
                C24750yX.A0C(str2);
                lA0g = AbstractC18180ln.A0g(str2);
            } else {
                lA0g = null;
            }
            b1s.A06("id", lA0g);
            B1P b1p = new B1P();
            boolean z2 = interfaceC30048E6l instanceof BVv;
            b1p.A07("id", z2 ? AbstractC22353AkE.A0x(((BVv) interfaceC30048E6l).A01) : null);
            B1R b1r = new B1R();
            AbstractC22359AkK.A1F(b1r, i);
            b1r.A04("score", d);
            B1O b1o = new B1O();
            b1o.A01(C2KS.A12, "type");
            b1o.A02(b1q, PresenceStreamHandler.STREAM_NAME);
            b1o.A02(b1n, "context_line");
            b1o.A06("num_items", C18N.A0l(i2));
            b1o.A02(b1s, "user");
            b1o.A02(b1p, "message_thread");
            b1o.A02(b1r, "ranking");
            long jA07 = AbstractC93754aD.A07(AbstractC22360AkL.A1W(this.A01.A00) ? 1 : 0);
            c62112rgA0A.A0B();
            C62112rg.A01(b1l, b1o, c62112rgA0A);
            c62112rgA0A.A6X("is_presence_enabled", Long.valueOf(jA07));
            if (z) {
                interfaceC78183kB = ((C23976BVw) interfaceC30048E6l).A03;
            } else {
                if (!z2) {
                    strB90 = null;
                    c62112rgA0A.A7f("presence_text", strB90);
                    c62112rgA0A.Beo();
                }
                interfaceC78183kB = ((BVv) interfaceC30048E6l).A02;
            }
            strB90 = interfaceC78183kB.B90();
            c62112rgA0A.A7f("presence_text", strB90);
            c62112rgA0A.Beo();
        }
    }
}
