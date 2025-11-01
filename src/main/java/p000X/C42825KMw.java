package p000X;

/* renamed from: X.KMw, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42825KMw implements InterfaceC44173KsH {
    public String A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42825KMw) {
                C42825KMw c42825KMw = (C42825KMw) obj;
                if (!C24750yX.areEqual(this.A00, c42825KMw.A00) || !C24750yX.areEqual(this.A01, c42825KMw.A01)) {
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
        return AbstractC36439HSu.A0s("AnimateMediaRendered(mediaId=", this.A00, ", requestId=", this.A01);
    }
}
