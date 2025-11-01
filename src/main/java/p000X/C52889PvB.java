package p000X;

import com.facebook.media.attachment.Kaleidoscope;

/* renamed from: X.PvB, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C52889PvB {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C6OJ A04;
    public C6OJ A05;
    public C6OJ A06;
    public InterfaceC56102Rvs A07;
    public C52622PqT A08;
    public QLA A09;
    public QOX A0A;
    public String A0B;
    public boolean A0C;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    public int A00() {
        ?? A1N = !this.A0C ? this.A0A.A04[this.A01] : AnonymousClass001.A1N(this.A09.A0F[this.A01] ? 1 : 0);
        return A02() != null ? A1N | Kaleidoscope.KS_CLASSIFY_ALLOW_STREAMING : A1N;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int A01(int i, int i2) {
        C6OJ c6oj;
        boolean z;
        boolean z2;
        QK3 qk3A02 = A02();
        if (qk3A02 == null) {
            return 0;
        }
        int length = qk3A02.A00;
        if (length != 0) {
            c6oj = this.A09.A0G;
        } else {
            byte[] bArr = qk3A02.A04;
            c6oj = this.A04;
            length = bArr.length;
            c6oj.A0Z(bArr, length);
        }
        QLA qla = this.A09;
        int i3 = this.A01;
        if (qla.A07) {
            z = qla.A0E[i3];
        }
        if (!z) {
            z2 = i2 != 0;
        }
        C6OJ c6oj2 = this.A05;
        c6oj2.A02[0] = (byte) ((z2 ? 128 : 0) | length);
        c6oj2.A0X(0);
        InterfaceC56102Rvs interfaceC56102Rvs = this.A07;
        interfaceC56102Rvs.CtK(c6oj2, 1, 1);
        interfaceC56102Rvs.CtK(c6oj, length, 1);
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
            interfaceC56102Rvs.CtK(c6oj3, 8, 1);
            return length + 1 + 8;
        }
        C6OJ c6oj4 = qla.A0G;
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
        interfaceC56102Rvs.CtK(c6oj4, i4, 1);
        return length + 1 + i4;
    }

    public QK3 A02() {
        QK3[] qk3Arr;
        if (this.A0C) {
            QLA qla = this.A09;
            int i = qla.A05.A02;
            QK3 qk3 = qla.A06;
            if ((qk3 != null || ((qk3Arr = this.A0A.A03.A0B) != null && (qk3 = qk3Arr[i]) != null)) && qk3.A03) {
                return qk3;
            }
        }
        return null;
    }

    public void A03() {
        QLA qla = this.A09;
        qla.A01 = 0;
        qla.A04 = 0L;
        qla.A08 = false;
        qla.A07 = false;
        qla.A09 = false;
        qla.A06 = null;
        this.A01 = 0;
        this.A02 = 0;
        this.A00 = 0;
        this.A03 = 0;
        this.A0C = false;
    }

    public void A04(C52622PqT c52622PqT, QOX qox) {
        this.A0A = qox;
        this.A08 = c52622PqT;
        C133136No c133136NoA0N = AbstractC50863Ofy.A0N(qox.A03.A08);
        c133136NoA0N.A01(this.A0B);
        this.A07.AVT(AbstractC50863Ofy.A0O(c133136NoA0N));
        A03();
    }

    public boolean A05() {
        this.A01++;
        if (this.A0C) {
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
