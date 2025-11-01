package p000X;

/* renamed from: X.Pv6, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52884Pv6 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C6OJ A04;
    public C6OJ A05;
    public C6OJ A06;
    public InterfaceC55965RtN A07;
    public C52576Ppj A08;
    public QL9 A09;
    public C133316Oh A0A;
    public boolean A0B;

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A00(int i, int i2) {
        C6OJ c6oj;
        boolean z;
        boolean z2;
        C133256Oa c133256OaA01 = A01();
        if (c133256OaA01 == null) {
            return 0;
        }
        int length = c133256OaA01.A00;
        if (length != 0) {
            c6oj = this.A09.A0G;
        } else {
            byte[] bArr = c133256OaA01.A04;
            c6oj = this.A04;
            length = bArr.length;
            c6oj.A0Z(bArr, length);
        }
        QL9 ql9 = this.A09;
        int i3 = this.A01;
        if (ql9.A07) {
            z = ql9.A0E[i3];
        }
        if (!z) {
            z2 = i2 != 0;
        }
        C6OJ c6oj2 = this.A05;
        c6oj2.A02[0] = (byte) ((z2 ? 128 : 0) | length);
        c6oj2.A0X(0);
        InterfaceC55965RtN interfaceC55965RtN = this.A07;
        interfaceC55965RtN.CtK(c6oj2, 1, 1);
        interfaceC55965RtN.CtK(c6oj, length, 1);
        if (!z2) {
            return length + 1;
        }
        if (!z) {
            C6OJ c6oj3 = this.A06;
            c6oj3.A0V(8);
            byte[] bArr2 = c6oj3.A02;
            bArr2[0] = 0;
            bArr2[1] = 1;
            bArr2[2] = 0;
            AbstractC50863Ofy.A1C(i2, bArr2, 3);
            bArr2[4] = (byte) ((i >> 24) & 255);
            bArr2[5] = (byte) ((i >> 16) & 255);
            AbstractC50863Ofy.A1C(i >> 8, bArr2, 6);
            bArr2[7] = (byte) (i & 255);
            interfaceC55965RtN.CtK(c6oj3, 8, 1);
            return length + 1 + 8;
        }
        C6OJ c6oj4 = ql9.A0G;
        int iA0G = c6oj4.A0G();
        c6oj4.A0Y(-2);
        int i4 = (iA0G * 6) + 2;
        if (i2 != 0) {
            C6OJ c6oj5 = this.A06;
            c6oj5.A0V(i4);
            byte[] bArr3 = c6oj5.A02;
            c6oj4.A0a(bArr3, 0, i4);
            int i5 = (((bArr3[2] & 255) << 8) | (bArr3[3] & 255)) + i2;
            AbstractC50863Ofy.A1C(i5 >> 8, bArr3, 2);
            AbstractC50863Ofy.A1C(i5, bArr3, 3);
            c6oj4 = c6oj5;
        }
        interfaceC55965RtN.CtK(c6oj4, i4, 1);
        return length + 1 + i4;
    }

    public C133256Oa A01() {
        C133256Oa[] c133256OaArr;
        if (this.A0B) {
            QL9 ql9 = this.A09;
            int i = ql9.A05.A02;
            C133256Oa c133256Oa = ql9.A06;
            if ((c133256Oa != null || ((c133256OaArr = this.A0A.A03.A0B) != null && (c133256Oa = c133256OaArr[i]) != null)) && c133256Oa.A03) {
                return c133256Oa;
            }
        }
        return null;
    }

    public void A02() {
        QL9 ql9 = this.A09;
        ql9.A01 = 0;
        ql9.A04 = 0L;
        ql9.A08 = false;
        ql9.A07 = false;
        ql9.A09 = false;
        ql9.A06 = null;
        this.A01 = 0;
        this.A02 = 0;
        this.A00 = 0;
        this.A03 = 0;
        this.A0B = false;
    }

    public boolean A03() {
        this.A01++;
        if (this.A0B) {
            int i = this.A00 + 1;
            this.A00 = i;
            int[] iArr = this.A09.A0B;
            int i2 = this.A02;
            if (i != iArr[i2]) {
                return true;
            }
            this.A02 = i2 + 1;
            this.A00 = 0;
        }
        return false;
    }
}
