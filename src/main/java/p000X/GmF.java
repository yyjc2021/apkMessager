package p000X;

/* loaded from: classes7.dex */
public final class GmF implements HPA {

    /* renamed from: $t */
    public final int f1870$t;
    public final Object A00;

    public GmF(int i) {
        this.f1870$t = i;
    }

    @Override // p000X.HPA
    public void C4O(Throwable th) {
        switch (this.f1870$t) {
            case 0:
            case 1:
            case 2:
            case 3:
                C24750yX.A0G(th, 0);
                ((HPA) this.A00).C4O(th);
                return;
            case 4:
                C24750yX.A0G(th, 0);
                C18960nH.A0H("MontageViewerSeenByListController", "Error removing user from montage audience", th);
                C133746Pz c133746Pz = ((EI1) this.A00).A0A;
                if (c133746Pz == null) {
                    C24750yX.A0O("toaster");
                    throw C0RU.createAndThrow();
                }
                AbstractC165617oR.A1T(c133746Pz, 2132023194);
                return;
            default:
                return;
        }
    }

    @Override // p000X.HPA
    public void CYS(Integer num) {
    }

    public GmF(Object obj, int i) {
        this.f1870$t = i;
        this.A00 = obj;
    }
}
