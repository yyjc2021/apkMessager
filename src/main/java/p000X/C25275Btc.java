package p000X;

import android.text.Layout;
import redex.C$StoreFenceHelper;

/* renamed from: X.Btc, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25275Btc extends C4DG {
    public final int A00;
    public final int A01;
    public final long A02;
    public final boolean A03 = true;

    public C25275Btc(int i, int i2, long j) {
        this.A02 = j;
        this.A00 = i;
        this.A01 = i2;
    }

    public static final C03R A05(C50122Iq c50122Iq, InterfaceC881248q interfaceC881248q, CharSequence charSequence) {
        Integer numValueOf;
        int iA02;
        c50122Iq.A0G(charSequence);
        Layout layoutA00 = c50122Iq.A00();
        if (layoutA00 != null) {
            numValueOf = Integer.valueOf(layoutA00.getWidth());
            iA02 = layoutA00.getHeight();
        } else {
            long jA0D = AbstractC165627oS.A0D();
            numValueOf = Integer.valueOf(AbstractC22356AkH.A02(interfaceC881248q, jA0D));
            iA02 = AbstractC22356AkH.A02(interfaceC881248q, jA0D);
        }
        return C18O.A0y(numValueOf, iA02);
    }

    @Override // p000X.C4DG
    public C2G1 A0A(C49352Fl c49352Fl) {
        Object objA00 = C2J4.A00(c49352Fl, C29675DwU.A00(c49352Fl, 6), AbstractC22352AkD.A1b(c49352Fl));
        Object objA002 = C2J4.A00(c49352Fl, new C187348rc(4, objA00, c49352Fl, this), new Object[0]);
        C2JG c2jgA00 = C2JB.A00(c49352Fl, new C187348rc(3, c49352Fl, objA002, this));
        int iA04 = AbstractC22357AkI.A04((C03R) c2jgA00.A00());
        int iA042 = AbstractC22356AkH.A04((C03R) c2jgA00.A00());
        DVS dvs = new DVS();
        dvs.A01 = iA04;
        dvs.A00 = iA042;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC22361AkM.A0E(c49352Fl, null, AbstractC22353AkE.A0o(DVA.A00, 3, false), dvs, new C22419AlJ(40, this, objA002, c2jgA00, c49352Fl, objA00));
    }
}
