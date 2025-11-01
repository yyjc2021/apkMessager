package p000X;

/* renamed from: X.1fR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C35171fR extends C0JW {
    public final BTP A00;
    public final C2OO A01;
    public final String A02;
    public final String A03;
    public final String A04;

    public C35171fR(BTP btp, C2OO c2oo, String str, String str2, String str3) {
        this.A04 = str;
        this.A03 = str2;
        this.A01 = c2oo;
        this.A02 = str3;
        this.A00 = btp;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C35171fR) {
                C35171fR c35171fR = (C35171fR) obj;
                if (!C24750yX.areEqual(this.A04, c35171fR.A04) || !C24750yX.areEqual(this.A03, c35171fR.A03) || this.A01 != c35171fR.A01 || !C24750yX.areEqual(this.A02, c35171fR.A02) || !C24750yX.areEqual(this.A00, c35171fR.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA05 = ((((((C18P.A05(this.A04) * 31) + C18P.A05(this.A03)) * 31) + AnonymousClass001.A00(this.A01)) * 31) + C18P.A05(this.A02)) * 31;
        BTP btp = this.A00;
        return iA05 + (btp != null ? btp.hashCode() : 0);
    }

    public C35171fR() {
        this(null, null, null, null, null);
    }
}
