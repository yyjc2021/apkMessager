package p000X;

/* renamed from: X.SHs, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56561SHs extends C0JW implements U8T {
    public long A00;
    public String A01;
    public String A02;
    public String A03;

    @Override // p000X.U8T
    public long BD4() {
        return this.A00;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C56561SHs) {
                C56561SHs c56561SHs = (C56561SHs) obj;
                if (this.A00 != c56561SHs.A00 || !C24750yX.areEqual(this.A02, c56561SHs.A02) || !C24750yX.areEqual(this.A03, c56561SHs.A03) || !C24750yX.areEqual(this.A01, c56561SHs.A01)) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return AnonymousClass001.A04(this.A03, AnonymousClass001.A04(this.A02, AbstractC22358AkJ.A03(this.A00))) + C18P.A05(this.A01);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MDCoreThreadFolderUpdateDelta(sequenceId=");
        AbstractC56225RyY.A17(this.A00, sbA0k);
        sbA0k.append(this.A02);
        sbA0k.append(", updatedFolder=");
        sbA0k.append(this.A03);
        sbA0k.append(", offlineThreadingId=");
        return AbstractC22360AkL.A0t(this.A01, sbA0k);
    }
}
