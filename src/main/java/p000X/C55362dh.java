package p000X;

/* renamed from: X.2dh */
/* loaded from: classes2.dex */
public final class C55362dh extends C0JW {
    public final int A00;
    public final long A01;
    public final String A02;
    public final String A03;

    public C55362dh(String str, int i, long j, String str2) {
        this.A02 = str;
        this.A00 = i;
        this.A01 = j;
        this.A03 = str2;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C55362dh) {
                C55362dh c55362dh = (C55362dh) obj;
                if (!C24750yX.areEqual(this.A02, c55362dh.A02) || this.A00 != c55362dh.A00 || this.A01 != c55362dh.A01 || !C24750yX.areEqual(this.A03, c55362dh.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass002.A01(this.A01, ((this.A02.hashCode() * 31) + this.A00) * 31) + C18P.A05(this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("QueryExpectation(query=");
        sbA0k.append(this.A02);
        sbA0k.append(", syncGroupID=");
        sbA0k.append(this.A00);
        sbA0k.append(", cacheRecencyTimestamp=");
        sbA0k.append(this.A01);
        sbA0k.append(", storedProcedureName=");
        sbA0k.append(this.A03);
        return C18P.A0o(sbA0k);
    }
}
