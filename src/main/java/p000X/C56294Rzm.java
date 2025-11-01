package p000X;

import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.Rzm, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56294Rzm extends AtomicInteger implements UAb, InterfaceC60122U8z {
    public static final long serialVersionUID = 8828587559905699186L;
    public volatile boolean active;
    public final int bufferSize;
    public volatile boolean disposed;
    public volatile boolean done;
    public final UAb downstream;
    public int fusionMode;
    public final C56295Rzn inner;
    public final U7B mapper;
    public UAO queue;
    public InterfaceC60122U8z upstream;

    public C56294Rzm(UAb uAb, U7B u7b, int i) {
        this.downstream = uAb;
        this.mapper = u7b;
        this.bufferSize = i;
        this.inner = new C56295Rzn(uAb, this);
    }

    public static void A00(C56294Rzm c56294Rzm) {
        if (c56294Rzm.getAndIncrement() != 0) {
            return;
        }
        while (!c56294Rzm.disposed) {
            if (!c56294Rzm.active) {
                boolean z = c56294Rzm.done;
                try {
                    Object objPoll = c56294Rzm.queue.poll();
                    boolean z2 = objPoll == null;
                    if (z) {
                        if (z2) {
                            c56294Rzm.disposed = true;
                            c56294Rzm.downstream.BwM();
                            return;
                        }
                    } else if (!z2) {
                    }
                    CallableC56301Rzt callableC56301Rzt = new CallableC56301Rzt(C0w1.A02("EligibilityEngine", new CallableC56303Rzv(objPoll, c56294Rzm.mapper, 2), 0));
                    c56294Rzm.active = true;
                    callableC56301Rzt.A00(c56294Rzm.inner);
                } catch (Throwable th) {
                    AbstractC47457MiR.A00(th);
                    c56294Rzm.dispose();
                    c56294Rzm.queue.clear();
                    c56294Rzm.downstream.onError(th);
                    return;
                }
            }
            if (c56294Rzm.decrementAndGet() == 0) {
                return;
            }
        }
        c56294Rzm.queue.clear();
    }

    @Override // p000X.UAb
    public void BwM() {
        if (this.done) {
            return;
        }
        this.done = true;
        A00(this);
    }

    @Override // p000X.UAb
    public void CHa(Object obj) {
        if (this.done) {
            return;
        }
        if (this.fusionMode == 0) {
            this.queue.Bn4(obj);
        }
        A00(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.UAb
    public void CXY(InterfaceC60122U8z interfaceC60122U8z) {
        C56297Rzp c56297Rzp;
        if (EnumC56292Rzk.A02(this.upstream, interfaceC60122U8z)) {
            this.upstream = interfaceC60122U8z;
            if (interfaceC60122U8z instanceof InterfaceC60207UDm) {
                InterfaceC60208UDn interfaceC60208UDn = (InterfaceC60208UDn) interfaceC60122U8z;
                int iCrM = interfaceC60208UDn.CrM();
                this.fusionMode = iCrM;
                c56297Rzp = interfaceC60208UDn;
                if (iCrM == 1) {
                    this.queue = interfaceC60208UDn;
                    this.done = true;
                    this.downstream.CXY(this);
                    A00(this);
                    return;
                }
            } else {
                c56297Rzp = new C56297Rzp(this.bufferSize);
            }
            this.queue = c56297Rzp;
            this.downstream.CXY(this);
        }
    }

    @Override // p000X.InterfaceC60122U8z
    public void dispose() {
        this.disposed = true;
        EnumC56292Rzk.A01(this.inner);
        this.upstream.dispose();
        if (getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    @Override // p000X.UAb
    public void onError(Throwable th) {
        if (this.done) {
            AbstractC57730SuB.A00(th);
            return;
        }
        this.done = true;
        dispose();
        this.downstream.onError(th);
    }
}
