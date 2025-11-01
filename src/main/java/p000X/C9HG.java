package p000X;

/* renamed from: X.9HG */
/* loaded from: classes5.dex */
public final class C9HG extends C0JW {
    public Integer A00;
    public Integer A01;
    public String A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;
    public String A07;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C9HG) {
                C9HG c9hg = (C9HG) obj;
                if (!C24750yX.areEqual(this.A06, c9hg.A06) || !C24750yX.areEqual(this.A07, c9hg.A07) || !C24750yX.areEqual(this.A01, c9hg.A01) || !C24750yX.areEqual(this.A03, c9hg.A03) || !C24750yX.areEqual(this.A04, c9hg.A04) || !C24750yX.areEqual(this.A00, c9hg.A00) || !C24750yX.areEqual(this.A05, c9hg.A05) || !C24750yX.areEqual(this.A02, c9hg.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass001.A04(this.A05, ((((((((((C18P.A05(this.A06) * 31) + C18P.A05(this.A07)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A03)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A02(this.A00)) * 31));
    }
}
