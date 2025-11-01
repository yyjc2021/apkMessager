package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BtT extends C4DG {
    public float A00;
    public int A01;
    public C29X A02;
    public String A03;
    public String A04;
    public String A05 = null;

    public BtT(C29X c29x, String str, String str2, float f, int i) {
        this.A04 = str;
        this.A00 = f;
        this.A01 = i;
        this.A02 = c29x;
        this.A03 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        return new C2G1(this.A02, C5LO.A00, AbstractC22358AkJ.A0o(c49352Fl, AbstractC22358AkJ.A0p(DVG.A00, false), new C187118rD(this, 46)));
    }
}
