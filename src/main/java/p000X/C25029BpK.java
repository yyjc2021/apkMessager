package p000X;

import com.facebook.orca.R$color.C01872;
import redex.C$StoreFenceHelper;

/* renamed from: X.BpK */
/* loaded from: classes6.dex */
public final class C25029BpK extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public C89744Gn A04;
    public C29X A05;

    public /* synthetic */ C25029BpK(C89744Gn c89744Gn, C29X c29x, int i, int i2, int i3, int i4, int i5) {
        i2 = (i5 & 4) != 0 ? C01872._name_removed__res_0x7f180003 : i2;
        i3 = (i5 & 8) != 0 ? 48 : i3;
        i4 = (i5 & 16) != 0 ? 24 : i4;
        c29x = (i5 & 128) != 0 ? null : c29x;
        this.A01 = i;
        this.A04 = c89744Gn;
        this.A02 = i2;
        this.A00 = i3;
        this.A03 = i4;
        this.A05 = c29x;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        long jA05 = AbstractC22352AkD.A05(this.A00);
        C29Y c29y = C29X.A02;
        C29X c29xA00 = AbstractC165627oS.A0Y(AbstractC22361AkM.A0K(AbstractC22362AkN.A0L(AbstractC22361AkM.A0P(AbstractC165647oU.A0P(null, C0RG.A00, 0, jA05), C29976E3r.A01(this, 26)), 0.0d, 0), 0), C0RG.A0Y, C29976E3r.A01(this, 27)).A00(this.A05);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C2GG c2ggA0K = AbstractC22353AkE.A0K(c2h4A0V);
        c2ggA0K.A2S(this.A01);
        c2ggA0K.A2R(this.A02);
        float f = this.A03;
        c2ggA0K.A0p(f);
        c2ggA0K.A0a(f);
        AbstractC165617oR.A17(c2ggA0K, c2h4A0V);
        return C2H5.A0B(c41681s6, c2h4A0V, c29xA00);
    }
}
