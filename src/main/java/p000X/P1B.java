package p000X;

/* loaded from: classes10.dex */
public final class P1B extends C0JW {
    public boolean A08 = false;
    public boolean A05 = false;
    public boolean A07 = false;
    public long A01 = -1;
    public long A00 = -1;
    public long A03 = -1;
    public long A02 = -1;
    public boolean A06 = false;
    public Long A04 = null;
    public boolean A09 = false;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof P1B) {
                P1B p1b = (P1B) obj;
                if (this.A08 != p1b.A08 || this.A05 != p1b.A05 || this.A07 != p1b.A07 || this.A01 != p1b.A01 || this.A00 != p1b.A00 || this.A03 != p1b.A03 || this.A02 != p1b.A02 || this.A06 != p1b.A06 || !C24750yX.areEqual(this.A04, p1b.A04) || this.A09 != p1b.A09) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return ((AbstractC56782gY.A01(AnonymousClass002.A01(this.A02, AnonymousClass002.A01(this.A03, AnonymousClass002.A01(this.A00, AnonymousClass002.A01(this.A01, AbstractC56782gY.A01(AbstractC56782gY.A01(AbstractC56782gY.A02(this.A08) * 31, this.A05), this.A07))))), this.A06) + AnonymousClass001.A00(this.A04)) * 31) + AbstractC56782gY.A02(this.A09);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("SeekState(seekInProgress=");
        sbA0k.append(this.A08);
        sbA0k.append(", isBackwardSeeking=");
        sbA0k.append(this.A05);
        sbA0k.append(", isTrimming=");
        sbA0k.append(this.A07);
        sbA0k.append(", currentSeekTargetPosPtsUs=");
        sbA0k.append(this.A01);
        sbA0k.append(", currentPlayerPosPtsUs=");
        sbA0k.append(this.A00);
        sbA0k.append(", prevSeekTargetPosPtsUs=");
        sbA0k.append(this.A03);
        sbA0k.append(", lastBackSeekRequest=");
        sbA0k.append(this.A02);
        sbA0k.append(", isSeekInterrupted=");
        sbA0k.append(this.A06);
        sbA0k.append(", nextSeekPositionPtsUs=");
        sbA0k.append(this.A04);
        sbA0k.append(", wasPreviousSeekInterrupted=");
        return AbstractC36440HSv.A0i(sbA0k, this.A09);
    }
}
