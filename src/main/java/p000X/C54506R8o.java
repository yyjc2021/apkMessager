package p000X;

/* renamed from: X.R8o */
/* loaded from: classes10.dex */
public final class C54506R8o implements InterfaceC55811Rq6 {
    public final EnumC52175Pef A00;
    public final /* synthetic */ C53725QZo A01;

    public C54506R8o(EnumC52175Pef enumC52175Pef, C53725QZo c53725QZo) {
        this.A01 = c53725QZo;
        this.A00 = enumC52175Pef;
    }

    @Override // p000X.InterfaceC55811Rq6
    public void C1b() {
        C53725QZo c53725QZo = this.A01;
        Object obj = c53725QZo.A06.get();
        if (c53725QZo.A00 == null || obj == null) {
            return;
        }
        synchronized (c53725QZo) {
            c53725QZo.A09.put(this.A00, PeH.A03);
            C53725QZo.A01(c53725QZo);
        }
    }

    @Override // p000X.InterfaceC55811Rq6
    public /* bridge */ /* synthetic */ void C1m(Object obj) {
        C53725QZo c53725QZo = this.A01;
        synchronized (c53725QZo) {
            c53725QZo.A09.put(this.A00, PeH.A02);
            C53725QZo.A00(c53725QZo);
        }
    }
}
