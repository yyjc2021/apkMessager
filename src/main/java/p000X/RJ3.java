package p000X;

import java.util.Collections;

/* loaded from: classes10.dex */
public final class RJ3 implements InterfaceC55947Rt1 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public long A06;
    public long A07;
    public long A08;
    public C132756Mc A09;
    public C133336Oj A0A;
    public C6OJ A0B;
    public InterfaceC56102Rvs A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public boolean A0H;
    public boolean A0I;
    public int A0J;
    public int A0K;
    public int A0L;
    public int A0M;

    /* JADX WARN: Code restructure failed: missing block: B:228:0x0224, code lost:
    
        throw p000X.C152217Ae.A00(null);
     */
    /* JADX WARN: Removed duplicated region for block: B:198:0x018f  */
    @Override // p000X.InterfaceC55947Rt1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AHt(C6OJ c6oj) throws C152217Ae {
        int iA03;
        int i;
        boolean zA0C;
        boolean zA0C2;
        AbstractC116205dI.A02(this.A0C);
        while (true) {
            int iA05 = c6oj.A05();
            if (iA05 <= 0) {
                return;
            }
            int i2 = this.A0M;
            if (i2 != 0) {
                if (i2 == 1) {
                    int iA0B = c6oj.A0B();
                    if ((iA0B & 224) == 224) {
                        this.A0L = iA0B;
                        this.A0M = 2;
                    } else if (iA0B != 86) {
                        this.A0M = 0;
                    }
                } else if (i2 != 2) {
                    int i3 = this.A0K;
                    int i4 = this.A0J;
                    int iA07 = AbstractC50863Ofy.A07(i3, i4, iA05);
                    C133336Oj c133336Oj = this.A0A;
                    c6oj.A0a(c133336Oj.A03, i4, iA07);
                    int i5 = this.A0J + iA07;
                    this.A0J = i5;
                    if (i5 == this.A0K) {
                        c133336Oj.A06(0);
                        if (!c133336Oj.A0C()) {
                            this.A0I = true;
                            int iA032 = c133336Oj.A03(1);
                            int iA033 = iA032 == 1 ? c133336Oj.A03(1) : 0;
                            this.A00 = iA033;
                            if (iA033 == 0) {
                                if (iA032 == 1) {
                                    c133336Oj.A03(AbstractC50865Og0.A07(c133336Oj, 2) * 8);
                                }
                                if (!c133336Oj.A0C()) {
                                    break;
                                }
                                this.A03 = c133336Oj.A03(6);
                                int iA034 = c133336Oj.A03(4);
                                int iA035 = c133336Oj.A03(3);
                                if (iA034 != 0 || iA035 != 0) {
                                    break;
                                }
                                if (iA032 == 0) {
                                    int i6 = (c133336Oj.A02 * 8) + c133336Oj.A00;
                                    int iA01 = c133336Oj.A01();
                                    C52564PpX c52564PpXA01 = AbstractC53838Qh3.A01(c133336Oj, true);
                                    this.A0D = c52564PpXA01.A02;
                                    this.A05 = c52564PpXA01.A01;
                                    this.A01 = c52564PpXA01.A00;
                                    int iA012 = iA01 - c133336Oj.A01();
                                    c133336Oj.A06(i6);
                                    byte[] bArr = new byte[(iA012 + 7) / 8];
                                    c133336Oj.A0A(bArr, iA012);
                                    C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                                    c133136NoA0M.A0W = this.A0F;
                                    c133136NoA0M.A01(this.A0E);
                                    c133136NoA0M.A02("audio/mp4a-latm");
                                    c133136NoA0M.A0U = this.A0D;
                                    c133136NoA0M.A04 = this.A01;
                                    c133136NoA0M.A0J = this.A05;
                                    c133136NoA0M.A0a = Collections.singletonList(bArr);
                                    c133136NoA0M.A0Y = this.A0G;
                                    c133136NoA0M.A0H = this.A04;
                                    C132756Mc c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M);
                                    if (!c132756McA0O.equals(this.A09)) {
                                        this.A09 = c132756McA0O;
                                        this.A07 = 1024000000 / c132756McA0O.A0L;
                                        this.A0C.AVT(c132756McA0O);
                                    }
                                } else {
                                    int iA013 = c133336Oj.A01();
                                    C52564PpX c52564PpXA012 = AbstractC53838Qh3.A01(c133336Oj, true);
                                    this.A0D = c52564PpXA012.A02;
                                    this.A05 = c52564PpXA012.A01;
                                    this.A01 = c52564PpXA012.A00;
                                    c133336Oj.A07(c133336Oj.A03(AbstractC50865Og0.A07(c133336Oj, 2) * 8) - (iA013 - c133336Oj.A01()));
                                }
                                int iA036 = c133336Oj.A03(3);
                                this.A02 = iA036;
                                if (iA036 != 0) {
                                    i = 9;
                                    if (iA036 != 1) {
                                        i = 6;
                                        if (iA036 != 3 && iA036 != 4 && iA036 != 5) {
                                            if (iA036 != 6 && iA036 != 7) {
                                                throw AbstractC50863Ofy.A0g();
                                            }
                                            c133336Oj.A07(1);
                                        }
                                        zA0C = c133336Oj.A0C();
                                        this.A0H = zA0C;
                                        this.A06 = 0L;
                                        long jA03 = 0;
                                        if (zA0C) {
                                            if (iA032 == 1) {
                                                this.A06 = c133336Oj.A03(AbstractC50865Og0.A07(c133336Oj, 2) * 8);
                                            } else {
                                                do {
                                                    zA0C2 = c133336Oj.A0C();
                                                    jA03 = (jA03 << 8) + c133336Oj.A03(8);
                                                    this.A06 = jA03;
                                                } while (zA0C2);
                                            }
                                        }
                                        AbstractC50866Og1.A1C(c133336Oj, 8);
                                    }
                                } else {
                                    i = 8;
                                }
                                c133336Oj.A07(i);
                                zA0C = c133336Oj.A0C();
                                this.A0H = zA0C;
                                this.A06 = 0L;
                                long jA032 = 0;
                                if (zA0C) {
                                }
                                AbstractC50866Og1.A1C(c133336Oj, 8);
                            } else {
                                break;
                            }
                        } else {
                            if (this.A0I) {
                            }
                            this.A0M = 0;
                        }
                        if (this.A00 != 0 || this.A03 != 0 || this.A02 != 0) {
                            break;
                        }
                        int i7 = 0;
                        do {
                            iA03 = c133336Oj.A03(8);
                            i7 += iA03;
                        } while (iA03 == 255);
                        int i8 = (c133336Oj.A02 * 8) + c133336Oj.A00;
                        int i9 = i8 & 7;
                        C6OJ c6oj2 = this.A0B;
                        if (i9 == 0) {
                            c6oj2.A0X(i8 >> 3);
                        } else {
                            c133336Oj.A0A(c6oj2.A02, i7 * 8);
                            c6oj2.A0X(0);
                        }
                        this.A0C.CtJ(c6oj2, i7);
                        long j = this.A08;
                        AbstractC116205dI.A06(j != -9223372036854775807L);
                        this.A0C.CtU(null, 1, i7, 0, j);
                        this.A08 += this.A07;
                        if (this.A0H) {
                            c133336Oj.A07((int) this.A06);
                        }
                        this.A0M = 0;
                    } else {
                        continue;
                    }
                } else {
                    int iA0B2 = ((this.A0L & (-225)) << 8) | c6oj.A0B();
                    this.A0K = iA0B2;
                    C6OJ c6oj3 = this.A0B;
                    if (iA0B2 > c6oj3.A02.length) {
                        c6oj3.A0V(iA0B2);
                        C133336Oj c133336Oj2 = this.A0A;
                        byte[] bArr2 = c6oj3.A02;
                        int length = bArr2.length;
                        c133336Oj2.A03 = bArr2;
                        c133336Oj2.A02 = 0;
                        c133336Oj2.A00 = 0;
                        c133336Oj2.A01 = length;
                    }
                    this.A0J = 0;
                    this.A0M = 3;
                }
            } else if (c6oj.A0B() == 86) {
                this.A0M = 1;
            }
        }
        throw new C152217Ae(null, null, 1, true);
    }

    @Override // p000X.InterfaceC55947Rt1
    public void AM5(InterfaceC56085Rva interfaceC56085Rva, C53979QkH c53979QkH) {
        c53979QkH.A03();
        this.A0C = C53979QkH.A00(interfaceC56085Rva, c53979QkH);
        C53979QkH.A02(c53979QkH);
        this.A0F = c53979QkH.A01;
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgN(boolean z) {
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgO(long j, int i) {
        this.A08 = j;
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CuS() {
        this.A0M = 0;
        this.A08 = -9223372036854775807L;
        this.A0I = false;
    }
}
