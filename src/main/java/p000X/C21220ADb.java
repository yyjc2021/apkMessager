package p000X;

/* renamed from: X.ADb, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C21220ADb implements InterfaceC21880Abz {
    public int A00;
    public InterfaceC78183kB A01;

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C21220ADb) {
                C21220ADb c21220ADb = (C21220ADb) obj;
                if (!C24750yX.areEqual(this.A01, c21220ADb.A01) || this.A00 != c21220ADb.A00) {
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (C2N6.A04(this.A01, 1268) * 31) + this.A00;
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AbstractC165647oU.A1K(sbA0k, "CallBackgroundViewState{blurEnabled=");
        sbA0k.append(", threadTileViewData=");
        sbA0k.append(this.A01);
        sbA0k.append(", tintColor=");
        sbA0k.append(this.A00);
        return C18O.A0n(sbA0k);
    }
}
