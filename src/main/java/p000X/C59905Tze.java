package p000X;

import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.Tze, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59905Tze extends AtomicInteger implements UAb, InterfaceC60122U8z {
    public static final long serialVersionUID = -6951100001833242599L;
    public volatile boolean active;
    public final int bufferSize;
    public volatile boolean cancelled;
    public volatile boolean done;
    public final UAb downstream;
    public final C59908Tzh error = new C59908Tzh();
    public final U7B mapper;
    public final C59909Tzi observer;
    public UAO queue;
    public int sourceMode;
    public final boolean tillTheEnd;
    public InterfaceC60122U8z upstream;

    public C59905Tze(UAb uAb, U7B u7b, int i, boolean z) {
        this.downstream = uAb;
        this.mapper = u7b;
        this.bufferSize = i;
        this.tillTheEnd = z;
        C59909Tzi c59909Tzi = new C59909Tzi();
        c59909Tzi.downstream = uAb;
        c59909Tzi.parent = this;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.observer = c59909Tzi;
    }

    public void A00() {
        Object objPoll;
        Throwable th;
        if (getAndIncrement() != 0) {
            return;
        }
        UAb uAb = this.downstream;
        UAO uao = this.queue;
        C59908Tzh c59908Tzh = this.error;
        while (true) {
            if (!this.active) {
                if (!this.cancelled) {
                    if (!this.tillTheEnd && c59908Tzh.get() != null) {
                        uao.clear();
                        this.cancelled = true;
                        break;
                    }
                    boolean z = this.done;
                    try {
                        objPoll = uao.poll();
                        boolean zA1T = AnonymousClass001.A1T(objPoll);
                        if (z) {
                            if (zA1T) {
                                this.cancelled = true;
                                Throwable th2 = TKI.A00;
                                th = (Throwable) c59908Tzh.get();
                                if (th != th2) {
                                    th = (Throwable) c59908Tzh.getAndSet(th2);
                                }
                                if (th == null) {
                                    uAb.BwM();
                                    return;
                                }
                            }
                        } else if (zA1T) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        AbstractC47457MiR.A00(th);
                        this.cancelled = true;
                        this.upstream.dispose();
                    }
                    try {
                        try {
                            Object objCall = new CallableC56301Rzt(C0w1.A02("EligibilityEngine", new CallableC56303Rzv(objPoll, this.mapper, 2), 0)).call();
                            if (objCall != null && !this.cancelled) {
                                uAb.CHa(objCall);
                            }
                        } catch (Throwable th4) {
                            AbstractC47457MiR.A00(th4);
                            TKI.A00(th4, c59908Tzh);
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        AbstractC47457MiR.A00(th);
                        this.cancelled = true;
                        this.upstream.dispose();
                        uao.clear();
                        TKI.A00(th, c59908Tzh);
                        Throwable th6 = TKI.A00;
                        th = (Throwable) c59908Tzh.get();
                        if (th != th6) {
                            th = (Throwable) c59908Tzh.getAndSet(th6);
                        }
                        uAb.onError(th);
                        return;
                    }
                } else {
                    uao.clear();
                    return;
                }
            }
            if (decrementAndGet() == 0) {
                return;
            }
        }
    }

    @Override // p000X.UAb
    public void BwM() {
        this.done = true;
        A00();
    }

    @Override // p000X.UAb
    public void CHa(Object obj) {
        if (this.sourceMode == 0) {
            this.queue.Bn4(obj);
        }
        A00();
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
                this.sourceMode = iCrM;
                c56297Rzp = interfaceC60208UDn;
                if (iCrM == 1) {
                    this.queue = interfaceC60208UDn;
                    this.done = true;
                    this.downstream.CXY(this);
                    A00();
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
        this.cancelled = true;
        this.upstream.dispose();
        EnumC56292Rzk.A01(this.observer);
    }

    @Override // p000X.UAb
    public void onError(Throwable th) {
        if (!TKI.A00(th, this.error)) {
            AbstractC57730SuB.A00(th);
        } else {
            this.done = true;
            A00();
        }
    }
}
