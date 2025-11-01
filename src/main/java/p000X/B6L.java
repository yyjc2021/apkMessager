package p000X;

/* loaded from: classes6.dex */
public final class B6L extends CPA {
    public Object A00;
    public Object A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof B6L) {
                B6L b6l = (B6L) obj;
                if (!C24750yX.areEqual(this.A01, b6l.A01) || !C24750yX.areEqual(this.A00, b6l.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C18N.A07(this.A00, C18N.A06(this.A01));
    }
}
