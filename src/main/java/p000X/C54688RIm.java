package p000X;

import java.io.EOFException;
import java.io.IOException;

/* renamed from: X.RIm, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54688RIm implements InterfaceC55893Rru {
    public int A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public long A05;
    public long A06;
    public long A07;
    public long A08;
    public QQ5 A09;
    public QQG A0A;
    public long A0B;

    @Override // p000X.InterfaceC55893Rru
    public /* bridge */ /* synthetic */ InterfaceC55891Rrs ALm() {
        if (this.A08 != 0) {
            return new RIN(this);
        }
        return null;
    }

    @Override // p000X.InterfaceC55893Rru
    public long Ckl(InterfaceC56108Rw8 interfaceC56108Rw8) throws IOException {
        long j;
        long jMax;
        int i = this.A00;
        if (i == 0) {
            long jB6d = interfaceC56108Rw8.B6d();
            this.A0B = jB6d;
            this.A00 = 1;
            long j2 = this.A03 - 65307;
            if (j2 > jB6d) {
                return j2;
            }
        } else if (i != 1) {
            if (i == 2) {
                long j3 = this.A05;
                long j4 = this.A01;
                if (j3 != j4) {
                    long jB6d2 = interfaceC56108Rw8.B6d();
                    QQ5 qq5 = this.A09;
                    if (qq5.A00(interfaceC56108Rw8, j4)) {
                        qq5.A01(interfaceC56108Rw8, false);
                        interfaceC56108Rw8.Cs1();
                        long j5 = this.A07;
                        long j6 = qq5.A04;
                        long j7 = j5 - j6;
                        int i2 = qq5.A01 + qq5.A00;
                        if (0 > j7 || j7 >= 72000) {
                            if (j7 < 0) {
                                this.A01 = jB6d2;
                                this.A02 = j6;
                            } else {
                                this.A05 = interfaceC56108Rw8.B6d() + i2;
                                this.A06 = j6;
                            }
                            long j8 = this.A01;
                            jMax = this.A05;
                            long j9 = j8 - jMax;
                            if (j9 < 100000) {
                                this.A01 = jMax;
                            } else {
                                jMax = Math.max(jMax, Math.min((interfaceC56108Rw8.B6d() - (i2 * (j7 <= 0 ? 2L : 1L))) + ((j7 * j9) / (this.A02 - this.A06)), j8 - 1));
                            }
                        }
                    } else {
                        jMax = this.A05;
                        if (jMax == jB6d2) {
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
                QQ5 qq52 = this.A09;
                qq52.A00(interfaceC56108Rw8, -1L);
                qq52.A01(interfaceC56108Rw8, false);
                if (qq52.A04 > this.A07) {
                    interfaceC56108Rw8.Cs1();
                    this.A00 = 4;
                    return -(this.A06 + 2);
                }
                interfaceC56108Rw8.DB5(qq52.A01 + qq52.A00);
                this.A05 = interfaceC56108Rw8.B6d();
                this.A06 = qq52.A04;
            }
        }
        QQ5 qq53 = this.A09;
        qq53.A03 = 0;
        qq53.A04 = 0L;
        qq53.A02 = 0;
        qq53.A01 = 0;
        qq53.A00 = 0;
        if (!qq53.A00(interfaceC56108Rw8, -1L)) {
            throw AbstractC50863Ofy.A0c();
        }
        qq53.A01(interfaceC56108Rw8, false);
        interfaceC56108Rw8.DB5(qq53.A01 + qq53.A00);
        while (true) {
            j = qq53.A04;
            if ((qq53.A03 & 4) == 4 || !qq53.A00(interfaceC56108Rw8, -1L) || interfaceC56108Rw8.B6d() >= this.A03 || !qq53.A01(interfaceC56108Rw8, true)) {
                break;
            }
            try {
                interfaceC56108Rw8.DB5(qq53.A01 + qq53.A00);
            } catch (EOFException unused) {
            }
        }
        this.A08 = j;
        this.A00 = 4;
        return this.A0B;
    }

    @Override // p000X.InterfaceC55893Rru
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
