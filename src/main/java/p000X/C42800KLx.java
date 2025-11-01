package p000X;

/* renamed from: X.KLx, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42800KLx implements InterfaceC44168KsC {
    public int A00;
    public String A01;
    public String A02;
    public String A03;
    public String A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42800KLx) {
                C42800KLx c42800KLx = (C42800KLx) obj;
                if (!C24750yX.areEqual(this.A02, c42800KLx.A02) || !C24750yX.areEqual(this.A03, c42800KLx.A03) || this.A00 != c42800KLx.A00 || !C24750yX.areEqual(this.A04, c42800KLx.A04) || !C24750yX.areEqual(this.A01, c42800KLx.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, AnonymousClass001.A04(this.A04, (AnonymousClass001.A04(this.A03, AbstractC93734aB.A03(this.A02)) + this.A00) * 31));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("LogSuggestionTileTap(sectionId=");
        sbA0k.append(this.A02);
        sbA0k.append(", tileId=");
        sbA0k.append(this.A03);
        sbA0k.append(", tileIndex=");
        sbA0k.append(this.A00);
        sbA0k.append(", tileText=");
        sbA0k.append(this.A04);
        sbA0k.append(", intent=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
