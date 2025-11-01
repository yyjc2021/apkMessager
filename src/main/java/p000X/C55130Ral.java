package p000X;

import java.io.InterruptedIOException;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: X.Ral */
/* loaded from: classes10.dex */
public final class C55130Ral implements InterfaceC56200Ry1 {
    public Qm5 A00;
    public boolean A01;
    public boolean A02;
    public final long A03;
    public final /* synthetic */ C53781Qb3 A06;
    public final C5MX A05 = new C5MX();
    public final C5MX A04 = new C5MX();

    public C55130Ral(C53781Qb3 c53781Qb3, long j) {
        this.A06 = c53781Qb3;
        this.A03 = j;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0097  */
    @Override // p000X.InterfaceC56200Ry1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Ckm(C5MX c5mx, long j) throws Throwable {
        Throwable c52148Pcz;
        long jCkm;
        if (j < 0) {
            throw AbstractC93754aD.A0k("byteCount < 0: ", j);
        }
        while (true) {
            C53781Qb3 c53781Qb3 = this.A06;
            synchronized (c53781Qb3) {
                C55494Rio c55494Rio = c53781Qb3.A0A;
                c55494Rio.A07();
                try {
                    PfW pfW = c53781Qb3.A03;
                    if (pfW != null) {
                        c52148Pcz = c53781Qb3.A02;
                        if (c52148Pcz == null) {
                            c52148Pcz = new C52148Pcz(pfW);
                        }
                    } else {
                        c52148Pcz = null;
                    }
                    if (this.A01) {
                        throw AnonymousClass001.A0H("stream closed");
                    }
                    C5MX c5mx2 = this.A04;
                    long j2 = c5mx2.A00;
                    if (j2 > 0) {
                        jCkm = c5mx2.Ckm(c5mx, Math.min(j, j2));
                        long j3 = c53781Qb3.A01 + jCkm;
                        c53781Qb3.A01 = j3;
                        if (c52148Pcz == null) {
                            RJX rjx = c53781Qb3.A07;
                            if (j3 >= rjx.A0J.A00() / 2) {
                                int i = c53781Qb3.A05;
                                try {
                                    rjx.A0E.execute(new C55475RiV(rjx, new Object[]{rjx.A09, Integer.valueOf(i)}, i, j3));
                                } catch (RejectedExecutionException unused) {
                                }
                                c53781Qb3.A01 = 0L;
                            }
                        }
                    } else {
                        if (this.A02 || c52148Pcz != null) {
                            break;
                        }
                        try {
                            c53781Qb3.wait();
                        } catch (InterruptedException unused2) {
                            AnonymousClass001.A16();
                            throw new InterruptedIOException();
                        }
                    }
                } finally {
                    c55494Rio.A0A();
                }
            }
            if (jCkm == -1) {
                c53781Qb3.A07.A04(jCkm);
                return jCkm;
            }
            if (c52148Pcz == null) {
                return -1L;
            }
            throw c52148Pcz;
        }
        jCkm = -1;
        if (jCkm == -1) {
        }
    }

    @Override // p000X.InterfaceC56200Ry1
    public C5MT DEx() {
        return this.A06.A0A;
    }

    @Override // p000X.InterfaceC56200Ry1, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        long j;
        C53781Qb3 c53781Qb3 = this.A06;
        synchronized (c53781Qb3) {
            this.A01 = true;
            C5MX c5mx = this.A04;
            j = c5mx.A00;
            c5mx.A0A();
            c53781Qb3.notifyAll();
        }
        if (j > 0) {
            c53781Qb3.A07.A04(j);
        }
        c53781Qb3.A02();
    }
}
