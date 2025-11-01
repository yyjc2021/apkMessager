package p000X;

/* renamed from: X.J9z */
/* loaded from: classes8.dex */
public final class C40330J9z {
    public int A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C40330J9z) {
                C40330J9z c40330J9z = (C40330J9z) obj;
                if (this.A00 != c40330J9z.A00 || !C24750yX.areEqual(this.A02, c40330J9z.A02) || !C24750yX.areEqual(this.A01, c40330J9z.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A02, ((this.A00 * 31) + AbstractC56782gY.A00()) * 31 * 31) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LoggingAnnotations(carrierId=");
        sbA0k.append(this.A00);
        AbstractC165647oU.A1K(sbA0k, ", isAppInBackground=");
        AbstractC36440HSv.A1S(sbA0k, ", joinId=");
        sbA0k.append(", networkType=");
        sbA0k.append(this.A02);
        sbA0k.append(", eligibilityHash=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
