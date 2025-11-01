package p000X;

/* renamed from: X.JrX */
/* loaded from: classes8.dex */
public final class C41908JrX {
    public final String A00;
    public final boolean A01;
    public final String A02;
    public final String A03;
    public final String A04;
    public final boolean A05;

    public C41908JrX() {
        this(null, null, false, false, null, null);
    }

    public static C41908JrX A00() {
        return new C41908JrX(null, null, false, false, null, null);
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C41908JrX) {
                C41908JrX c41908JrX = (C41908JrX) obj;
                if (!C24750yX.areEqual(this.A04, c41908JrX.A04) || !C24750yX.areEqual(this.A00, c41908JrX.A00) || !C24750yX.areEqual(this.A02, c41908JrX.A02) || this.A01 != c41908JrX.A01 || this.A05 != c41908JrX.A05 || !C24750yX.areEqual(this.A03, c41908JrX.A03)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (AbstractC56782gY.A01(AbstractC56782gY.A01(((((C18P.A05(this.A04) * 31) + C18P.A05(this.A00)) * 31) + C18P.A05(this.A02)) * 31, this.A01), this.A05) * 31) + AbstractC93734aB.A04(this.A03);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("PageInfo(startCursor=");
        sbA0k.append(this.A04);
        sbA0k.append(", endCursor=");
        sbA0k.append(this.A00);
        sbA0k.append(", deltaCursor=");
        sbA0k.append(this.A02);
        sbA0k.append(", hasNextPage=");
        sbA0k.append(this.A01);
        sbA0k.append(", hasPreviousPage=");
        sbA0k.append(this.A05);
        AbstractC36440HSv.A1R(sbA0k, ", nextPageSize=");
        sbA0k.append(", paginationError=");
        return AbstractC22360AkL.A0t(this.A03, sbA0k);
    }

    public C41908JrX(String str, String str2, boolean z, boolean z2, String str3, String str4) {
        this.A04 = str;
        this.A00 = str2;
        this.A02 = str3;
        this.A01 = z;
        this.A05 = z2;
        this.A03 = str4;
    }
}
