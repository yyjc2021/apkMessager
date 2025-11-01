package p000X;

/* renamed from: X.QOc, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53561QOc {
    public int A00;
    public int A01;
    public Object A02;
    public Object A03;
    public Object A04;
    public boolean A05;
    public volatile int A06;
    public volatile int A07;
    public volatile int A08;
    public volatile byte[] A09;

    public static final void A00(C53561QOc c53561QOc, int i) {
        int iA01 = i - ((c53561QOc.A07 - 1) - c53561QOc.A01());
        if (iA01 > 0) {
            int i2 = c53561QOc.A00;
            while (i2 < iA01) {
                i2 += i2;
            }
            int i3 = c53561QOc.A07 + i2;
            if (i3 <= c53561QOc.A01 + 1) {
                byte[] bArr = new byte[i3];
                synchronized (c53561QOc.A02) {
                    int iA012 = c53561QOc.A01();
                    if (c53561QOc.A08 > c53561QOc.A06) {
                        System.arraycopy(c53561QOc.A09, c53561QOc.A06, bArr, 0, iA012);
                    } else {
                        int i4 = c53561QOc.A07 - c53561QOc.A06;
                        System.arraycopy(c53561QOc.A09, c53561QOc.A06, bArr, 0, i4);
                        int i5 = c53561QOc.A08;
                        if (i5 > 0) {
                            System.arraycopy(c53561QOc.A09, 0, bArr, i4, i5);
                        }
                    }
                    c53561QOc.A06 = 0;
                    c53561QOc.A08 = iA012;
                    c53561QOc.A09 = bArr;
                    c53561QOc.A07 = i3;
                    c53561QOc.hashCode();
                }
            }
        }
    }

    public final int A01() {
        return this.A08 >= this.A06 ? this.A08 - this.A06 : (this.A07 - this.A06) + this.A08;
    }
}
