package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Evi */
/* loaded from: classes7.dex */
public final class C31916Evi extends C1H4 {
    public C34121G7x A00;
    public MigColorScheme A01;
    public String A02;
    public boolean A03;
    public boolean A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A00 = C1GB.A00(c41681s6A0N);
        String str = this.A02;
        C34121G7x c34121G7x = this.A00;
        MigColorScheme migColorScheme = this.A01;
        boolean z = this.A03;
        boolean z2 = this.A04;
        C41681s6 c41681s6 = c2h4A00.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        c93934aXA05.A2T(migColorScheme);
        c93934aXA05.A2X(str);
        c93934aXA05.A2c(true);
        c93934aXA05.A2U(z ? EnumC34121dP.A02 : EnumC34121dP.A03);
        c93934aXA05.A2V(new GwS(c34121G7x, 1, z));
        if (z2) {
            c93934aXA05.A0l(0.0f);
        }
        c2h4A00.A00(c93934aXA05.A2N());
        EGQ egqA05 = EGP.A05(c41681s6);
        AbstractC22353AkE.A1G(egqA05, migColorScheme);
        egqA05.A01.A00 = ((AbstractC88894Cm) egqA05).A02.A05(EnumC45451zD.A05.sizeRes);
        egqA05.A02.set(0);
        return AbstractC165617oR.A0H(egqA05.A2N(), c41681s6A0N, c2h4A00);
    }
}
