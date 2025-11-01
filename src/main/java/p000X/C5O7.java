package p000X;

/* renamed from: X.5O7, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5O7 extends C0JW {
    public final C112375Oe A00;
    public final InterfaceC161537hH A01;
    public final InterfaceC21890AcA A02;
    public final InterfaceC161547hI A03;
    public final InterfaceC162797jO A04;
    public final C5O9 A05;
    public final C112415Ol A06;
    public final Number A07;
    public final Number A08;
    public final Number A09;
    public final String A0A;
    public final boolean A0B;

    public C5O7(C112375Oe c112375Oe, InterfaceC161537hH interfaceC161537hH, InterfaceC21890AcA interfaceC21890AcA, InterfaceC161547hI interfaceC161547hI, InterfaceC162797jO interfaceC162797jO, C5O9 c5o9, C112415Ol c112415Ol, Number number, Number number2, Number number3, String str, boolean z) {
        this.A04 = interfaceC162797jO;
        this.A02 = interfaceC21890AcA;
        this.A01 = interfaceC161537hH;
        this.A06 = c112415Ol;
        this.A00 = c112375Oe;
        this.A03 = interfaceC161547hI;
        this.A05 = c5o9;
        this.A09 = number;
        this.A08 = number2;
        this.A07 = number3;
        this.A0A = str;
        this.A0B = z;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C5O7) {
                C5O7 c5o7 = (C5O7) obj;
                if (!C24750yX.areEqual(this.A04, c5o7.A04) || !C24750yX.areEqual(this.A02, c5o7.A02) || !C24750yX.areEqual(this.A01, c5o7.A01) || !C24750yX.areEqual(this.A06, c5o7.A06) || !C24750yX.areEqual(this.A00, c5o7.A00) || !C24750yX.areEqual(this.A03, c5o7.A03) || !C24750yX.areEqual(this.A05, c5o7.A05) || !C24750yX.areEqual(this.A09, c5o7.A09) || !C24750yX.areEqual(this.A08, c5o7.A08) || !C24750yX.areEqual(this.A07, c5o7.A07) || !C24750yX.areEqual(this.A0A, c5o7.A0A) || this.A0B != c5o7.A0B) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iHashCode = ((((this.A04.hashCode() * 31) + this.A02.hashCode()) * 31) + this.A01.hashCode()) * 31;
        C112415Ol c112415Ol = this.A06;
        int iHashCode2 = (iHashCode + (c112415Ol == null ? 0 : c112415Ol.hashCode())) * 31;
        C112375Oe c112375Oe = this.A00;
        int iHashCode3 = (iHashCode2 + (c112375Oe == null ? 0 : c112375Oe.hashCode())) * 31;
        InterfaceC161547hI interfaceC161547hI = this.A03;
        int iHashCode4 = (iHashCode3 + (interfaceC161547hI == null ? 0 : interfaceC161547hI.hashCode())) * 31;
        C5O9 c5o9 = this.A05;
        int iHashCode5 = (iHashCode4 + (c5o9 == null ? 0 : c5o9.hashCode())) * 31;
        Number number = this.A09;
        int iHashCode6 = (iHashCode5 + (number == null ? 0 : number.hashCode())) * 31;
        Number number2 = this.A08;
        int iHashCode7 = (iHashCode6 + (number2 == null ? 0 : number2.hashCode())) * 31;
        Number number3 = this.A07;
        int iHashCode8 = (iHashCode7 + (number3 == null ? 0 : number3.hashCode())) * 31;
        String str = this.A0A;
        return ((iHashCode8 + (str != null ? str.hashCode() : 0)) * 31) + AbstractC56782gY.A02(this.A0B);
    }
}
