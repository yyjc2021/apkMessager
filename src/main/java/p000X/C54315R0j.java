package p000X;

import java.io.EOFException;
import java.io.IOException;

/* renamed from: X.R0j, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54315R0j implements InterfaceC55854Rr6 {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public QQ2 A09;
    public QQF A0A;
    public long A0B;

    @Override // p000X.InterfaceC55854Rr6
    public /* bridge */ /* synthetic */ InterfaceC164077lX ALk() {
        if (this.A08 != 0) {
            return new R0Z(this);
        }
        return null;
    }

    @Override // p000X.InterfaceC55854Rr6
    public long Ckj(InterfaceC56107Rw7 interfaceC56107Rw7) throws IOException {
        long j;
        long jMax;
        int i = this.A00;
        if (i == 0) {
            long j2 = ((C6OG) interfaceC56107Rw7).A02;
            this.A0B = j2;
            this.A00 = 1;
            long j3 = this.A03 - 65307;
            if (j3 > j2) {
                return j3;
            }
        } else if (i != 1) {
            if (i == 2) {
                long j4 = this.A05;
                long j5 = this.A01;
                if (j4 != j5) {
                    C6OG c6og = (C6OG) interfaceC56107Rw7;
                    long j6 = c6og.A02;
                    QQ2 qq2 = this.A09;
                    if (qq2.A00(interfaceC56107Rw7, j5)) {
                        qq2.A01(interfaceC56107Rw7, false);
                        c6og.A01 = 0;
                        long j7 = this.A07;
                        long j8 = qq2.A04;
                        long j9 = j7 - j8;
                        int i2 = qq2.A01 + qq2.A00;
                        if (0 > j9 || j9 >= 72000) {
                            if (j9 < 0) {
                                this.A01 = j6;
                                this.A02 = j8;
                            } else {
                                this.A05 = c6og.A02 + i2;
                                this.A06 = j8;
                            }
                            long j10 = this.A01;
                            jMax = this.A05;
                            long j11 = j10 - jMax;
                            if (j11 < 100000) {
                                this.A01 = jMax;
                            } else {
                                jMax = Math.max(jMax, Math.min((c6og.A02 - (i2 * (j9 <= 0 ? 2L : 1L))) + ((j9 * j11) / (this.A02 - this.A06)), j10 - 1));
                            }
                        }
                    } else {
                        jMax = this.A05;
                        if (jMax == j6) {
                            throw AnonymousClass001.A0H("No ogg page can be found.");
                        }
                    }
                    if (jMax != -1) {
                        return jMax;
                    }
                }
                this.A00 = 3;
            } else if (i != 3) {
                return -1L;
            }
            while (true) {
                QQ2 qq22 = this.A09;
                qq22.A00(interfaceC56107Rw7, -1L);
                qq22.A01(interfaceC56107Rw7, false);
                if (qq22.A04 > this.A07) {
                    ((C6OG) interfaceC56107Rw7).A01 = 0;
                    this.A00 = 4;
                    return -(this.A06 + 2);
                }
                C6OG c6og2 = (C6OG) interfaceC56107Rw7;
                c6og2.DB6(qq22.A01 + qq22.A00, false);
                this.A05 = c6og2.A02;
                this.A06 = qq22.A04;
            }
        }
        QQ2 qq23 = this.A09;
        qq23.A03 = 0;
        qq23.A04 = 0L;
        qq23.A02 = 0;
        qq23.A01 = 0;
        qq23.A00 = 0;
        if (!qq23.A00(interfaceC56107Rw7, -1L)) {
            throw AbstractC50863Ofy.A0c();
        }
        qq23.A01(interfaceC56107Rw7, false);
        C6OG c6og3 = (C6OG) interfaceC56107Rw7;
        c6og3.DB6(qq23.A01 + qq23.A00, false);
        while (true) {
            j = qq23.A04;
            if ((qq23.A03 & 4) == 4 || !qq23.A00(interfaceC56107Rw7, -1L) || c6og3.A02 >= this.A03 || !qq23.A01(interfaceC56107Rw7, true)) {
                break;
            }
            try {
                c6og3.DB6(qq23.A01 + qq23.A00, false);
            } catch (EOFException unused) {
            }
        }
        this.A08 = j;
        this.A00 = 4;
        return this.A0B;
    }

    @Override // p000X.InterfaceC55854Rr6
    public void DCk(long j) {
        long j2 = this.A08;
        this.A07 = Math.max(0L, Math.min(j, j2 - 1));
        this.A00 = 2;
        this.A05 = this.A04;
        this.A01 = this.A03;
        this.A06 = 0L;
        this.A02 = j2;
    }
}
