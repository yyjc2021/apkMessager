package p000X;

import androidx.media3.common.util.Util;

/* loaded from: classes10.dex */
public final class RJH implements InterfaceC55894Rrv {
    public int A00;
    public int A01;
    public boolean A02;
    public boolean A03;
    public final C6OJ A04 = AbstractC50863Ofy.A0R(32);
    public final InterfaceC55844Rqr A05;

    public RJH(InterfaceC55844Rqr interfaceC55844Rqr) {
        this.A05 = interfaceC55844Rqr;
    }

    @Override // p000X.InterfaceC55894Rrv
    public void AHu(C6OJ c6oj, int i) {
        boolean z;
        int iA0B;
        if ((i & 1) != 0) {
            z = true;
            iA0B = c6oj.A01 + c6oj.A0B();
        } else {
            z = false;
            iA0B = -1;
        }
        if (this.A03) {
            if (!z) {
                return;
            }
            this.A03 = false;
            c6oj.A0X(iA0B);
            this.A00 = 0;
        }
        while (true) {
            int iA05 = c6oj.A05();
            if (iA05 <= 0) {
                return;
            }
            int i2 = this.A00;
            if (i2 < 3) {
                if (i2 == 0) {
                    int iA0B2 = c6oj.A0B();
                    c6oj.A0X(c6oj.A01 - 1);
                    if (iA0B2 == 255) {
                        break;
                    }
                }
                int iA052 = c6oj.A05();
                int i3 = this.A00;
                int iMin = Math.min(iA052, 3 - i3);
                C6OJ c6oj2 = this.A04;
                c6oj.A0a(c6oj2.A02, i3, iMin);
                int i4 = this.A00 + iMin;
                this.A00 = i4;
                if (i4 == 3) {
                    c6oj2.A0X(0);
                    c6oj2.A0W(3);
                    int iA0B3 = AbstractC50863Ofy.A0B(c6oj2, 1);
                    int iA0B4 = c6oj2.A0B();
                    this.A02 = AnonymousClass001.A1N(iA0B3 & 128);
                    int i5 = (((iA0B3 & 15) << 8) | iA0B4) + 3;
                    this.A01 = i5;
                    int length = c6oj2.A02.length;
                    if (length < i5) {
                        c6oj2.A0U(Math.min(4098, Math.max(i5, length * 2)));
                    }
                }
            } else {
                int iA07 = AbstractC50863Ofy.A07(this.A01, i2, iA05);
                C6OJ c6oj3 = this.A04;
                c6oj.A0a(c6oj3.A02, i2, iA07);
                int i6 = this.A00 + iA07;
                this.A00 = i6;
                int i7 = this.A01;
                if (i6 != i7) {
                    continue;
                } else {
                    if (this.A02) {
                        byte[] bArr = c6oj3.A02;
                        int i8 = -1;
                        for (int i9 = 0; i9 < i7; i9++) {
                            i8 = Util.A09[((i8 >>> 24) ^ (bArr[i9] & 255)) & 255] ^ (i8 << 8);
                        }
                        if (i8 != 0) {
                            break;
                        } else {
                            c6oj3.A0W(i7 - 4);
                        }
                    } else {
                        c6oj3.A0W(i7);
                    }
                    c6oj3.A0X(0);
                    this.A05.AHt(c6oj3);
                    this.A00 = 0;
                }
            }
        }
        this.A03 = true;
    }

    @Override // p000X.InterfaceC55894Rrv
    public void BTE(QS1 qs1, InterfaceC56085Rva interfaceC56085Rva, C53979QkH c53979QkH) {
        this.A05.BTE(qs1, interfaceC56085Rva, c53979QkH);
        this.A03 = true;
    }

    @Override // p000X.InterfaceC55894Rrv
    public void CuS() {
        this.A03 = true;
    }
}
