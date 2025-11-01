package p000X;

/* renamed from: X.Tlf, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C59291Tlf implements InterfaceC78003jp {
    public InterfaceC60128U9s A00;
    public InterfaceC78003jp A01;
    public boolean A02;

    @Override // p000X.InterfaceC78003jp
    public void AGf() {
        this.A02 = true;
        this.A00.close();
    }

    @Override // p000X.InterfaceC78003jp, p000X.U8U
    public void AOu(Object obj) {
        if (this.A02) {
            return;
        }
        this.A00.accept(obj);
    }

    @Override // p000X.InterfaceC78003jp
    public Object BDG() {
        return this.A01.BDG();
    }

    @Override // p000X.InterfaceC78003jp
    public Object getState() {
        return this.A01.getState();
    }
}
