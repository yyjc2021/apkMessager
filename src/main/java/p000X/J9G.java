package p000X;

/* loaded from: classes8.dex */
public final class J9G {
    public Integer A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof J9G) {
                J9G j9g = (J9G) obj;
                if (!C24750yX.areEqual(this.A01, j9g.A01) || !C24750yX.areEqual(this.A00, j9g.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A01) + AnonymousClass001.A00(this.A00);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("AnnotationKey(name=");
        sbA0k.append(this.A01);
        sbA0k.append(", instanceKey=");
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
