package p000X;

import java.util.List;
import java.util.Map;

/* renamed from: X.1NF */
/* loaded from: classes2.dex */
public final class C1NF implements InterfaceC12540aG {
    public static final C1NG A04 = new C62112rg() { // from class: X.1NG
        public C1NG() {
            this.A01 = false;
            this.A00 = null;
        }

        @Override // p000X.C62112rg, p000X.C0JZ
        public void A5N(String str, Boolean bool) {
        }

        @Override // p000X.C62112rg, p000X.C0JZ
        public void A5q(AnonymousClass088 anonymousClass088, String str) {
        }

        @Override // p000X.C62112rg, p000X.C0JZ
        public void A69(String str, Integer num) {
        }

        @Override // p000X.C62112rg, p000X.C0JZ
        public void A6X(String str, Long l) {
        }

        @Override // p000X.C62112rg, p000X.C0JZ
        public void A6Z(String str, Map map) {
        }

        @Override // p000X.C62112rg, p000X.C0JZ
        public void A7f(String str, String str2) {
        }

        @Override // p000X.C62112rg, p000X.C0JZ
        public void A7h(AbstractC09640Lv abstractC09640Lv, String str) {
        }

        @Override // p000X.C62112rg, p000X.C0JZ
        public void A7u(String str, List list) {
        }

        @Override // p000X.C62112rg, p000X.C0JZ
        public synchronized void Beo() {
            if (this.A01) {
                throw AnonymousClass001.A0T("You are trying to log an event that has already been logged, please acquire a new event with your event's USL Factory.");
            }
            this.A01 = true;
        }

        @Override // p000X.C62112rg, p000X.C0JZ
        public boolean isSampled() {
            return false;
        }
    };
    public C1MV A00;
    public InterfaceC882349d A01;
    public InterfaceC12750aj A02;
    public final C1MV A03;

    public C1NF(C1MV c1mv) {
        this.A03 = c1mv;
    }

    public static C62112rg A00(C1NF c1nf, C1OD c1od, String str) {
        boolean z = c1od.A01 == C0RG.A01;
        C1MV c1mv = c1nf.A03;
        Integer num = C0RG.A00;
        C06T c06t = null;
        C63082tI c63082tIA02 = C1MV.A02(c1mv, num, null, str, z);
        if (c63082tIA02.A0F()) {
            long j = c1od.A00;
            if (j != -1) {
                c63082tIA02.A0A(j);
            }
            InterfaceC882349d interfaceC882349d = c1nf.A01;
            if (interfaceC882349d == null || !interfaceC882349d.D87(str)) {
                C62112rg c62112rg = new C62112rg();
                c62112rg.A01 = false;
                c62112rg.A00 = c63082tIA02;
                return c62112rg;
            }
            C1MV c1mv2 = c1nf.A00;
            if (c1mv2 == null) {
                InterfaceC12750aj interfaceC12750aj = c1nf.A02;
                if (interfaceC12750aj != null) {
                    c1mv2 = (C1MV) interfaceC12750aj.get();
                    c1nf.A00 = c1mv2;
                }
            }
            C63082tI c63082tIA01 = C1MV.A01(c1mv2, c1mv2.A09.D86(str), num, str, z);
            if (j != -1) {
                c63082tIA01.A0A(j);
            }
            C06T c06t2 = c63082tIA02.A05;
            if (c06t2 == null) {
                throw AnonymousClass001.A0R("EventBuilder was not acquired: BaseParameters null.");
            }
            c06t2.A05 = false;
            C06T c06t3 = c63082tIA02.A06;
            if (c06t3 != null) {
                c06t3.A05 = false;
            }
            c63082tIA02.A0J = false;
            C06T c06t4 = c63082tIA02.A05;
            if (c06t4 == null) {
                c06t4 = null;
            } else {
                c06t4.A05 = false;
                c63082tIA02.A05 = null;
            }
            C06T c06t5 = c63082tIA02.A06;
            if (c06t5 != null) {
                c06t5.A05 = false;
                c63082tIA02.A06 = null;
                c06t = c06t5;
            }
            if (c06t4 != null) {
                c06t4.A02();
            } else if (c06t != null) {
                c06t.A02();
            }
            C63082tI.A03(c63082tIA02);
            C62112rg c62112rg2 = new C62112rg();
            c62112rg2.A01 = false;
            c62112rg2.A00 = c63082tIA01;
            return c62112rg2;
        }
        return A04;
    }

    public C1NF(C1MV c1mv, InterfaceC882349d interfaceC882349d, InterfaceC12750aj interfaceC12750aj) {
        this.A03 = c1mv;
        this.A02 = interfaceC12750aj;
        this.A01 = interfaceC882349d;
    }
}
