package p000X;

import java.io.EOFException;

/* loaded from: classes10.dex */
public final class QO4 {
    public boolean A01;
    public final QQ5 A03 = new QQ5();
    public final C6OJ A02 = new C6OJ(new byte[65025], 0);
    public int A00 = -1;

    public boolean A00(InterfaceC56108Rw8 interfaceC56108Rw8) {
        QQ5 qq5;
        int i;
        int i2;
        AbstractC116205dI.A06(AnonymousClass001.A1S(interfaceC56108Rw8));
        if (this.A01) {
            this.A01 = false;
            this.A02.A0V(0);
        }
        while (!this.A01) {
            int i3 = this.A00;
            if (i3 < 0) {
                QQ5 qq52 = this.A03;
                if (qq52.A00(interfaceC56108Rw8, -1L) && qq52.A01(interfaceC56108Rw8, true)) {
                    int i4 = qq52.A01;
                    if ((qq52.A03 & 1) == 1 && this.A02.A00 == 0) {
                        int i5 = 0;
                        i3 = 0;
                        do {
                            int i6 = i3;
                            if (i3 >= qq52.A02) {
                                break;
                            }
                            i3++;
                            i2 = qq52.A05[i6];
                            i5 += i2;
                        } while (i2 == 255);
                        i4 += i5;
                    } else {
                        i3 = 0;
                    }
                    try {
                        interfaceC56108Rw8.DB5(i4);
                        this.A00 = i3;
                    } catch (EOFException unused) {
                    }
                }
                return false;
            }
            int i7 = 0;
            int i8 = 0;
            do {
                int i9 = i8 + i3;
                qq5 = this.A03;
                if (i9 >= qq5.A02) {
                    break;
                }
                int i10 = i8;
                i8++;
                i = qq5.A05[i10 + i3];
                i7 += i;
            } while (i == 255);
            int i11 = i3 + i8;
            if (i7 > 0) {
                C6OJ c6oj = this.A02;
                c6oj.A0U(c6oj.A00 + i7);
                interfaceC56108Rw8.readFully(c6oj.A02, c6oj.A00, i7);
                c6oj.A0W(c6oj.A00 + i7);
                this.A01 = AbstractC93754aD.A1U(qq5.A05[i11 - 1], 255);
            }
            if (i11 == qq5.A02) {
                i11 = -1;
            }
            this.A00 = i11;
        }
        return true;
    }
}
