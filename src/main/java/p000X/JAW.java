package p000X;

/* loaded from: classes8.dex */
public final class JAW {
    public int A00;
    public C49535NqC A01;
    public C42490K9o A02;
    public volatile C2HB A03;
    public volatile C2G5 A04;
    public volatile C20H A05;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JAW) {
                JAW jaw = (JAW) obj;
                if (this.A00 != jaw.A00 || !C24750yX.areEqual(this.A05, jaw.A05) || !C24750yX.areEqual(this.A04, jaw.A04) || !C24750yX.areEqual(this.A03, jaw.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((this.A00 * 31) + (this.A05 == null ? 0 : this.A05.hashCode())) * 31) + (this.A04 == null ? 0 : this.A04.hashCode())) * 31) + (this.A03 != null ? this.A03.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("NestedLithoTreeState(id=");
        sbA0k.append(this.A00);
        sbA0k.append(C18M.A00(653));
        sbA0k.append(this.A05);
        sbA0k.append(", currentResolveResult=");
        sbA0k.append(this.A04);
        sbA0k.append(C18M.A00(643));
        return AnonymousClass001.A0a(this.A03, sbA0k);
    }
}
