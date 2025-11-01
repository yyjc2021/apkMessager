package p000X;

import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes10.dex */
public final /* synthetic */ class R7V implements InterfaceC55692Rmt {
    public final /* synthetic */ R8H A00;

    public /* synthetic */ R7V(R8H r8h) {
        this.A00 = r8h;
    }

    @Override // p000X.InterfaceC55692Rmt
    public final void CMA(C53726QZp c53726QZp) {
        ReentrantLock reentrantLock;
        R8H r8h = this.A00;
        InterfaceC55692Rmt r7v = r8h.A06;
        if (r7v == null) {
            r7v = new R7V(r8h);
            r8h.A06 = r7v;
        }
        r8h.CpF(r7v);
        C53556QNw c53556QNw = r8h.A0A;
        QPK qpk = c53556QNw.A00;
        qpk.A01.lock();
        try {
            boolean zA00 = qpk.A00();
            reentrantLock = qpk.A01;
            reentrantLock.lock();
            try {
                if (!qpk.A01()) {
                    qpk.A00 = (qpk.A00 | 2) & (-2);
                }
                if (zA00) {
                    AbstractC54007Qlg.A00(18, 0, null);
                    AbstractC54007Qlg.A00 = -1;
                    QP5 qp5 = c53556QNw.A03;
                    if (qp5 != null) {
                        qp5.A00();
                    }
                    C8F9 c8f9 = c53556QNw.A01;
                    if (c8f9.A00.isEmpty()) {
                        return;
                    }
                    C53958Qju.A00(new RR3(c53556QNw, c8f9.A00));
                }
            } finally {
                reentrantLock.unlock();
            }
        } catch (Throwable th) {
            reentrantLock = qpk.A01;
            throw th;
        }
    }
}
