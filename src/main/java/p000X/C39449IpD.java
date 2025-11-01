package p000X;

/* renamed from: X.IpD, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C39449IpD extends AbstractC40102J0r {
    public String A00;
    public String A01;
    public String A02;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C39449IpD) {
                C39449IpD c39449IpD = (C39449IpD) obj;
                if (!C24750yX.areEqual(this.A00, c39449IpD.A00) || !C24750yX.areEqual(this.A01, c39449IpD.A01) || !C24750yX.areEqual(this.A02, c39449IpD.A02)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A02, AnonymousClass001.A04(this.A01, AbstractC93734aB.A03(this.A00)));
    }

    public String toString() {
        return AbstractC10760Rg.A14("Success(mediaUrl=", this.A00, ", requestId=", this.A01, ", responseId=", this.A02, ')');
    }
}
