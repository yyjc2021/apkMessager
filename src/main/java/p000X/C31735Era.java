package p000X;

/* renamed from: X.Era, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C31735Era extends C0JW {
    public int A00;
    public int A01;
    public Boolean A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C31735Era) {
                C31735Era c31735Era = (C31735Era) obj;
                if (this.A01 != c31735Era.A01 || !C24750yX.areEqual(this.A04, c31735Era.A04) || !C24750yX.areEqual(this.A05, c31735Era.A05) || this.A00 != c31735Era.A00 || !C24750yX.areEqual(this.A03, c31735Era.A03) || !C24750yX.areEqual(this.A07, c31735Era.A07) || !C24750yX.areEqual(this.A02, c31735Era.A02) || !C24750yX.areEqual(this.A06, c31735Era.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((((this.A01 * 31) + C18P.A05(this.A04)) * 31) + C18P.A05(this.A05)) * 31) + this.A00) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A07)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A04(this.A06);
    }
}
