package p000X;

/* renamed from: X.Tld, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59289Tld implements InterfaceC78003jp {
    public InterfaceC78003jp A00;
    public Object A01;

    @Override // p000X.InterfaceC78003jp
    public void AGf() {
        synchronized (this.A01) {
            this.A00.AGf();
        }
    }

    @Override // p000X.InterfaceC78003jp, p000X.U8U
    public void AOu(Object obj) {
        synchronized (this.A01) {
            this.A00.AOu(obj);
        }
    }

    @Override // p000X.InterfaceC78003jp
    public Object BDG() {
        return C59289Tld.class.equals(C59289Tld.class) ? this : this.A00.BDG();
    }

    @Override // p000X.InterfaceC78003jp
    public Object getState() {
        return this.A00.getState();
    }
}
