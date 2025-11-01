package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class INZ extends C1H4 {
    public int A00;
    public int A01;
    public int A02;
    public C53V A03;
    public MigColorScheme A04;
    public C23907BQk A05;
    public C08Q A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C36872Heh c36872Heh = new C36872Heh(this, 1);
        C23907BQk c23907BQk = this.A05;
        C53V c53v = this.A03;
        boolean z = this.A07;
        C29Y c29y = C29X.A02;
        C29X c29xA0P = AbstractC22361AkM.A0P(AbstractC165637oT.A0P(AbstractC22361AkM.A0Q(C0RG.A0C, 0, AbstractC22352AkD.A05(this.A00)), C0RG.A00, 0), c36872Heh);
        C53G c53gA0P = AbstractC165627oS.A0P();
        ((HTF) c53gA0P).A05 = c53v;
        C53F c53fA0G = AbstractC22352AkD.A0G(c53gA0P);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C53E c53eA06 = C53C.A06(c2h4A0V.A00);
        c53eA06.A2T("RichResponseMediaGridItemComponent");
        c53eA06.A2P(c23907BQk.A03);
        c53eA06.A2R(c53fA0G);
        AbstractC49322Fi.A00(c53eA06, c29xA0P);
        c53eA06.A0D();
        c2h4A0V.A00(c53eA06.A00);
        if (z) {
            MigColorScheme migColorScheme = this.A04;
            int i = this.A02;
            int i2 = C196229Mr.A02;
            C24750yX.A0G(migColorScheme, 1);
            C196229Mr c196229Mr = new C196229Mr();
            c196229Mr.A01 = migColorScheme;
            c196229Mr.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c2h4A0V.A00(c196229Mr);
        }
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0P);
    }
}
