package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class S69 extends AbstractC58722TbZ implements UCU {
    public InterfaceC60084U7b A00;

    @Override // p000X.UCU
    public /* bridge */ /* synthetic */ Object BkS(Object obj) {
        C58448TGh c58448TGh;
        if (!(obj instanceof C58448TGh) || (c58448TGh = (C58448TGh) obj) == null) {
            c58448TGh = new C58448TGh();
            c58448TGh.A00 = 0.0f;
            c58448TGh.A02 = true;
            c58448TGh.A01 = null;
        }
        InterfaceC60084U7b interfaceC60084U7b = this.A00;
        S4F s4f = new S4F();
        s4f.A00 = interfaceC60084U7b;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c58448TGh.A01 = s4f;
        return c58448TGh;
    }
}
