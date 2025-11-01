package p000X;

/* loaded from: classes8.dex */
public final class JA0 {
    public int A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof JA0) {
                JA0 ja0 = (JA0) obj;
                if (this.A00 != ja0.A00 || !C24750yX.areEqual(this.A01, ja0.A01) || !C24750yX.areEqual(this.A02, ja0.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((this.A00 * 31) + C18P.A05(this.A01)) * 31) + AbstractC93734aB.A04(this.A02);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ZeroBalanceDetectionHttpResponse(statusCode=");
        sbA0k.append(this.A00);
        sbA0k.append(", exceptionString=");
        sbA0k.append(this.A01);
        sbA0k.append(", redirectLocation=");
        return AbstractC22360AkL.A0t(this.A02, sbA0k);
    }
}
