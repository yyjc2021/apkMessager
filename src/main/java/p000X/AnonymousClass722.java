package p000X;

/* renamed from: X.722, reason: invalid class name */
/* loaded from: classes4.dex */
public final class AnonymousClass722 extends C0JW implements InterfaceC21900AcK {
    public Integer A00;
    public Integer A01;
    public String A02;
    public boolean A03;
    public boolean A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof AnonymousClass722) {
                AnonymousClass722 anonymousClass722 = (AnonymousClass722) obj;
                if (this.A07 != anonymousClass722.A07 || this.A04 != anonymousClass722.A04 || this.A03 != anonymousClass722.A03 || !C24750yX.areEqual(this.A02, anonymousClass722.A02) || this.A05 != anonymousClass722.A05 || !C24750yX.areEqual(this.A00, anonymousClass722.A00) || !C24750yX.areEqual(this.A01, anonymousClass722.A01) || this.A06 != anonymousClass722.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A00((((AbstractC56782gY.A01((AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC93734aB.A06(this.A07), this.A04), this.A03) + C18P.A05(this.A02)) * 31, this.A05) + AnonymousClass001.A00(this.A00)) * 31) + AbstractC93734aB.A02(this.A01)) * 31, this.A06);
    }
}
