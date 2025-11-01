package p000X;

/* renamed from: X.7Ma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C155057Ma extends AbstractC40254J6r {
    public C40344JAn A00;
    public String A01;

    @Override // p000X.AbstractC40254J6r
    public String A00() {
        return this.A01;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C155057Ma) {
                C155057Ma c155057Ma = (C155057Ma) obj;
                if (!C24750yX.areEqual(this.A00, c155057Ma.A00) || !C24750yX.areEqual(this.A01, c155057Ma.A01)) {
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
        sbA0k.append("LatexEntity(latex=");
        sbA0k.append(this.A00);
        sbA0k.append(", key=");
        sbA0k.append(this.A01);
        return C18P.A0o(sbA0k);
    }
}
