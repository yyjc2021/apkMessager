package p000X;

/* renamed from: X.80k */
/* loaded from: classes5.dex */
public final class C1718880k {
    public long A00;
    public long A01;
    public String A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C1718880k) {
                C1718880k c1718880k = (C1718880k) obj;
                if (this.A03 != c1718880k.A03 || !C24750yX.areEqual(this.A02, c1718880k.A02) || this.A01 != c1718880k.A01 || this.A00 != c1718880k.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        int iA01 = AnonymousClass002.A01(this.A01, AnonymousClass001.A04(this.A02, AbstractC56782gY.A01(AbstractC56782gY.A00() * 31, this.A03)));
        long j = this.A00;
        return iA01 + ((int) (j ^ (j >>> 32)));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AbstractC165647oU.A1K(sbA0k, "StickerTypeaheadConfigParams(getStickerConcurrently=");
        sbA0k.append(", typeaheadLibEnabled=");
        sbA0k.append(this.A03);
        sbA0k.append(", liveRules=");
        sbA0k.append(this.A02);
        sbA0k.append(", triggerMinLen=");
        sbA0k.append(this.A01);
        sbA0k.append(", triggerMaxWord=");
        sbA0k.append(this.A00);
        return C18P.A0o(sbA0k);
    }
}
