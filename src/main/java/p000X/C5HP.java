package p000X;

/* renamed from: X.5HP, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C5HP implements InterfaceC76033eO {
    public C30421Nt A00;
    public final InterfaceC60103U8d A03;
    public final U8X A04;
    public boolean A02 = false;
    public Object A01 = null;

    public C5HP(U8X u8x, C30421Nt c30421Nt, InterfaceC60103U8d interfaceC60103U8d) {
        this.A00 = c30421Nt;
        this.A04 = u8x;
        this.A03 = interfaceC60103U8d;
    }

    @Override // p000X.InterfaceC76033eO
    public void CWH() {
        InterfaceC78003jp interfaceC78003jp = this.A00.A00;
        if (interfaceC78003jp != null) {
            Object obj = this.A04.get(interfaceC78003jp.getState());
            if (this.A02) {
                Object obj2 = this.A01;
                if (obj == null) {
                    if (obj == obj2) {
                        return;
                    }
                } else if (obj.equals(obj2)) {
                    return;
                }
            } else {
                this.A02 = true;
            }
            this.A01 = obj;
            this.A03.CTG(obj);
        }
    }
}
