package p000X;

/* renamed from: X.7MY */
/* loaded from: classes4.dex */
public final class C7MY extends AbstractC40254J6r {
    public JAT A00;
    public String A01;

    @Override // p000X.AbstractC40254J6r
    public String A00() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C7MY) {
                C7MY c7my = (C7MY) obj;
                if (!C24750yX.areEqual(this.A00, c7my.A00) || !C24750yX.areEqual(this.A01, c7my.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, C18N.A06(this.A00));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("CitationEntity(citation=");
        sbA0k.append(this.A00);
        sbA0k.append(", key=");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }
}
