package p000X;

/* renamed from: X.KLd, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42780KLd implements InterfaceC44166KsA {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42780KLd) {
                C42780KLd c42780KLd = (C42780KLd) obj;
                if (!C24750yX.areEqual(this.A00, c42780KLd.A00) || !C24750yX.areEqual(this.A02, c42780KLd.A02) || !C24750yX.areEqual(this.A03, c42780KLd.A03) || !C24750yX.areEqual(this.A01, c42780KLd.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((((AbstractC93734aB.A03(this.A00) + C18P.A05(this.A02)) * 31) + C18P.A05(this.A03)) * 31) + AbstractC93734aB.A04(this.A01);
    }

    public String toString() {
        return AbstractC10760Rg.A17("LogImagineMediaImpression(mediaId=", this.A00, ", promptSubmissionEventId=", this.A02, ", requestId=", this.A03, ", promptId=", this.A01);
    }
}
