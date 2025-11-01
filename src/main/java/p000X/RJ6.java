package p000X;

/* loaded from: classes10.dex */
public final class RJ6 implements InterfaceC55947Rt1 {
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

    public RJ6(String str, int i, String str2) {
        C133336Oj c133336Oj = new C133336Oj(new byte[16]);
        this.A0A = c133336Oj;
        this.A0D = AbstractC50865Og0.A0P(c133336Oj.A03);
        this.A08 = 0;
        this.A00 = 0;
        this.A07 = false;
        this.A03 = -9223372036854775807L;
        this.A0C = str;
        this.A09 = i;
        this.A0B = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014b  */
    @Override // p000X.InterfaceC55947Rt1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AHt(C6OJ c6oj) {
        int i;
        C132756Mc c132756Mc;
        boolean z;
        AbstractC116205dI.A02(this.A05);
        while (true) {
            int iA05 = c6oj.A05();
            if (iA05 <= 0) {
                return;
            }
            int i2 = this.A08;
            if (i2 == 0) {
                while (true) {
                    if (c6oj.A05() > 0) {
                        boolean z2 = this.A07;
                        int iA0B = c6oj.A0B();
                        if (z2) {
                            this.A07 = AnonymousClass001.A1P(iA0B, 172);
                            if (iA0B == 64) {
                                break;
                            } else if (iA0B == 65) {
                                z = true;
                                break;
                            }
                        } else {
                            this.A07 = iA0B == 172;
                        }
                    }
                }
                this.A08 = 1;
                byte[] bArr = this.A0D.A02;
                bArr[0] = -84;
                bArr[1] = (byte) (z ? 65 : 64);
                this.A00 = 2;
            } else if (i2 != 1) {
                int iA07 = AbstractC50863Ofy.A07(this.A01, this.A00, iA05);
                this.A05.CtJ(c6oj, iA07);
                int i3 = this.A00 + iA07;
                this.A00 = i3;
                int i4 = this.A01;
                if (i3 == i4) {
                    long j = this.A03;
                    AbstractC116205dI.A06(j != -9223372036854775807L);
                    InterfaceC56102Rvs.A01(this.A05, i4, j);
                    this.A03 += this.A02;
                    this.A08 = 0;
                }
            } else {
                C6OJ c6oj2 = this.A0D;
                byte[] bArr2 = c6oj2.A02;
                int i5 = this.A00;
                int iA072 = AbstractC50863Ofy.A07(16, i5, iA05);
                c6oj.A0a(bArr2, i5, iA072);
                int i6 = this.A00 + iA072;
                this.A00 = i6;
                if (i6 == 16) {
                    C133336Oj c133336Oj = this.A0A;
                    c133336Oj.A06(0);
                    int iA03 = c133336Oj.A03(16);
                    int iA032 = c133336Oj.A03(16);
                    int i7 = 4;
                    if (iA032 == 65535) {
                        iA032 = c133336Oj.A03(24);
                        i7 = 7;
                    }
                    int i8 = iA032 + i7;
                    if (iA03 == 44097) {
                        i8 += 2;
                    }
                    if (c133336Oj.A03(2) == 3) {
                        do {
                            c133336Oj.A03(2);
                        } while (c133336Oj.A0C());
                    }
                    int iA033 = c133336Oj.A03(10);
                    if (c133336Oj.A0C() && c133336Oj.A03(3) > 0) {
                        c133336Oj.A07(2);
                    }
                    int i9 = c133336Oj.A0C() ? 48000 : 44100;
                    int iA034 = c133336Oj.A03(4);
                    if (i9 == 44100) {
                        i = iA034 == 13 ? AbstractC53964Qk0.A00[iA034] : 0;
                        c132756Mc = this.A04;
                        if (c132756Mc != null || 2 != c132756Mc.A06 || i9 != c132756Mc.A0L || !"audio/ac4".equals(c132756Mc.A0b)) {
                            C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                            c133136NoA0M.A0W = this.A06;
                            c133136NoA0M.A01(this.A0B);
                            c133136NoA0M.A02("audio/ac4");
                            c133136NoA0M.A04 = 2;
                            c133136NoA0M.A0J = i9;
                            c133136NoA0M.A0Y = this.A0C;
                            c133136NoA0M.A0H = this.A09;
                            C132756Mc c132756McA0O = AbstractC50863Ofy.A0O(c133136NoA0M);
                            this.A04 = c132756McA0O;
                            this.A05.AVT(c132756McA0O);
                        }
                        this.A01 = i8;
                        this.A02 = (i * 1000000) / this.A04.A0L;
                        c6oj2.A0X(0);
                        this.A05.CtJ(c6oj2, 16);
                        this.A08 = 2;
                    } else if (i9 == 48000) {
                        int[] iArr = AbstractC53964Qk0.A00;
                        if (iA034 < 14) {
                            i = iArr[iA034];
                            int i10 = iA033 % 5;
                            if (i10 == 1) {
                                if (iA034 == 3 || iA034 == 8) {
                                    i++;
                                }
                            } else if (i10 != 2) {
                                if (i10 != 3) {
                                    if (i10 == 4 && (iA034 == 3 || iA034 == 8 || iA034 == 11)) {
                                    }
                                }
                            } else if (iA034 == 8 || iA034 == 11) {
                            }
                        }
                        c132756Mc = this.A04;
                        if (c132756Mc != null) {
                            C133136No c133136NoA0M2 = AbstractC50863Ofy.A0M();
                            c133136NoA0M2.A0W = this.A06;
                            c133136NoA0M2.A01(this.A0B);
                            c133136NoA0M2.A02("audio/ac4");
                            c133136NoA0M2.A04 = 2;
                            c133136NoA0M2.A0J = i9;
                            c133136NoA0M2.A0Y = this.A0C;
                            c133136NoA0M2.A0H = this.A09;
                            C132756Mc c132756McA0O2 = AbstractC50863Ofy.A0O(c133136NoA0M2);
                            this.A04 = c132756McA0O2;
                            this.A05.AVT(c132756McA0O2);
                            this.A01 = i8;
                            this.A02 = (i * 1000000) / this.A04.A0L;
                            c6oj2.A0X(0);
                            this.A05.CtJ(c6oj2, 16);
                            this.A08 = 2;
                        }
                    }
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
