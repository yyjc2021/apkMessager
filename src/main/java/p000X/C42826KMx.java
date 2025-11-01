package p000X;

/* renamed from: X.KMx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42826KMx implements InterfaceC44173KsH {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42826KMx) {
                C42826KMx c42826KMx = (C42826KMx) obj;
                if (!C24750yX.areEqual(this.A00, c42826KMx.A00) || !C24750yX.areEqual(this.A01, c42826KMx.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A03(this.A00) + C18P.A05(this.A01);
    }

    public String toString() {
        return AbstractC36439HSu.A0s("EditMediaRendered(mediaId=", this.A00, ", requestId=", this.A01);
    }
}
