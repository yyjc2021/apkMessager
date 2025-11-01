package p000X;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Pair;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class P35 extends AbstractC54465R6y implements InterfaceC56157Rww {
    public static volatile QP4 A01;
    public final Handler A00;

    public P35(InterfaceC56103Rvt interfaceC56103Rvt) {
        super.A00 = interfaceC56103Rvt;
        this.A00 = AnonymousClass001.A09();
    }

    public static R5U A00(Context context, QMV qmv) {
        R5U r5u = new R5U(context, new QWL(qmv));
        r5u.A02(new P35(r5u));
        return r5u;
    }

    public static QP4 A01() {
        QP4 qp4;
        if (A01 != null) {
            return A01;
        }
        synchronized (QP4.class) {
            if (A01 == null) {
                A01 = new QP4();
            }
            qp4 = A01;
        }
        return qp4;
    }

    @Override // p000X.InterfaceC56157Rww
    public Handler Aqv(String str) {
        Pair pair;
        HashMap map = A01().A00;
        synchronized (map) {
            pair = (Pair) map.get(str);
        }
        if (pair != null) {
            return (Handler) pair.second;
        }
        throw AbstractC10760Rg.A04("Handler not found: ", str);
    }

    @Override // p000X.InterfaceC55689Rmq
    public Q6E Aut() {
        return InterfaceC56157Rww.A00;
    }

    @Override // p000X.InterfaceC56157Rww
    public void CkZ(String str) {
        Pair pair;
        QP4 qp4A01 = A01();
        synchronized (qp4A01) {
            HashMap map = qp4A01.A00;
            synchronized (map) {
                pair = (Pair) map.remove(str);
            }
            if (pair != null) {
                HandlerThread handlerThread = (HandlerThread) pair.first;
                handlerThread.quitSafely();
                Thread threadCurrentThread = Thread.currentThread();
                if (!handlerThread.equals(threadCurrentThread)) {
                    try {
                        handlerThread.join(1000L);
                    } catch (InterruptedException unused) {
                        threadCurrentThread.interrupt();
                    }
                }
            }
        }
    }

    public P35() {
        this(new C174338Ca());
    }
}
