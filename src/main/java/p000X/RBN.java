package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RBN implements InterfaceC55918RsM {
    public boolean A00;
    public boolean A01;

    @Override // p000X.InterfaceC55918RsM
    public boolean ADj() {
        return this.A01;
    }

    @Override // p000X.InterfaceC55918RsM
    public boolean ADk() {
        return this.A00;
    }

    @Override // p000X.InterfaceC55918RsM
    public InterfaceC55996Rty AL9(C52670PrO c52670PrO) {
        RBM rbm = new RBM();
        rbm.A00 = c52670PrO;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rbm;
    }

    @Override // p000X.InterfaceC55918RsM
    public boolean D7I() {
        return true;
    }
}
