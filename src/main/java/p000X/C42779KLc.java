package p000X;

/* renamed from: X.KLc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C42779KLc implements InterfaceC44166KsA {
    public int A00;
    public String A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42779KLc) {
                C42779KLc c42779KLc = (C42779KLc) obj;
                if (this.A00 != c42779KLc.A00 || !C24750yX.areEqual(this.A01, c42779KLc.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AbstractC93734aB.A05(this.A01, this.A00 * 31);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ErrorMaxBottomSheetItemsSelected(maxCount=");
        sbA0k.append(this.A00);
        sbA0k.append(", category=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
