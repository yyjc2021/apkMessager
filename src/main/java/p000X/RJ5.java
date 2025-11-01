package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;

/* loaded from: classes10.dex */
public final class RJ5 implements InterfaceC55947Rt1 {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public C132756Mc A04;
    public InterfaceC56102Rvs A05;
    public String A06;
    public boolean A07;
    public int A08;
    public final int A09;
    public final C133336Oj A0A;
    public final String A0B;
    public final String A0C;
    public final C6OJ A0D;

    public RJ5(String str, int i, String str2) {
        C133336Oj c133336Oj = new C133336Oj(new byte[128]);
        this.A0A = c133336Oj;
        this.A0D = AbstractC50865Og0.A0P(c133336Oj.A03);
        this.A08 = 0;
        this.A03 = -9223372036854775807L;
        this.A0C = str;
        this.A09 = i;
        this.A0B = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01e3  */
    @Override // p000X.InterfaceC55947Rt1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AHt(C6OJ c6oj) {
        String str;
        int i;
        int iA00;
        int i2;
        int i3;
        int i4;
        int iA03;
        int i5;
        int i6;
        int i7;
        AbstractC116205dI.A02(this.A05);
        while (true) {
            int iA05 = c6oj.A05();
            if (iA05 <= 0) {
                return;
            }
            int i8 = this.A08;
            if (i8 == 0) {
                while (true) {
                    boolean z = false;
                    if (c6oj.A05() > 0) {
                        boolean z2 = this.A07;
                        int iA0B = c6oj.A0B();
                        if (z2 && iA0B == 119) {
                            this.A07 = false;
                            this.A08 = 1;
                            byte[] bArr = this.A0D.A02;
                            bArr[0] = 11;
                            bArr[1] = 119;
                            this.A00 = 2;
                            break;
                        }
                        if (iA0B == 11) {
                            z = true;
                        }
                        this.A07 = z;
                    }
                }
            } else if (i8 != 1) {
                int iA07 = AbstractC50863Ofy.A07(this.A01, this.A00, iA05);
                this.A05.CtJ(c6oj, iA07);
                int i9 = this.A00 + iA07;
                this.A00 = i9;
                int i10 = this.A01;
                if (i9 == i10) {
                    long j = this.A03;
                    AbstractC116205dI.A06(j != -9223372036854775807L);
                    InterfaceC56102Rvs.A01(this.A05, i10, j);
                    this.A03 += this.A02;
                    this.A08 = 0;
                }
            } else {
                C6OJ c6oj2 = this.A0D;
                byte[] bArr2 = c6oj2.A02;
                int i11 = this.A00;
                int iA072 = AbstractC50863Ofy.A07(128, i11, iA05);
                c6oj.A0a(bArr2, i11, iA072);
                int i12 = this.A00 + iA072;
                this.A00 = i12;
                if (i12 == 128) {
                    C133336Oj c133336Oj = this.A0A;
                    c133336Oj.A06(0);
                    int i13 = (c133336Oj.A02 * 8) + c133336Oj.A00;
                    c133336Oj.A07(40);
                    boolean zA1W = AbstractC165627oS.A1W(c133336Oj.A03(5), 10);
                    c133336Oj.A06(i13);
                    char c = '\uffff';
                    if (zA1W) {
                        int iA08 = AbstractC50865Og0.A08(c133336Oj, 16, 2);
                        if (iA08 == 0) {
                            c = 0;
                        } else if (iA08 == 1) {
                            c = 1;
                        } else if (iA08 == 2) {
                            c = 2;
                        }
                        c133336Oj.A07(3);
                        iA00 = AbstractC50865Og0.A07(c133336Oj, 11) * 2;
                        int iA032 = c133336Oj.A03(2);
                        if (iA032 == 3) {
                            i2 = QVV.A04[c133336Oj.A03(2)];
                            iA03 = 3;
                            i5 = 6;
                        } else {
                            iA03 = c133336Oj.A03(2);
                            i5 = QVV.A01[iA03];
                            i2 = QVV.A03[iA032];
                        }
                        i4 = i5 * 256;
                        i = (iA00 * i2) / (i5 * 32);
                        int iA033 = c133336Oj.A03(3);
                        boolean zA0C = c133336Oj.A0C();
                        i3 = QVV.A02[iA033] + (zA0C ? 1 : 0);
                        c133336Oj.A07(10);
                        AbstractC50866Og1.A1C(c133336Oj, 8);
                        if (iA033 == 0) {
                            c133336Oj.A07(5);
                            AbstractC50866Og1.A1C(c133336Oj, 8);
                        }
                        if (c == 1) {
                            AbstractC50866Og1.A1C(c133336Oj, 16);
                        }
                        if (c133336Oj.A0C()) {
                            if (iA033 > 2) {
                                c133336Oj.A07(2);
                            }
                            if ((iA033 & 1) == 0 || iA033 <= 2) {
                                i7 = 6;
                            } else {
                                i7 = 6;
                                c133336Oj.A07(6);
                            }
                            if ((iA033 & 4) != 0) {
                                c133336Oj.A07(i7);
                            }
                            if (zA0C) {
                                AbstractC50866Og1.A1C(c133336Oj, 5);
                            }
                            if (c == 0) {
                                AbstractC50866Og1.A1C(c133336Oj, i7);
                                if (iA033 == 0) {
                                    AbstractC50866Og1.A1C(c133336Oj, i7);
                                }
                                AbstractC50866Og1.A1C(c133336Oj, i7);
                                int iA034 = c133336Oj.A03(2);
                                if (iA034 == 1) {
                                    c133336Oj.A07(5);
                                } else if (iA034 == 2) {
                                    c133336Oj.A07(12);
                                } else if (iA034 == 3) {
                                    int iA035 = c133336Oj.A03(5);
                                    if (c133336Oj.A0C()) {
                                        c133336Oj.A07(5);
                                        AbstractC50866Og1.A1C(c133336Oj, 4);
                                        AbstractC50866Og1.A1C(c133336Oj, 4);
                                        AbstractC50866Og1.A1C(c133336Oj, 4);
                                        AbstractC50866Og1.A1C(c133336Oj, 4);
                                        AbstractC50866Og1.A1C(c133336Oj, 4);
                                        AbstractC50866Og1.A1C(c133336Oj, 4);
                                        AbstractC50866Og1.A1C(c133336Oj, 4);
                                        if (c133336Oj.A0C()) {
                                            AbstractC50866Og1.A1C(c133336Oj, 4);
                                            AbstractC50866Og1.A1C(c133336Oj, 4);
                                        }
                                    }
                                    if (c133336Oj.A0C() && AbstractC50865Og0.A1Z(c133336Oj, 5)) {
                                        c133336Oj.A07(7);
                                        AbstractC50866Og1.A1C(c133336Oj, 8);
                                    }
                                    c133336Oj.A07((iA035 + 2) * 8);
                                    c133336Oj.A04();
                                }
                                if (iA033 < 2) {
                                    if (c133336Oj.A0C()) {
                                        c133336Oj.A07(14);
                                    }
                                    if (iA033 == 0) {
                                        AbstractC50866Og1.A1C(c133336Oj, 14);
                                    }
                                }
                                if (c133336Oj.A0C()) {
                                    if (iA03 == 0) {
                                        c133336Oj.A07(5);
                                    } else {
                                        for (int i14 = 0; i14 < i5; i14++) {
                                            AbstractC50866Og1.A1C(c133336Oj, 5);
                                        }
                                    }
                                }
                            }
                        }
                        if (c133336Oj.A0C()) {
                            c133336Oj.A07(5);
                            if (iA033 == 2) {
                                c133336Oj.A07(4);
                            } else if (iA033 >= 6) {
                                c133336Oj.A07(2);
                            }
                            AbstractC50866Og1.A1C(c133336Oj, 8);
                            if (iA033 == 0) {
                                AbstractC50866Og1.A1C(c133336Oj, 8);
                            }
                            if (iA032 < 3) {
                                c133336Oj.A05();
                            }
                        }
                        if (c != 0) {
                            if (c == 2 && (iA03 == 3 || c133336Oj.A0C())) {
                                i6 = 6;
                                c133336Oj.A07(6);
                            }
                            str = (!c133336Oj.A0C() && c133336Oj.A03(i6) == 1 && c133336Oj.A03(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
                        } else if (iA03 != 3) {
                            c133336Oj.A05();
                        }
                        i6 = 6;
                        if (!c133336Oj.A0C()) {
                        }
                    } else {
                        int iA082 = AbstractC50865Og0.A08(c133336Oj, 32, 2);
                        str = iA082 == 3 ? null : "audio/ac3";
                        int iA036 = c133336Oj.A03(6);
                        i = QVV.A00[iA036 / 2] * SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE;
                        iA00 = QVV.A00(iA082, iA036);
                        int iA083 = AbstractC50865Og0.A08(c133336Oj, 8, 3);
                        if ((iA083 & 1) == 0) {
                            if ((iA083 & 4) != 0) {
                                c133336Oj.A07(2);
                            }
                            if (iA083 == 2) {
                                c133336Oj.A07(2);
                            }
                            i2 = iA082 >= 3 ? QVV.A03[iA082] : -1;
                            i3 = QVV.A02[iA083] + (c133336Oj.A0C() ? 1 : 0);
                            i4 = 1536;
                        } else {
                            if (iA083 != 1) {
                                c133336Oj.A07(2);
                                if ((iA083 & 4) != 0) {
                                }
                                if (iA083 == 2) {
                                }
                            }
                            if (iA082 >= 3) {
                            }
                            i3 = QVV.A02[iA083] + (c133336Oj.A0C() ? 1 : 0);
                            i4 = 1536;
                        }
                    }
                    C132756Mc c132756Mc = this.A04;
                    if (c132756Mc == null || i3 != c132756Mc.A06 || i2 != c132756Mc.A0L || !AbstractC57752iI.A00(str, c132756Mc.A0b)) {
                        C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                        c133136NoA0M.A0W = this.A06;
                        c133136NoA0M.A01(this.A0B);
                        c133136NoA0M.A02(str);
                        c133136NoA0M.A04 = i3;
                        c133136NoA0M.A0J = i2;
                        c133136NoA0M.A0Y = this.A0C;
                        c133136NoA0M.A0H = this.A09;
                        c133136NoA0M.A0G = i;
                        if ("audio/ac3".equals(str)) {
                            c133136NoA0M.A03 = i;
                        }
                        C132756Mc c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M);
                        this.A04 = c132756McA0O;
                        this.A05.AVT(c132756McA0O);
                    }
                    this.A01 = iA00;
                    this.A02 = (i4 * 1000000) / this.A04.A0L;
                    c6oj2.A0X(0);
                    this.A05.CtJ(c6oj2, 128);
                    this.A08 = 2;
                }
            }
        }
    }

    @Override // p000X.InterfaceC55947Rt1
    public void AM5(InterfaceC56085Rva interfaceC56085Rva, C53979QkH c53979QkH) {
        this.A06 = C53979QkH.A01(c53979QkH);
        this.A05 = C53979QkH.A00(interfaceC56085Rva, c53979QkH);
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgN(boolean z) {
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CgO(long j, int i) {
        this.A03 = j;
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CuS() {
        this.A08 = 0;
        this.A00 = 0;
        this.A07 = false;
        this.A03 = -9223372036854775807L;
    }
}
