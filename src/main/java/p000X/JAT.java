package p000X;

/* loaded from: classes8.dex */
public final class JAT {
    public int A00;
    public C41767JnC A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAT) {
                JAT jat = (JAT) obj;
                if (this.A00 != jat.A00 || !C24750yX.areEqual(this.A03, jat.A03) || !C24750yX.areEqual(this.A04, jat.A04) || !C24750yX.areEqual(this.A02, jat.A02) || !C24750yX.areEqual(this.A01, jat.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AnonymousClass001.A04(this.A04, AnonymousClass001.A04(this.A03, this.A00 * 31)) + C18P.A05(this.A02)) * 31) + AbstractC93734aB.A02(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SearchCitation(id=");
        sbA0k.append(this.A00);
        sbA0k.append(", title=");
        sbA0k.append(this.A03);
        sbA0k.append(", url=");
        sbA0k.append(this.A04);
        sbA0k.append(", displayName=");
        sbA0k.append(this.A02);
        sbA0k.append(", favicon=");
        return AnonymousClass001.A0a(this.A01, sbA0k);
    }
}
