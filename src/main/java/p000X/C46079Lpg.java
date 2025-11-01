package p000X;

/* renamed from: X.Lpg, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C46079Lpg extends C0JW {
    public C4JT A00;
    public C99014ju A01;
    public C4DV A02;
    public Boolean A03;
    public String A04;
    public String A05;
    public String A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C46079Lpg) {
                C46079Lpg c46079Lpg = (C46079Lpg) obj;
                if (!C24750yX.areEqual(this.A00, c46079Lpg.A00) || !C24750yX.areEqual(this.A02, c46079Lpg.A02) || !C24750yX.areEqual(this.A01, c46079Lpg.A01) || !C24750yX.areEqual(this.A04, c46079Lpg.A04) || !C24750yX.areEqual(this.A03, c46079Lpg.A03) || !C24750yX.areEqual(this.A05, c46079Lpg.A05) || !C24750yX.areEqual(this.A06, c46079Lpg.A06)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A06, AnonymousClass001.A04(this.A05, (((((AnonymousClass002.A03(this.A02, C18N.A06(this.A00)) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A02(this.A03)) * 31));
    }
}
