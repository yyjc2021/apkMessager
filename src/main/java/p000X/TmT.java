package p000X;

/* loaded from: classes11.dex */
public final class TmT implements U8b {
    public InterfaceC60129U9t A00;
    public boolean A01;
    public final /* synthetic */ TL8 A02;

    public TmT(InterfaceC60129U9t interfaceC60129U9t, TL8 tl8) {
        this.A02 = tl8;
        this.A00 = interfaceC60129U9t;
    }

    @Override // p000X.U8b
    public void C2c(Object obj) {
        TL8 tl8 = this.A02;
        if (tl8.A03 || this.A01) {
            return;
        }
        this.A01 = true;
        TL8.A01(tl8, obj);
    }
}
