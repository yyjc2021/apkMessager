package p000X;

/* loaded from: classes8.dex */
public final class K7S implements InterfaceC55966RtO {
    public int A00 = -1;
    public C2D2 A01;

    private final synchronized void A00() {
        C2D2.A04(this.A01);
        this.A01 = null;
        this.A00 = -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x000e  */
    @Override // p000X.InterfaceC55966RtO
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean AI0(int i) {
        boolean z;
        if (i == this.A00) {
            z = C2D2.A06(this.A01);
        }
        return z;
    }

    @Override // p000X.InterfaceC55966RtO
    public synchronized C2D2 Abc() {
        try {
        } finally {
            A00();
        }
        return C2D2.A02(this.A01);
    }

    @Override // p000X.InterfaceC55966RtO
    public synchronized C2D2 Ad9(int i) {
        return this.A00 == i ? C2D2.A02(this.A01) : null;
    }

    @Override // p000X.InterfaceC55966RtO
    public synchronized C2D2 Ant() {
        return C2D2.A02(this.A01);
    }

    @Override // p000X.InterfaceC55966RtO
    public void C6x(C2D2 c2d2, int i) {
    }

    @Override // p000X.InterfaceC55966RtO
    public synchronized void C70(C2D2 c2d2, int i) {
        if (this.A01 != null) {
            Object objA09 = c2d2.A09();
            C2D2 c2d22 = this.A01;
            if (!C24750yX.areEqual(objA09, c2d22 != null ? AbstractC22353AkE.A0D(c2d22) : null)) {
            }
        }
        C2D2.A04(this.A01);
        this.A01 = c2d2.A08();
        this.A00 = i;
    }

    @Override // p000X.InterfaceC55966RtO
    public synchronized void clear() {
        A00();
    }
}
