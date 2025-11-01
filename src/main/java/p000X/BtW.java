package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BtW extends C4DG {
    public int A01 = -1;
    public float A00 = 0.0f;
    public boolean A05 = false;
    public boolean A06 = false;
    public boolean A03 = false;
    public boolean A04 = false;
    public C29X A02 = null;

    public BtW() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        return new C2G1(this.A02, AnonymousClass663.A00, AbstractC22358AkJ.A0o(c49352Fl, new C49392Fp(C49382Fo.A00, C28322DUq.A00, 3, false), new C22399Akz(this, 1)));
    }
}
