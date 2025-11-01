package p000X;

/* renamed from: X.BQh */
/* loaded from: classes6.dex */
public final class C23904BQh extends C0JW {
    public int A00;
    public int A01;
    public int A02;
    public String A03;
    public String A04;
    public String A05;
    public String A06;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C23904BQh) {
                C23904BQh c23904BQh = (C23904BQh) obj;
                if (!C24750yX.areEqual(this.A05, c23904BQh.A05) || !C24750yX.areEqual(this.A06, c23904BQh.A06) || !C24750yX.areEqual(this.A04, c23904BQh.A04) || !C24750yX.areEqual(this.A03, c23904BQh.A03) || this.A01 != c23904BQh.A01 || this.A00 != c23904BQh.A00 || this.A02 != c23904BQh.A02) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((((((C18P.A05(this.A05) * 31) + C18P.A05(this.A06)) * 31) + C18P.A05(this.A04)) * 31) + AbstractC93734aB.A04(this.A03)) * 31) + this.A01) * 31) + this.A00) * 31) + this.A02;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("VideoMetadata(description=");
        sbA0k.append(this.A05);
        sbA0k.append(", profilePictureUrl=");
        sbA0k.append(this.A06);
        sbA0k.append(", authorName=");
        sbA0k.append(this.A04);
        sbA0k.append(", authorId=");
        sbA0k.append(this.A03);
        sbA0k.append(", likeCount=");
        sbA0k.append(this.A01);
        sbA0k.append(", commentCount=");
        sbA0k.append(this.A00);
        sbA0k.append(", reshareCount=");
        sbA0k.append(this.A02);
        return C18P.A0o(sbA0k);
    }
}
