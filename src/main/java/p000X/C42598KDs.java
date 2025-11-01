package p000X;

/* renamed from: X.KDs */
/* loaded from: classes8.dex */
public final class C42598KDs implements InterfaceC21880Abz {
    public long A00;
    public String A01;
    public boolean A02;
    public boolean A03;
    public boolean A04;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C42598KDs) {
                C42598KDs c42598KDs = (C42598KDs) obj;
                if (this.A00 != c42598KDs.A00 || !C24750yX.areEqual(this.A01, c42598KDs.A01) || this.A02 != c42598KDs.A02 || this.A03 != c42598KDs.A03 || this.A04 != c42598KDs.A04) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A02(C2N6.A02(C2N6.A02(C2N6.A04(this.A01, C18O.A00(this.A00) + 31), this.A02), this.A03), this.A04);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MediaSyncAutoPlayViewState{autoPlayDuration=");
        sbA0k.append(this.A00);
        sbA0k.append(", autoPlayImageUrl=");
        sbA0k.append(this.A01);
        sbA0k.append(", autoPlayIsCancelled=");
        sbA0k.append(this.A02);
        sbA0k.append(", isAutoPlayDataLoaded=");
        sbA0k.append(this.A03);
        sbA0k.append(", isInPipOrChicletMode=");
        return AbstractC165647oU.A0c(sbA0k, this.A04);
    }
}
