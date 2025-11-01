package p000X;

/* renamed from: X.JAb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C40332JAb {
    public int A00;
    public JZH A01;
    public Float A02;
    public Float A03;
    public String A04;
    public String A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40332JAb) {
                C40332JAb c40332JAb = (C40332JAb) obj;
                if (!C24750yX.areEqual(this.A05, c40332JAb.A05) || !C24750yX.areEqual(this.A04, c40332JAb.A04) || !C24750yX.areEqual(this.A01, c40332JAb.A01) || !C24750yX.areEqual(this.A02, c40332JAb.A02) || !C24750yX.areEqual(this.A03, c40332JAb.A03) || this.A00 != c40332JAb.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((C18P.A05(this.A05) * 31) + C18P.A05(this.A04)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + AnonymousClass001.A00(this.A02)) * 31) + AbstractC93734aB.A02(this.A03)) * 31) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PlaceData(name=");
        sbA0k.append(this.A05);
        sbA0k.append(", description=");
        sbA0k.append(this.A04);
        sbA0k.append(", address=");
        sbA0k.append(this.A01);
        sbA0k.append(", latitude=");
        sbA0k.append(this.A02);
        sbA0k.append(AbstractC50862Ofx.A00(51));
        sbA0k.append(this.A03);
        sbA0k.append(", locationNumericIndex=");
        return AbstractC36440HSv.A0h(sbA0k, this.A00);
    }
}
