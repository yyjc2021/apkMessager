package p000X;

/* renamed from: X.9HH */
/* loaded from: classes5.dex */
public final class C9HH extends C0JW {
    public int A00;
    public int A01;
    public long A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public boolean A08;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HH) {
                C9HH c9hh = (C9HH) obj;
                if (!C24750yX.areEqual(this.A07, c9hh.A07) || this.A02 != c9hh.A02 || this.A01 != c9hh.A01 || this.A00 != c9hh.A00 || this.A08 != c9hh.A08 || !C24750yX.areEqual(this.A06, c9hh.A06) || !C24750yX.areEqual(this.A04, c9hh.A04) || !C24750yX.areEqual(this.A05, c9hh.A05) || !C24750yX.areEqual(this.A03, c9hh.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AbstractC56782gY.A01((((AnonymousClass002.A01(this.A02, AbstractC93734aB.A03(this.A07)) + this.A01) * 31) + this.A00) * 31, this.A08) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A05)) * 31) + AbstractC93734aB.A04(this.A03);
    }
}
