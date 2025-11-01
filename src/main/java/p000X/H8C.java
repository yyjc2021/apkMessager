package p000X;

/* loaded from: classes7.dex */
public final class H8C implements C4LW {
    public final /* synthetic */ long A00;
    public final /* synthetic */ C95594dl A01;

    public H8C(C95594dl c95594dl, long j) {
        this.A01 = c95594dl;
        this.A00 = j;
    }

    @Override // p000X.C4LW
    public void onFailure(Throwable th) {
        C24750yX.A0G(th, 0);
        C18960nH.A0H("M4AScreenTimeApi", "GraphQl error", th);
    }

    @Override // p000X.C4LW
    public /* bridge */ /* synthetic */ void onSuccess(Object obj) {
        try {
            if (obj == null) {
                C18960nH.A01(5, "M4AScreenTimeApi", "Empty mutation response");
                return;
            }
            C95594dl c95594dl = this.A01;
            C95464dY c95464dY = c95594dl.A02;
            synchronized (c95464dY) {
                try {
                    c95464dY.A04.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            C95464dY c95464dY2 = c95594dl.A03;
            synchronized (c95464dY2) {
                try {
                    c95464dY2.A04.clear();
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            c95594dl.A09.set(this.A00);
        } catch (Exception e) {
            C18960nH.A0H("M4AScreenTimeApi", "Error while processing response", e);
        }
    }
}
