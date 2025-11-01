package p000X;

import com.facebook.common.dextricks.OdexSchemeArtXdex;
import java.io.InterruptedIOException;

/* renamed from: X.Rah */
/* loaded from: classes10.dex */
public final class C55126Rah implements InterfaceC56201Ry2 {
    public boolean A00;
    public boolean A01;
    public final C5MX A02 = new C5MX();
    public final /* synthetic */ C53781Qb3 A03;

    public C55126Rah(C53781Qb3 c53781Qb3) {
        this.A03 = c53781Qb3;
    }

    /* JADX WARN: Code restructure failed: missing block: B:112:0x0072, code lost:
    
        r1 = p000X.AbstractC50863Ofy.A09(r2, r5);
        r10 = r8.A0H;
        r9 = java.lang.Math.min(r1, r10.A00);
        r0 = r9;
        r8.A03 = r5 - r0;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A00(boolean z) {
        C55494Rio c55494Rio;
        C5MX c5mx;
        long jMin;
        boolean z2;
        RJU rju;
        int iMin;
        long j;
        boolean z3;
        C53781Qb3 c53781Qb3 = this.A03;
        synchronized (c53781Qb3) {
            c55494Rio = c53781Qb3.A0B;
            c55494Rio.A07();
            while (c53781Qb3.A00 <= 0 && !this.A01 && !this.A00 && c53781Qb3.A03 == null) {
                try {
                    try {
                        c53781Qb3.wait();
                    } catch (InterruptedException unused) {
                        AnonymousClass001.A16();
                        throw new InterruptedIOException();
                    }
                } finally {
                }
            }
            c55494Rio.A0A();
            c53781Qb3.A03();
            long j2 = c53781Qb3.A00;
            c5mx = this.A02;
            jMin = Math.min(j2, c5mx.A00);
            c53781Qb3.A00 = j2 - jMin;
        }
        c55494Rio.A07();
        if (z) {
            try {
                z2 = jMin == c5mx.A00;
            } finally {
            }
        }
        RJX rjx = c53781Qb3.A07;
        int i = c53781Qb3.A05;
        if (jMin == 0) {
            rjx.A0H.A04(c5mx, i, 0, z2);
        } else {
            while (jMin > 0) {
                synchronized (rjx) {
                    while (true) {
                        try {
                            long j3 = rjx.A03;
                            if (j3 > 0) {
                                break;
                            } else {
                                if (!AbstractC50863Ofy.A1U(rjx.A0B, i)) {
                                    throw AnonymousClass001.A0H("stream closed");
                                }
                                rjx.wait();
                            }
                        } catch (InterruptedException unused2) {
                            AnonymousClass001.A16();
                            throw new InterruptedIOException();
                        }
                    }
                }
                jMin -= j;
                if (z2) {
                    z3 = true;
                    if (jMin != 0) {
                        z3 = false;
                    }
                }
                rju.A04(c5mx, i, iMin, z3);
            }
        }
    }

    @Override // p000X.InterfaceC56201Ry2
    public C5MT DEx() {
        return this.A03.A0B;
    }

    @Override // p000X.InterfaceC56201Ry2
    public void DM8(C5MX c5mx, long j) {
        C5MX c5mx2 = this.A02;
        c5mx2.DM8(c5mx, j);
        while (c5mx2.A00 >= OdexSchemeArtXdex.STATE_DO_PERIODIC_PGO_COMP_NEEDED) {
            A00(false);
        }
    }

    @Override // p000X.InterfaceC56201Ry2, java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public void close() {
        C53781Qb3 c53781Qb3 = this.A03;
        synchronized (c53781Qb3) {
            if (this.A00) {
                return;
            }
            if (!c53781Qb3.A08.A01) {
                C5MX c5mx = this.A02;
                if (c5mx.A00 <= 0) {
                    RJX rjx = c53781Qb3.A07;
                    rjx.A0H.A04(null, c53781Qb3.A05, 0, true);
                } else {
                    while (c5mx.A00 > 0) {
                        A00(true);
                    }
                }
            }
            synchronized (c53781Qb3) {
                this.A00 = true;
            }
            c53781Qb3.A07.A0H.A01();
            c53781Qb3.A02();
        }
    }

    @Override // p000X.InterfaceC56201Ry2, java.io.Flushable
    public void flush() {
        C53781Qb3 c53781Qb3 = this.A03;
        synchronized (c53781Qb3) {
            c53781Qb3.A03();
        }
        while (this.A02.A00 > 0) {
            A00(false);
            c53781Qb3.A07.A0H.A01();
        }
    }
}
