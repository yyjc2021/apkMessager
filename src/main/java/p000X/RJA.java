package p000X;

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class RJA implements InterfaceC55947Rt1 {
    public static final double[] A0H = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    public long A00;
    public long A01;
    public long A02;
    public long A03;
    public long A04;
    public InterfaceC56102Rvs A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final C6OJ A0B;
    public final QO8 A0C;
    public final C53601QQz A0D;
    public final C52827Pu6 A0E;
    public final String A0F;
    public final boolean[] A0G = new boolean[4];

    public RJA(C52827Pu6 c52827Pu6, String str) {
        C6OJ c6ojA0Q;
        this.A0E = c52827Pu6;
        this.A0F = str;
        QO8 qo8 = new QO8();
        qo8.A03 = new byte[128];
        this.A0C = qo8;
        if (c52827Pu6 != null) {
            this.A0D = new C53601QQz(178);
            c6ojA0Q = AbstractC50863Ofy.A0Q();
        } else {
            c6ojA0Q = null;
            this.A0D = null;
        }
        this.A0B = c6ojA0Q;
        this.A01 = -9223372036854775807L;
        this.A03 = -9223372036854775807L;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x01d6  */
    @Override // p000X.InterfaceC55947Rt1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AHt(C6OJ c6oj) {
        int i;
        int i2;
        QO8 qo8;
        float f;
        int i3;
        float f2;
        int i4;
        long j;
        InterfaceC56102Rvs interfaceC56102Rvs = this.A05;
        AbstractC116205dI.A02(interfaceC56102Rvs);
        int i5 = c6oj.A01;
        int i6 = c6oj.A00;
        byte[] bArr = c6oj.A02;
        long j2 = this.A04;
        int iA05 = c6oj.A05();
        this.A04 = j2 + iA05;
        interfaceC56102Rvs.CtJ(c6oj, iA05);
        while (true) {
            int iA02 = AbstractC54069Qnd.A02(bArr, this.A0G, i5, i6);
            if (iA02 == i6) {
                break;
            }
            int i7 = iA02 + 3;
            int i8 = c6oj.A02[i7] & 255;
            int i9 = iA02 - i5;
            if (!this.A07) {
                if (i9 > 0) {
                    this.A0C.A00(bArr, i5, iA02);
                } else {
                    i2 = -i9;
                    if (i9 >= 0) {
                    }
                    qo8 = this.A0C;
                    if (!qo8.A02) {
                        int i10 = qo8.A00 - i2;
                        qo8.A00 = i10;
                        if (qo8.A01 == 0 && i8 == 181) {
                            qo8.A01 = i10;
                        } else {
                            qo8.A02 = false;
                            String str = this.A06;
                            AbstractC116205dI.A01(str);
                            String str2 = this.A0F;
                            byte[] bArrCopyOf = Arrays.copyOf(qo8.A03, qo8.A00);
                            int i11 = bArrCopyOf[4] & 255;
                            int i12 = bArrCopyOf[5] & 255;
                            int i13 = (i11 << 4) | (i12 >> 4);
                            int i14 = ((i12 & 15) << 8) | (bArrCopyOf[6] & 255);
                            int i15 = (bArrCopyOf[7] & 240) >> 4;
                            if (i15 == 2) {
                                f = i14 * 4;
                                i3 = i13 * 3;
                            } else if (i15 == 3) {
                                f = i14 * 16;
                                i3 = i13 * 9;
                            } else if (i15 != 4) {
                                f2 = 1.0f;
                                C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                                c133136NoA0M.A0W = str;
                                c133136NoA0M.A01(str2);
                                c133136NoA0M.A02("video/mpeg2");
                                c133136NoA0M.A0O = i13;
                                c133136NoA0M.A0B = i14;
                                c133136NoA0M.A01 = f2;
                                c133136NoA0M.A0a = Collections.singletonList(bArrCopyOf);
                                C132756Mc c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M);
                                i4 = (bArrCopyOf[7] & 15) - 1;
                                if (i4 < 0) {
                                    double[] dArr = A0H;
                                    if (i4 < 8) {
                                        double d = dArr[i4];
                                        byte b = bArrCopyOf[qo8.A01 + 9];
                                        int i16 = (b & 96) >> 5;
                                        if (i16 != (b & 31)) {
                                            d *= (i16 + 1.0d) / (r12 + 1);
                                        }
                                        j = (long) (1000000.0d / d);
                                    } else {
                                        j = 0;
                                    }
                                    Pair pairCreate = Pair.create(c132756McA0O, Long.valueOf(j));
                                    this.A05.AVT((C132756Mc) pairCreate.first);
                                    this.A00 = AnonymousClass001.A07(pairCreate.second);
                                    this.A07 = true;
                                }
                            } else {
                                f = i14 * 121;
                                i3 = i13 * 100;
                            }
                            f2 = f / i3;
                            C133136No c133136NoA0M2 = AbstractC50863Ofy.A0M();
                            c133136NoA0M2.A0W = str;
                            c133136NoA0M2.A01(str2);
                            c133136NoA0M2.A02("video/mpeg2");
                            c133136NoA0M2.A0O = i13;
                            c133136NoA0M2.A0B = i14;
                            c133136NoA0M2.A01 = f2;
                            c133136NoA0M2.A0a = Collections.singletonList(bArrCopyOf);
                            C132756Mc c132756McA0O2 = AbstractC50863Ofy.A0O(c133136NoA0M2);
                            i4 = (bArrCopyOf[7] & 15) - 1;
                            if (i4 < 0) {
                            }
                        }
                    } else if (i8 == 179) {
                        qo8.A02 = true;
                    }
                    qo8.A00(QO8.A04, 0, 3);
                }
                i2 = 0;
                qo8 = this.A0C;
                if (!qo8.A02) {
                }
                qo8.A00(QO8.A04, 0, 3);
            }
            C53601QQz c53601QQz = this.A0D;
            if (c53601QQz != null) {
                if (i9 > 0) {
                    c53601QQz.A01(bArr, i5, iA02);
                    i = 0;
                } else {
                    i = -i9;
                }
                if (c53601QQz.A02(i)) {
                    int iA01 = AbstractC54069Qnd.A01(c53601QQz.A03, c53601QQz.A00);
                    C6OJ c6oj2 = this.A0B;
                    c6oj2.A0Z(c53601QQz.A03, iA01);
                    this.A0E.A00(c6oj2, this.A03);
                }
                if (i8 == 178) {
                    if (c6oj.A02[iA02 + 2] == 1) {
                        c53601QQz.A00(i8);
                    }
                }
            } else if (i8 == 0 || i8 == 179) {
                int i17 = i6 - iA02;
                if (this.A08 && this.A07) {
                    long j3 = this.A03;
                    if (j3 != -9223372036854775807L) {
                        this.A05.CtU(null, this.A09 ? 1 : 0, ((int) (this.A04 - this.A02)) - i17, i17, j3);
                    }
                }
                if (!this.A0A || this.A08) {
                    this.A02 = this.A04 - i17;
                    long j4 = this.A01;
                    if (j4 == -9223372036854775807L) {
                        long j5 = this.A03;
                        j4 = j5 != -9223372036854775807L ? j5 + this.A00 : -9223372036854775807L;
                    }
                    this.A03 = j4;
                    this.A09 = false;
                    this.A01 = -9223372036854775807L;
                    this.A0A = true;
                }
                this.A08 = AnonymousClass001.A1O(i8);
            } else if (i8 == 184) {
                this.A09 = true;
            }
            i5 = i7;
        }
        if (!this.A07) {
            this.A0C.A00(bArr, i5, i6);
        }
        C53601QQz c53601QQz2 = this.A0D;
        if (c53601QQz2 != null) {
            c53601QQz2.A01(bArr, i5, i6);
        }
    }

    @Override // p000X.InterfaceC55947Rt1
    public void AM5(InterfaceC56085Rva interfaceC56085Rva, C53979QkH c53979QkH) {
        this.A06 = C53979QkH.A01(c53979QkH);
        C53979QkH.A02(c53979QkH);
        this.A05 = interfaceC56085Rva.DFQ(c53979QkH.A00, 2);
        C52827Pu6 c52827Pu6 = this.A0E;
        if (c52827Pu6 != null) {
            c52827Pu6.A01(interfaceC56085Rva, c53979QkH);
        }
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgN(boolean z) {
        InterfaceC56102Rvs interfaceC56102Rvs = this.A05;
        AbstractC116205dI.A02(interfaceC56102Rvs);
        if (z) {
            boolean z2 = this.A09;
            interfaceC56102Rvs.CtU(null, z2 ? 1 : 0, (int) (this.A04 - this.A02), 0, this.A03);
        }
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgO(long j, int i) {
        this.A01 = j;
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CuS() {
        boolean[] zArr = this.A0G;
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
        QO8 qo8 = this.A0C;
        qo8.A02 = false;
        qo8.A00 = 0;
        qo8.A01 = 0;
        C53601QQz c53601QQz = this.A0D;
        if (c53601QQz != null) {
            c53601QQz.A02 = false;
            c53601QQz.A01 = false;
        }
        this.A04 = 0L;
        this.A0A = false;
        this.A01 = -9223372036854775807L;
        this.A03 = -9223372036854775807L;
    }
}
