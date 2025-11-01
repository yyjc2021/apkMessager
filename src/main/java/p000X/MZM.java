package p000X;

/* loaded from: classes9.dex */
public final class MZM {
    public Object A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof MZM) {
                MZM mzm = (MZM) obj;
                if (!C24750yX.areEqual(this.A01, mzm.A01) || !C24750yX.areEqual(this.A00, mzm.A00)) {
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
        sbA0k.append("NonNullReportMetadata(path=");
        sbA0k.append(this.A01);
        sbA0k.append(AbstractC50862Ofx.A00(52));
        return AnonymousClass001.A0a(this.A00, sbA0k);
    }
}
