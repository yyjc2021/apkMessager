package p000X;

import java.util.Arrays;
import java.util.Collections;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RJ4 implements InterfaceC55947Rt1 {
    public static final float[] A0C = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    public long A00;
    public C6OJ A01;
    public QOI A02;
    public C53601QQz A03;
    public C52827Pu6 A04;
    public String A05;
    public boolean[] A06;
    public long A07;
    public InterfaceC56102Rvs A08;
    public C52833PuC A09;
    public String A0A;
    public boolean A0B;

    /* JADX WARN: Removed duplicated region for block: B:119:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0207  */
    @Override // p000X.InterfaceC55947Rt1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AHt(C6OJ c6oj) {
        boolean z;
        int i;
        int i2;
        AbstractC116205dI.A02(this.A09);
        InterfaceC56102Rvs interfaceC56102Rvs = this.A08;
        AbstractC116205dI.A02(interfaceC56102Rvs);
        int i3 = c6oj.A01;
        int i4 = c6oj.A00;
        byte[] bArr = c6oj.A02;
        long j = this.A07;
        int iA05 = c6oj.A05();
        this.A07 = j + iA05;
        interfaceC56102Rvs.CtJ(c6oj, iA05);
        while (true) {
            int iA02 = AbstractC54069Qnd.A02(bArr, this.A06, i3, i4);
            if (iA02 == i4) {
                break;
            }
            int i5 = iA02 + 3;
            int i6 = c6oj.A02[i5] & 255;
            int i7 = iA02 - i3;
            int i8 = 0;
            if (!this.A0B) {
                if (i7 > 0) {
                    this.A02.A00(bArr, i3, iA02);
                } else {
                    i = -i7;
                    if (i7 >= 0) {
                    }
                    QOI qoi = this.A02;
                    i2 = qoi.A01;
                    if (i2 == 0) {
                        int i9 = 2;
                        if (i2 != 1) {
                            if (i2 != 2) {
                                i9 = 4;
                                if (i2 == 3) {
                                    if ((i6 & 240) == 32) {
                                        qoi.A02 = qoi.A00;
                                        qoi.A01 = i9;
                                    }
                                    AbstractC116545dq.A04("H263Reader", "Unexpected start code value");
                                    qoi.A03 = false;
                                    qoi.A00 = 0;
                                    qoi.A01 = 0;
                                } else if (i6 == 179 || i6 == 181) {
                                    qoi.A00 -= i;
                                    qoi.A03 = false;
                                    InterfaceC56102Rvs interfaceC56102Rvs2 = this.A08;
                                    int i10 = qoi.A02;
                                    String str = this.A0A;
                                    AbstractC116205dI.A01(str);
                                    String str2 = this.A05;
                                    byte[] bArrCopyOf = Arrays.copyOf(qoi.A04, qoi.A00);
                                    C133336Oj c133336Oj = new C133336Oj(bArrCopyOf);
                                    c133336Oj.A08(i10);
                                    c133336Oj.A08(4);
                                    c133336Oj.A05();
                                    if (AbstractC50865Og0.A1Z(c133336Oj, 8)) {
                                        c133336Oj.A07(4);
                                        c133336Oj.A07(3);
                                    }
                                    int iA03 = c133336Oj.A03(4);
                                    float f = 1.0f;
                                    if (iA03 == 15) {
                                        int iA032 = c133336Oj.A03(8);
                                        int iA033 = c133336Oj.A03(8);
                                        if (iA033 != 0) {
                                            f = iA032 / iA033;
                                        } else {
                                            AbstractC116545dq.A04("H263Reader", "Invalid aspect ratio");
                                        }
                                        if (c133336Oj.A0C()) {
                                            c133336Oj.A07(2);
                                            if (AbstractC50865Og0.A1Z(c133336Oj, 1)) {
                                                c133336Oj.A07(15);
                                                c133336Oj.A05();
                                                c133336Oj.A07(15);
                                                c133336Oj.A05();
                                                c133336Oj.A07(15);
                                                c133336Oj.A05();
                                                c133336Oj.A07(3);
                                                c133336Oj.A07(11);
                                                c133336Oj.A05();
                                                c133336Oj.A07(15);
                                                c133336Oj.A05();
                                            }
                                        }
                                        if (c133336Oj.A03(2) != 0) {
                                            AbstractC116545dq.A04("H263Reader", "Unhandled video object layer shape");
                                        }
                                        c133336Oj.A05();
                                        int iA034 = c133336Oj.A03(16);
                                        c133336Oj.A05();
                                        if (c133336Oj.A0C()) {
                                            if (iA034 == 0) {
                                                AbstractC116545dq.A04("H263Reader", "Invalid vop_increment_time_resolution");
                                            } else {
                                                int i11 = 0;
                                                for (int i12 = iA034 - 1; i12 > 0; i12 >>= 1) {
                                                    i11++;
                                                }
                                                c133336Oj.A07(i11);
                                            }
                                        }
                                        c133336Oj.A05();
                                        int iA035 = c133336Oj.A03(13);
                                        c133336Oj.A05();
                                        int iA036 = c133336Oj.A03(13);
                                        c133336Oj.A05();
                                        c133336Oj.A05();
                                        C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                                        c133136NoA0M.A0W = str;
                                        c133136NoA0M.A01(str2);
                                        c133136NoA0M.A02("video/mp4v-es");
                                        c133136NoA0M.A0O = iA035;
                                        c133136NoA0M.A0B = iA036;
                                        c133136NoA0M.A01 = f;
                                        c133136NoA0M.A0a = Collections.singletonList(bArrCopyOf);
                                        InterfaceC56102Rvs.A00(c133136NoA0M, interfaceC56102Rvs2);
                                        this.A0B = true;
                                    } else {
                                        float[] fArr = A0C;
                                        if (iA03 < 7) {
                                            f = fArr[iA03];
                                        }
                                        if (c133336Oj.A0C()) {
                                        }
                                        if (c133336Oj.A03(2) != 0) {
                                        }
                                        c133336Oj.A05();
                                        int iA0342 = c133336Oj.A03(16);
                                        c133336Oj.A05();
                                        if (c133336Oj.A0C()) {
                                        }
                                        c133336Oj.A05();
                                        int iA0352 = c133336Oj.A03(13);
                                        c133336Oj.A05();
                                        int iA0362 = c133336Oj.A03(13);
                                        c133336Oj.A05();
                                        c133336Oj.A05();
                                        C133136No c133136NoA0M2 = AbstractC50863Ofy.A0M();
                                        c133136NoA0M2.A0W = str;
                                        c133136NoA0M2.A01(str2);
                                        c133136NoA0M2.A02("video/mp4v-es");
                                        c133136NoA0M2.A0O = iA0352;
                                        c133136NoA0M2.A0B = iA0362;
                                        c133136NoA0M2.A01 = f;
                                        c133136NoA0M2.A0a = Collections.singletonList(bArrCopyOf);
                                        InterfaceC56102Rvs.A00(c133136NoA0M2, interfaceC56102Rvs2);
                                        this.A0B = true;
                                    }
                                }
                            } else if (i6 <= 31) {
                                qoi.A01 = 3;
                            } else {
                                AbstractC116545dq.A04("H263Reader", "Unexpected start code value");
                                qoi.A03 = false;
                                qoi.A00 = 0;
                                qoi.A01 = 0;
                            }
                        } else if (i6 == 181) {
                            qoi.A01 = i9;
                        }
                    } else if (i6 == 176) {
                        qoi.A01 = 1;
                        qoi.A03 = true;
                    }
                    qoi.A00(QOI.A05, 0, 3);
                }
                i = 0;
                QOI qoi2 = this.A02;
                i2 = qoi2.A01;
                if (i2 == 0) {
                }
                qoi2.A00(QOI.A05, 0, 3);
            }
            this.A09.A01(bArr, i3, iA02);
            C53601QQz c53601QQz = this.A03;
            if (c53601QQz != null) {
                if (i7 > 0) {
                    c53601QQz.A01(bArr, i3, iA02);
                } else {
                    i8 = -i7;
                }
                if (c53601QQz.A02(i8)) {
                    int iA01 = AbstractC54069Qnd.A01(c53601QQz.A03, c53601QQz.A00);
                    C6OJ c6oj2 = this.A01;
                    c6oj2.A0Z(c53601QQz.A03, iA01);
                    this.A04.A00(c6oj2, this.A00);
                }
                if (i6 == 178 && c6oj.A02[iA02 + 2] == 1) {
                    c53601QQz.A00(i6);
                }
            }
            int i13 = i4 - iA02;
            this.A09.A00(this.A07 - i13, i13, this.A0B);
            C52833PuC c52833PuC = this.A09;
            long j2 = this.A00;
            c52833PuC.A00 = i6;
            c52833PuC.A06 = false;
            boolean z2 = true;
            if (i6 != 182) {
                z = i6 == 179;
            }
            c52833PuC.A05 = z;
            if (i6 != 182) {
                z2 = false;
            }
            c52833PuC.A04 = z2;
            c52833PuC.A01 = 0;
            c52833PuC.A02 = j2;
            i3 = i5;
        }
        if (!this.A0B) {
            this.A02.A00(bArr, i3, i4);
        }
        this.A09.A01(bArr, i3, i4);
        C53601QQz c53601QQz2 = this.A03;
        if (c53601QQz2 != null) {
            c53601QQz2.A01(bArr, i3, i4);
        }
    }

    @Override // p000X.InterfaceC55947Rt1
    public void AM5(InterfaceC56085Rva interfaceC56085Rva, C53979QkH c53979QkH) {
        this.A0A = C53979QkH.A01(c53979QkH);
        C53979QkH.A02(c53979QkH);
        InterfaceC56102Rvs interfaceC56102RvsDFQ = interfaceC56085Rva.DFQ(c53979QkH.A00, 2);
        this.A08 = interfaceC56102RvsDFQ;
        C52833PuC c52833PuC = new C52833PuC();
        c52833PuC.A03 = interfaceC56102RvsDFQ;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A09 = c52833PuC;
        C52827Pu6 c52827Pu6 = this.A04;
        if (c52827Pu6 != null) {
            c52827Pu6.A01(interfaceC56085Rva, c53979QkH);
        }
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgN(boolean z) {
        C52833PuC c52833PuC = this.A09;
        AbstractC116205dI.A02(c52833PuC);
        if (z) {
            c52833PuC.A00(this.A07, 0, this.A0B);
            C52833PuC c52833PuC2 = this.A09;
            c52833PuC2.A05 = false;
            c52833PuC2.A04 = false;
            c52833PuC2.A06 = false;
            c52833PuC2.A00 = -1;
        }
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgO(long j, int i) {
        this.A00 = j;
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CuS() {
        boolean[] zArr = this.A06;
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
        QOI qoi = this.A02;
        qoi.A03 = false;
        qoi.A00 = 0;
        qoi.A01 = 0;
        C52833PuC c52833PuC = this.A09;
        if (c52833PuC != null) {
            c52833PuC.A05 = false;
            c52833PuC.A04 = false;
            c52833PuC.A06 = false;
            c52833PuC.A00 = -1;
        }
        C53601QQz c53601QQz = this.A03;
        if (c53601QQz != null) {
            c53601QQz.A02 = false;
            c53601QQz.A01 = false;
        }
        this.A07 = 0L;
        this.A00 = -9223372036854775807L;
    }
}
