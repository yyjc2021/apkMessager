package p000X;

import java.io.EOFException;
import java.io.InterruptedIOException;

/* renamed from: X.QNo */
/* loaded from: classes10.dex */
public final class C53549QNo {
    public boolean A01;
    public final QQ2 A03 = new QQ2();
    public final C6OJ A02 = new C6OJ(new byte[65025], 0);
    public int A00 = -1;

    public boolean A00(InterfaceC56107Rw7 interfaceC56107Rw7) throws InterruptedIOException {
        QQ2 qq2;
        int i;
        int i2;
        AbstractC116205dI.A06(AnonymousClass001.A1S(interfaceC56107Rw7));
        if (this.A01) {
            this.A01 = false;
            this.A02.A0V(0);
        }
        while (!this.A01) {
            int i3 = this.A00;
            if (i3 < 0) {
                QQ2 qq22 = this.A03;
                if (qq22.A00(interfaceC56107Rw7, -1L) && qq22.A01(interfaceC56107Rw7, true)) {
                    int i4 = qq22.A01;
                    if ((qq22.A03 & 1) == 1 && this.A02.A00 == 0) {
                        int i5 = 0;
                        i3 = 0;
                        do {
                            int i6 = i3;
                            if (i3 >= qq22.A02) {
                                break;
                            }
                            i3++;
                            i2 = qq22.A05[i6];
                            i5 += i2;
                        } while (i2 == 255);
                        i4 += i5;
                    } else {
                        i3 = 0;
                    }
                    try {
                        ((C6OG) interfaceC56107Rw7).DB6(i4, false);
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
                qq2 = this.A03;
                if (i9 >= qq2.A02) {
                    break;
                }
                int i10 = i8;
                i8++;
                i = qq2.A05[i10 + i3];
                i7 += i;
            } while (i == 255);
            int i11 = i3 + i8;
            if (i7 > 0) {
                C6OJ c6oj = this.A02;
                c6oj.A0U(c6oj.A00 + i7);
                interfaceC56107Rw7.readFully(c6oj.A02, c6oj.A00, i7);
                c6oj.A0W(c6oj.A00 + i7);
                this.A01 = AbstractC93754aD.A1U(qq2.A05[i11 - 1], 255);
            }
            if (i11 == qq2.A02) {
                i11 = -1;
            }
            this.A00 = i11;
        }
        return true;
    }
}
