package p000X;

/* loaded from: classes8.dex */
public final class J96 {
    public JAV A00;
    public CZA A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J96) {
                J96 j96 = (J96) obj;
                if (!C24750yX.areEqual(this.A01, j96.A01) || !C24750yX.areEqual(this.A00, j96.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, C18N.A06(this.A01));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TooltipInfo(tooltipPositionInfo=");
        sbA0k.append(this.A01);
        sbA0k.append(", tooltipAttributes=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
