package p000X;

/* loaded from: classes10.dex */
public final class RAV implements InterfaceC55872RrR {
    public final /* synthetic */ P2W A00;

    public RAV(P2W p2w) {
        this.A00 = p2w;
    }

    @Override // p000X.InterfaceC55872RrR
    public C8F8 B9m() {
        return C8F8.A0A;
    }

    @Override // p000X.InterfaceC55872RrR
    public void disable() {
        P2W p2w = this.A00;
        synchronized (p2w) {
            P2W.A01(p2w, false, null);
        }
    }

    @Override // p000X.InterfaceC55872RrR
    public void enable() {
        P2W p2w = this.A00;
        synchronized (p2w) {
            P2W.A01(p2w, true, null);
        }
    }
}
