package p000X;

import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.1RR */
/* loaded from: classes2.dex */
public final class C1RR {
    public final InterfaceC12540aG A00;
    public final C1RS A01;
    public final C1RQ A02;

    @NeverInline
    public C1RR(C1MV c1mv, C1RQ c1rq) {
        C1RS c1rs = new C1RS();
        c1rs.A01 = c1mv;
        this.A01 = c1rs;
        this.A02 = c1rq;
        this.A00 = new C1NF(c1mv);
    }

    public C1RR(C1PK c1pk, C1MQ c1mq, C1RQ c1rq) {
        C1RS c1rs = new C1RS();
        c1rs.A02 = c1mq;
        c1rs.A00 = c1pk;
        this.A01 = c1rs;
        this.A02 = c1rq;
        this.A00 = new C1NF(c1mq.A01(c1pk));
    }
}
