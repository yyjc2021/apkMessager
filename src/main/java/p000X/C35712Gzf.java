package p000X;

/* renamed from: X.Gzf */
/* loaded from: classes7.dex */
public final class C35712Gzf implements InterfaceC163837l8 {
    public final /* synthetic */ C130396Bp A00;

    public C35712Gzf(C130396Bp c130396Bp) {
        this.A00 = c130396Bp;
    }

    @Override // p000X.InterfaceC163837l8
    public void ClC(Object obj) {
        C130396Bp c130396Bp = this.A00;
        synchronized (c130396Bp) {
            c130396Bp.A0B = obj;
        }
        C130396Bp.A03(c130396Bp);
    }

    @Override // p000X.InterfaceC163837l8
    public void ClG(Object obj) {
        C130396Bp c130396Bp = this.A00;
        synchronized (c130396Bp) {
            c130396Bp.A0B = obj;
        }
        C130396Bp.A03(c130396Bp);
    }
}
