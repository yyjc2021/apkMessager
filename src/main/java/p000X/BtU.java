package p000X;

import redex.C$StoreFenceHelper;

/* loaded from: classes6.dex */
public final class BtU extends C4DG {
    public long A00;
    public C29X A01;
    public EnumC39751IuK A02;
    public EnumC39841Ivm A03;
    public boolean A04;
    public boolean A05;

    public BtU() {
        EnumC39841Ivm enumC39841Ivm = EnumC39841Ivm.A06;
        EnumC39751IuK enumC39751IuK = EnumC39751IuK.A02;
        this.A03 = enumC39841Ivm;
        this.A02 = enumC39751IuK;
        this.A00 = 300L;
        this.A04 = true;
        this.A05 = false;
        this.A01 = null;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        C24750yX.A0G(c49352Fl, 0);
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(150.0d);
        long jDoubleToRawLongBits2 = Double.doubleToRawLongBits(166.0d);
        DVU dvu = new DVU();
        dvu.A00 = 0.9f;
        dvu.A02 = jDoubleToRawLongBits;
        dvu.A01 = jDoubleToRawLongBits2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C2G1(this.A01, dvu, AbstractC22358AkJ.A0o(c49352Fl, AbstractC22360AkL.A0h(KGD.A00), new C43984Kob(this, 40)));
    }
}
