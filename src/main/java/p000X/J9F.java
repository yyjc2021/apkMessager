package p000X;

/* loaded from: classes8.dex */
public final class J9F {
    public long A00;
    public Object A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9F) {
                J9F j9f = (J9F) obj;
                if (!C24750yX.areEqual(this.A01, j9f.A01) || this.A00 != j9f.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A06(this.A01) + C18O.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AnnotationEntry(value=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC22351AkC.A00(9));
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
