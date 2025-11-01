package p000X;

/* loaded from: classes10.dex */
public final class RJ7 implements InterfaceC55947Rt1 {
    public int A00;
    public int A01;
    public int A02 = 0;
    public long A03;
    public long A04;
    public InterfaceC56102Rvs A05;
    public String A06;
    public boolean A07;
    public boolean A08;
    public final int A09;
    public final C6OJ A0A;
    public final QOT A0B;
    public final String A0C;
    public final String A0D;

    public RJ7(String str, int i, String str2) {
        C6OJ c6ojA0R = AbstractC50863Ofy.A0R(4);
        this.A0A = c6ojA0R;
        c6ojA0R.A02[0] = -1;
        this.A0B = new QOT();
        this.A04 = -9223372036854775807L;
        this.A0D = str;
        this.A09 = i;
        this.A0C = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00e6  */
    @Override // p000X.InterfaceC55947Rt1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void AHt(C6OJ c6oj) {
        int i;
        AbstractC116205dI.A02(this.A05);
        while (true) {
            int iA05 = c6oj.A05();
            if (iA05 <= 0) {
                return;
            }
            int i2 = this.A02;
            if (i2 == 0) {
                byte[] bArr = c6oj.A02;
                int i3 = c6oj.A00;
                for (int i4 = c6oj.A01; i4 < i3; i4++) {
                    byte b = bArr[i4];
                    i = 1;
                    boolean zA1P = AnonymousClass001.A1P(b & 255, 255);
                    if (this.A08) {
                        boolean z = (b & 224) == 224;
                        this.A08 = zA1P;
                        if (z) {
                            c6oj.A0X(i4 + 1);
                            this.A08 = false;
                            this.A0A.A02[1] = bArr[i4];
                            this.A00 = 2;
                            this.A02 = i;
                            break;
                            break;
                        }
                    }
                }
                c6oj.A0X(i3);
            } else if (i2 != 1) {
                int iA07 = AbstractC50863Ofy.A07(this.A01, this.A00, iA05);
                this.A05.CtJ(c6oj, iA07);
                int i5 = this.A00 + iA07;
                this.A00 = i5;
                int i6 = this.A01;
                if (i5 >= i6) {
                    long j = this.A04;
                    i = 0;
                    AbstractC116205dI.A06(AnonymousClass001.A1N((j > (-9223372036854775807L) ? 1 : (j == (-9223372036854775807L) ? 0 : -1))));
                    this.A05.CtU(null, 1, i6, 0, j);
                    this.A04 += this.A03;
                    this.A00 = 0;
                    this.A02 = i;
                    break;
                }
            } else {
                int i7 = this.A00;
                int iMin = Math.min(iA05, 4 - i7);
                C6OJ c6oj2 = this.A0A;
                c6oj.A0a(c6oj2.A02, i7, iMin);
                int i8 = this.A00 + iMin;
                this.A00 = i8;
                if (i8 >= 4) {
                    c6oj2.A0X(0);
                    QOT qot = this.A0B;
                    if (qot.A00(c6oj2.A06())) {
                        this.A01 = qot.A02;
                        if (!this.A07) {
                            this.A03 = (qot.A04 * 1000000) / qot.A03;
                            C133136No c133136NoA0M = AbstractC50863Ofy.A0M();
                            c133136NoA0M.A0W = this.A06;
                            c133136NoA0M.A01(this.A0C);
                            c133136NoA0M.A02(qot.A06);
                            c133136NoA0M.A0C = 4096;
                            c133136NoA0M.A04 = qot.A01;
                            c133136NoA0M.A0J = qot.A03;
                            c133136NoA0M.A0Y = this.A0D;
                            c133136NoA0M.A0H = this.A09;
                            this.A05.AVT(AbstractC50863Ofy.A0O(c133136NoA0M));
                            this.A07 = true;
                        }
                        c6oj2.A0X(0);
                        this.A05.CtJ(c6oj2, 4);
                        i = 2;
                        this.A02 = i;
                        break;
                        break;
                    }
                    this.A00 = 0;
                    this.A02 = 1;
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
        this.A04 = j;
    }

    @Override // p000X.InterfaceC55947Rt1
    public void CuS() {
        this.A02 = 0;
        this.A00 = 0;
        this.A08 = false;
        this.A04 = -9223372036854775807L;
    }
}
