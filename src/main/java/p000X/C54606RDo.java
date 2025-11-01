package p000X;

/* renamed from: X.RDo, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54606RDo implements InterfaceC55882Rrd {
    public final int A00;
    public final InterfaceC56188Rxm A01;
    public final String A02;
    public final Object[] A03;

    public C54606RDo(InterfaceC56188Rxm interfaceC56188Rxm, String str, Object[] objArr) {
        char cCharAt;
        this.A01 = interfaceC56188Rxm;
        this.A02 = str;
        this.A03 = objArr;
        int iCharAt = str.charAt(0);
        if (iCharAt >= 55296) {
            int iA06 = iCharAt & 8191;
            int i = 1;
            int i2 = 13;
            while (true) {
                int i3 = i + 1;
                cCharAt = str.charAt(i);
                if (cCharAt < '\ud800') {
                    break;
                }
                iA06 = AbstractC50863Ofy.A06(cCharAt, i2, iA06);
                i2 += 13;
                i = i3;
            }
            iCharAt = iA06 | (cCharAt << i2);
        }
        this.A00 = iCharAt;
    }

    public final String A00() {
        return this.A02;
    }

    public final Object[] A01() {
        return this.A03;
    }

    @Override // p000X.InterfaceC55882Rrd
    public final InterfaceC56188Rxm DNU() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55882Rrd
    public final boolean DNq() {
        return (this.A00 & 2) == 2;
    }

    @Override // p000X.InterfaceC55882Rrd
    public final int DNt() {
        int i = this.A00;
        if ((i & 1) != 0) {
            return 1;
        }
        return (i & 4) == 4 ? 3 : 2;
    }
}
