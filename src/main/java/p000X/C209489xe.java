package p000X;

/* renamed from: X.9xe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C209489xe {
    public final int A00;
    public final int A01;
    public final int A02;
    public final int A03;
    public final int A04;
    public final InterfaceC22127AgD A05;
    public final C9ZB A06;
    public final InterfaceC44356KvJ A07;
    public final String A08;
    public final boolean A09;

    public C209489xe(C186938qr c186938qr) {
        this.A07 = c186938qr.A07;
        this.A00 = c186938qr.A00;
        this.A01 = c186938qr.A01;
        this.A02 = c186938qr.A02;
        this.A03 = c186938qr.A03;
        InterfaceC22127AgD interfaceC22127AgD = c186938qr.A05;
        C2N6.A07(interfaceC22127AgD, "listener");
        this.A05 = interfaceC22127AgD;
        this.A09 = c186938qr.A09;
        String str = c186938qr.A08;
        C2N6.A07(str, "title");
        this.A08 = str;
        this.A04 = c186938qr.A04;
        C9ZB c9zb = c186938qr.A06;
        C2N6.A07(c9zb, "type");
        this.A06 = c9zb;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C209489xe) {
                C209489xe c209489xe = (C209489xe) obj;
                if (!C24750yX.areEqual(this.A07, c209489xe.A07) || this.A00 != c209489xe.A00 || this.A01 != c209489xe.A01 || this.A02 != c209489xe.A02 || this.A03 != c209489xe.A03 || !C24750yX.areEqual(this.A05, c209489xe.A05) || this.A09 != c209489xe.A09 || !C24750yX.areEqual(this.A08, c209489xe.A08) || this.A04 != c209489xe.A04 || this.A06 != c209489xe.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA04 = (C2N6.A04(this.A08, C2N6.A02(C2N6.A04(this.A05, (((((((C2N6.A03(this.A07) * 31) + this.A00) * 31) + this.A01) * 31) + this.A02) * 31) + this.A03), this.A09)) * 31) + this.A04;
        return (iA04 * 31) + AbstractC165647oU.A08(this.A06);
    }
}
