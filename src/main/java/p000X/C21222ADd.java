package p000X;

/* renamed from: X.ADd, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21222ADd implements InterfaceC21880Abz {
    public String A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C21222ADd) {
                C21222ADd c21222ADd = (C21222ADd) obj;
                if (this.A01 != c21222ADd.A01 || this.A02 != c21222ADd.A02 || this.A03 != c21222ADd.A03 || !C24750yX.areEqual(this.A00, c21222ADd.A00)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return C2N6.A04(this.A00, C2N6.A02(C2N6.A02((C2N6.A05(this.A01) * 31) + 1237, this.A02), this.A03));
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("DominantSpeakerModeParticipantContainerViewState{isDominant=");
        sbA0k.append(this.A01);
        AbstractC165647oU.A1K(sbA0k, ", isDualStreamScreenSharing=");
        sbA0k.append(", isLockIconVisible=");
        sbA0k.append(this.A02);
        sbA0k.append(", isScreenSharing=");
        sbA0k.append(this.A03);
        sbA0k.append(", participantId=");
        return AbstractC165647oU.A0b(this.A00, sbA0k);
    }
}
