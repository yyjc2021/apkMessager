package p000X;

import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.AqR */
/* loaded from: classes6.dex */
public final class C22721AqR extends C1H4 {
    public final int A00;
    public final C29X A01;
    public final MigColorScheme A02;

    public C22721AqR(C29X c29x, MigColorScheme migColorScheme, int i) {
        C24750yX.A0G(migColorScheme, 1);
        this.A02 = migColorScheme;
        this.A00 = i;
        this.A01 = c29x;
    }

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C22722AqS c22722AqSA05 = C22723AqT.A05(AbstractC165617oR.A0I(c479229a));
        c22722AqSA05.A2P(this.A02);
        c22722AqSA05.A01.A00 = this.A00;
        AbstractC49322Fi.A00(c22722AqSA05, this.A01);
        return c22722AqSA05.A2N();
    }
}
