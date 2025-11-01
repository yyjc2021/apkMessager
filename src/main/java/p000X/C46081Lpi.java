package p000X;

import java.util.Set;

/* renamed from: X.Lpi, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46081Lpi extends C0JW {
    public int A00;
    public EnumC46576MGd A01;
    public String A02;
    public String A03;
    public Set A04;
    public boolean A05;
    public boolean A06;
    public boolean A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46081Lpi) {
                C46081Lpi c46081Lpi = (C46081Lpi) obj;
                if (!C24750yX.areEqual(this.A03, c46081Lpi.A03) || this.A01 != c46081Lpi.A01 || !C24750yX.areEqual(this.A02, c46081Lpi.A02) || !C24750yX.areEqual(this.A04, c46081Lpi.A04) || this.A07 != c46081Lpi.A07 || this.A00 != c46081Lpi.A00 || this.A05 != c46081Lpi.A05 || this.A06 != c46081Lpi.A06) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC56782gY.A01(AbstractC56782gY.A01((AbstractC56782gY.A01(AnonymousClass002.A03(this.A04, (AnonymousClass002.A03(this.A01, AbstractC93734aB.A03(this.A03)) + C18P.A05(this.A02)) * 31), this.A07) + this.A00) * 31, this.A05), this.A06) * 31;
    }
}
