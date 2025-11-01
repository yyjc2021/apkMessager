package p000X;

import com.facebook.tigon.tigonhuc.HucClient;
import java.util.Arrays;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class RJC implements InterfaceC55947Rt1 {
    public static final byte[] A0N = {73, 68, 51};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public long A07;
    public long A08;
    public long A09;
    public InterfaceC56102Rvs A0A;
    public InterfaceC56102Rvs A0B;
    public InterfaceC56102Rvs A0C;
    public String A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public final int A0H;
    public final C133336Oj A0I = new C133336Oj(new byte[7]);
    public final C6OJ A0J;
    public final String A0K;
    public final String A0L;
    public final boolean A0M;

    public RJC(boolean z, String str, int i, String str2) {
        char[] cArr = C6OJ.A03;
        this.A0J = AbstractC50865Og0.A0P(Arrays.copyOf(A0N, 10));
        this.A03 = -1;
        this.A02 = -1;
        this.A08 = -9223372036854775807L;
        this.A09 = -9223372036854775807L;
        this.A0M = z;
        this.A0L = str;
        this.A0H = i;
        this.A0K = str2;
        this.A06 = 0;
        this.A00 = 0;
        this.A04 = 256;
    }

    /* JADX WARN: Removed duplicated region for block: B:218:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0265 A[SYNTHETIC] */
    @Override // p000X.InterfaceC55947Rt1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AHt(C6OJ c6oj) throws C152217Ae {
        int i;
        int i2;
        int i3;
        int iA03;
        InterfaceC56102Rvs interfaceC56102Rvs;
        long j;
        int i4;
        int i5;
        int i6;
        int i7;
        AbstractC116205dI.A01(this.A0C);
        while (true) {
            int iA05 = c6oj.A05();
            if (iA05 <= 0) {
                return;
            }
            int i8 = this.A06;
            if (i8 == 0) {
                byte[] bArr = c6oj.A02;
                int i9 = c6oj.A01;
                int i10 = c6oj.A00;
                while (i9 < i10) {
                    int i11 = i9 + 1;
                    int i12 = bArr[i9] & 255;
                    if (this.A04 == 512 && ((65280 | (((byte) i12) & 255)) & 65526) == 65520) {
                        if (!this.A0E) {
                            int i13 = i11 - 2;
                            c6oj.A0X(i13 + 1);
                            C133336Oj c133336Oj = this.A0I;
                            byte[] bArr2 = c133336Oj.A03;
                            if (c6oj.A05() >= 1) {
                                c6oj.A0a(bArr2, 0, 1);
                                c133336Oj.A06(4);
                                int iA032 = c133336Oj.A03(1);
                                int i14 = this.A03;
                                if (i14 == -1 || iA032 == i14) {
                                    if (this.A02 != -1) {
                                        byte[] bArr3 = c133336Oj.A03;
                                        if (c6oj.A05() >= 1) {
                                            c6oj.A0a(bArr3, 0, 1);
                                            c133336Oj.A06(2);
                                            if (c133336Oj.A03(4) == this.A02) {
                                                c6oj.A0X(i13 + 2);
                                                byte[] bArr4 = c133336Oj.A03;
                                                if (c6oj.A05() < 4) {
                                                    c6oj.A0a(bArr4, 0, 4);
                                                    c133336Oj.A06(14);
                                                    int iA033 = c133336Oj.A03(13);
                                                    if (iA033 >= 7) {
                                                        byte[] bArr5 = c6oj.A02;
                                                        int i15 = c6oj.A00;
                                                        int i16 = i13 + iA033;
                                                        if (i16 < i15) {
                                                            byte b = bArr5[i16];
                                                            if (b == -1) {
                                                                int i17 = i16 + 1;
                                                                if (i17 != i15) {
                                                                    byte b2 = bArr5[i17];
                                                                    if (((65280 | (b2 & 255)) & 65526) == 65520 && ((b2 & 8) >> 3) == iA032) {
                                                                    }
                                                                }
                                                            } else if (b == 73 && ((i6 = i16 + 1) == i15 || (bArr5[i6] == 68 && ((i7 = i16 + 2) == i15 || bArr5[i7] == 51)))) {
                                                            }
                                                            c6oj.A0X(i11);
                                                            break;
                                                            break;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        byte[] bArr42 = c133336Oj.A03;
                                        if (c6oj.A05() < 4) {
                                        }
                                    }
                                }
                            }
                            int i18 = this.A04;
                            i4 = i12 | i18;
                            if (i4 == 329) {
                            }
                            this.A04 = i5;
                            i9 = i11;
                        }
                        this.A01 = (i12 & 8) >> 3;
                        this.A0F = (i12 & 1) == 0;
                        this.A06 = this.A0E ? 3 : 1;
                        this.A00 = 0;
                        c6oj.A0X(i11);
                        break;
                        break;
                    }
                    int i182 = this.A04;
                    i4 = i12 | i182;
                    if (i4 == 329) {
                        if (i4 == 511) {
                            this.A04 = 512;
                        } else if (i4 == 836) {
                            i5 = 1024;
                        } else {
                            if (i4 == 1075) {
                                this.A06 = 2;
                                this.A00 = 3;
                                this.A05 = 0;
                                this.A0J.A0X(0);
                                c6oj.A0X(i11);
                                break;
                            }
                            if (i182 != 256) {
                                this.A04 = 256;
                                i11--;
                            }
                        }
                        i9 = i11;
                    } else {
                        i5 = 768;
                    }
                    this.A04 = i5;
                    i9 = i11;
                }
                c6oj.A0X(i9);
            } else if (i8 == 1) {
                C133336Oj c133336Oj2 = this.A0I;
                i = 0;
                c133336Oj2.A03[0] = c6oj.A02[c6oj.A01];
                c133336Oj2.A06(2);
                int iA034 = c133336Oj2.A03(4);
                int i19 = this.A02;
                if (i19 == -1 || iA034 == i19) {
                    if (!this.A0E) {
                        this.A0E = true;
                        this.A03 = this.A01;
                        this.A02 = iA034;
                    }
                    this.A06 = 3;
                    this.A00 = 0;
                } else {
                    this.A0E = false;
                    this.A06 = i;
                    this.A00 = i;
                    this.A04 = 256;
                }
            } else if (i8 == 2) {
                C6OJ c6oj2 = this.A0J;
                byte[] bArr6 = c6oj2.A02;
                int i20 = this.A00;
                int iA07 = AbstractC50863Ofy.A07(10, i20, iA05);
                c6oj.A0a(bArr6, i20, iA07);
                int i21 = this.A00 + iA07;
                this.A00 = i21;
                if (i21 == 10) {
                    i2 = 10;
                    this.A0B.CtJ(c6oj2, 10);
                    c6oj2.A0X(6);
                    interfaceC56102Rvs = this.A0B;
                    iA03 = c6oj2.A0A() + 10;
                    j = 0;
                    i3 = 4;
                    this.A06 = i3;
                    this.A00 = i2;
                    this.A0A = interfaceC56102Rvs;
                    this.A07 = j;
                    this.A05 = iA03;
                }
            } else if (i8 != 3) {
                int iA072 = AbstractC50863Ofy.A07(this.A05, this.A00, iA05);
                this.A0A.CtJ(c6oj, iA072);
                int i22 = this.A00 + iA072;
                this.A00 = i22;
                int i23 = this.A05;
                if (i22 == i23) {
                    long j2 = this.A09;
                    AbstractC116205dI.A06(AnonymousClass001.A1N((j2 > (-9223372036854775807L) ? 1 : (j2 == (-9223372036854775807L) ? 0 : -1))));
                    i = 0;
                    this.A0A.CtU(null, 1, i23, 0, j2);
                    this.A09 += this.A07;
                    this.A06 = i;
                    this.A00 = i;
                    this.A04 = 256;
                }
            } else {
                int i24 = this.A0F ? 7 : 5;
                C133336Oj c133336Oj3 = this.A0I;
                byte[] bArr7 = c133336Oj3.A03;
                int i25 = this.A00;
                int iA073 = AbstractC50863Ofy.A07(i24, i25, iA05);
                c6oj.A0a(bArr7, i25, iA073);
                int i26 = this.A00 + iA073;
                this.A00 = i26;
                if (i26 == i24) {
                    i2 = 0;
                    c133336Oj3.A06(0);
                    if (this.A0G) {
                        c133336Oj3.A07(10);
                    } else {
                        int iA074 = AbstractC50865Og0.A07(c133336Oj3, 2);
                        if (iA074 != 2) {
                            AbstractC116545dq.A04("AdtsReader", AbstractC10760Rg.A0i("Detected audio object type: ", ", but assuming AAC LC.", iA074));
                        }
                        int iA08 = AbstractC50865Og0.A08(c133336Oj3, 5, 3);
                        int i27 = this.A02;
                        byte[] bArr8 = {(byte) (((i27 >> 1) & 7) | 16), (byte) (((i27 << 7) & 128) | ((iA08 << 3) & HucClient.BODY_UPLOAD_TIMEOUT_SECONDS))};
                        C52564PpX c52564PpXA01 = AbstractC53838Qh3.A01(new C133336Oj(bArr8), false);
                        C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                        c133136NoA0M.A0W = this.A0D;
                        c133136NoA0M.A01(this.A0K);
                        c133136NoA0M.A02("audio/mp4a-latm");
                        c133136NoA0M.A0U = c52564PpXA01.A02;
                        c133136NoA0M.A04 = c52564PpXA01.A00;
                        c133136NoA0M.A0J = c52564PpXA01.A01;
                        c133136NoA0M.A0a = Collections.singletonList(bArr8);
                        c133136NoA0M.A0Y = this.A0L;
                        c133136NoA0M.A0H = this.A0H;
                        C132756Mc c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M);
                        this.A08 = 1024000000 / c132756McA0O.A0L;
                        this.A0C.AVT(c132756McA0O);
                        this.A0G = true;
                    }
                    i3 = 4;
                    c133336Oj3.A07(4);
                    iA03 = (c133336Oj3.A03(13) - 2) - 5;
                    if (this.A0F) {
                        iA03 -= 2;
                    }
                    interfaceC56102Rvs = this.A0C;
                    j = this.A08;
                    this.A06 = i3;
                    this.A00 = i2;
                    this.A0A = interfaceC56102Rvs;
                    this.A07 = j;
                    this.A05 = iA03;
                }
            }
        }
    }

    @Override // p000X.InterfaceC55947Rt1
    public void AM5(InterfaceC56085Rva interfaceC56085Rva, C53979QkH c53979QkH) {
        this.A0D = C53979QkH.A01(c53979QkH);
        InterfaceC56102Rvs interfaceC56102RvsA00 = C53979QkH.A00(interfaceC56085Rva, c53979QkH);
        this.A0C = interfaceC56102RvsA00;
        this.A0A = interfaceC56102RvsA00;
        if (!this.A0M) {
            this.A0B = new RIY();
            return;
        }
        c53979QkH.A03();
        C53979QkH.A02(c53979QkH);
        InterfaceC56102Rvs interfaceC56102RvsDFQ = interfaceC56085Rva.DFQ(c53979QkH.A00, 5);
        this.A0B = interfaceC56102RvsDFQ;
        C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
        C53979QkH.A02(c53979QkH);
        c133136NoA0M.A0W = c53979QkH.A01;
        c133136NoA0M.A01(this.A0K);
        c133136NoA0M.A02("application/id3");
        InterfaceC56102Rvs.A00(c133136NoA0M, interfaceC56102RvsDFQ);
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgN(boolean z) {
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgO(long j, int i) {
        this.A09 = j;
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CuS() {
        this.A09 = -9223372036854775807L;
        this.A0E = false;
        this.A06 = 0;
        this.A00 = 0;
        this.A04 = 256;
    }
}
