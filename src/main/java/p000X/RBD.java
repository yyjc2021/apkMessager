package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RBD implements InterfaceC55877RrW {
    public final C117345fP A00;

    public RBD(C117345fP c117345fP) {
        C24750yX.A0G(c117345fP, 1);
        this.A00 = c117345fP;
    }

    @Override // p000X.InterfaceC55877RrW
    public boolean ADj() {
        return true;
    }

    @Override // p000X.InterfaceC55877RrW
    public boolean ADl() {
        return false;
    }

    @Override // p000X.InterfaceC55877RrW
    public InterfaceC56002Ru5 AJ6() {
        C117345fP c117345fP = this.A00;
        C24750yX.A0G(c117345fP, 1);
        RBF rbf = new RBF();
        rbf.A01 = c117345fP;
        rbf.A00 = -1;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rbf;
    }
}
