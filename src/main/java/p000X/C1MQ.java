package p000X;

/* renamed from: X.1MQ */
/* loaded from: classes2.dex */
public final class C1MQ {
    public C1MV A00;
    public C1ML A01;
    public C1ML A02;

    /* JADX WARN: In static synchronized method top region not synchronized by class const: (r4v0 X.1MQ) */
    public static synchronized C1MV A00(C1PK c1pk, C1ML c1ml, C1MQ c1mq) {
        C1MV c1mv;
        synchronized (c1mq) {
            C4L1 c4l1 = c1ml.A0B;
            C06D.A02(c4l1);
            C1PQ c1pq = new C1PQ();
            c1pq.A00 = c1pk;
            c4l1.A02.registerObserver(c1pq);
            c1mv = new C1MV(c1mq, c1pq);
            c1pq.A02();
        }
        return c1mv;
    }

    public synchronized C1MV A01(C1PK c1pk) {
        return A00(c1pk, this.A02, this);
    }
}
