package p000X;

/* loaded from: classes8.dex */
public final class J98 {
    public HYD A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J98) {
                J98 j98 = (J98) obj;
                if (!C24750yX.areEqual(this.A00, j98.A00) || !C24750yX.areEqual(this.A01, j98.A01)) {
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
        sbA0k.append("StreamTemplate(templateObject=");
        sbA0k.append(this.A00);
        sbA0k.append(", scopeKey=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
