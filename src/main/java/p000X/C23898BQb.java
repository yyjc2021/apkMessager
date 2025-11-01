package p000X;

/* renamed from: X.BQb, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C23898BQb extends C0JW {
    public Long A00;
    public Long A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;
    public String A08;
    public String A09;
    public String A0A;
    public String A0B;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23898BQb) {
                C23898BQb c23898BQb = (C23898BQb) obj;
                if (!C24750yX.areEqual(this.A08, c23898BQb.A08) || !C24750yX.areEqual(this.A07, c23898BQb.A07) || !C24750yX.areEqual(this.A06, c23898BQb.A06) || !C24750yX.areEqual(this.A05, c23898BQb.A05) || !C24750yX.areEqual(this.A04, c23898BQb.A04) || !C24750yX.areEqual(this.A00, c23898BQb.A00) || !C24750yX.areEqual(this.A0B, c23898BQb.A0B) || !C24750yX.areEqual(this.A0A, c23898BQb.A0A) || !C24750yX.areEqual(this.A09, c23898BQb.A09) || !C24750yX.areEqual(this.A01, c23898BQb.A01) || !C24750yX.areEqual(this.A02, c23898BQb.A02) || !C24750yX.areEqual(this.A03, c23898BQb.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((((AnonymousClass001.A04(this.A0A, AnonymousClass001.A04(this.A0B, (((AnonymousClass001.A04(this.A05, AnonymousClass001.A04(this.A06, AnonymousClass001.A04(this.A07, AbstractC93734aB.A03(this.A08)))) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A00)) * 31)) + C18P.A05(this.A09)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A04(this.A03);
    }
}
