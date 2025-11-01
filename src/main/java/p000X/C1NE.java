package p000X;

/* renamed from: X.1NE */
/* loaded from: classes2.dex */
public final class C1NE {
    public final InterfaceC12540aG A00;
    public final C1MQ A01;
    public final InterfaceC882349d A02;

    public C1NE(C1MQ c1mq, InterfaceC882349d interfaceC882349d) {
        this.A01 = c1mq;
        this.A02 = interfaceC882349d;
        C1MV c1mv = c1mq.A00;
        if (c1mv == null) {
            C4L1 c4l1 = c1mq.A02.A0B;
            C06D.A02(c4l1);
            c1mv = new C1MV(c1mq, c4l1);
            c1mq.A00 = c1mv;
        }
        this.A00 = new C1NF(c1mv, interfaceC882349d, new C62302s0(c1mq, 3));
    }
}
