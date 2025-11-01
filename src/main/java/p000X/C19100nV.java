package p000X;

/* renamed from: X.0nV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C19100nV {
    public String A00;
    public boolean A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C19100nV) {
                C19100nV c19100nV = (C19100nV) obj;
                if (this.A01 != c19100nV.A01 || !C24750yX.areEqual(this.A00, c19100nV.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((this.A01 ? 1231 : 1237) * 31) + this.A00.hashCode();
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("TrustBoundaryResult(isTrusted=");
        sbA0k.append(this.A01);
        sbA0k.append(", reason=");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0g(sbA0k, ')');
    }
}
