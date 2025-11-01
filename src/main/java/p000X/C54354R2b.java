package p000X;

/* renamed from: X.R2b, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54354R2b implements InterfaceC55628Rlq {
    public final /* synthetic */ RBR A00;

    public C54354R2b(RBR rbr) {
        this.A00 = rbr;
    }

    @Override // p000X.InterfaceC55628Rlq
    public final void CE1(AbstractC52316PkX abstractC52316PkX) {
        RBR rbr = this.A00;
        Object obj = rbr.A0N;
        synchronized (obj) {
            rbr.A0c = abstractC52316PkX;
            rbr.A01--;
            obj.notifyAll();
        }
    }
}
