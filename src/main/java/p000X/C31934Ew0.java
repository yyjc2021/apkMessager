package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.google.common.collect.ImmutableList;

/* renamed from: X.Ew0 */
/* loaded from: classes7.dex */
public final class C31934Ew0 extends C1H4 {
    public FbUserSession A00;
    public InterfaceC36406HRg A01;
    public EE0 A02;
    public MigColorScheme A03;
    public InterfaceC36356HPh A04;
    public ImmutableList A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        int iOrdinal = this.A02.ordinal();
        if (iOrdinal == 0) {
            MigColorScheme migColorScheme = this.A03;
            C29Y c29y = C29X.A02;
            return new C24936Bnp(C61682qx.A00(null, C0RG.A0C, 0, Double.doubleToRawLongBits(80.0d)), EnumC45781zm.A02, migColorScheme, null);
        }
        if (iOrdinal != 2 && iOrdinal != 1) {
            throw C18N.A16();
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2Sd c2SdA05 = C2SV.A05(c41681s6);
        AbstractC22352AkD.A1I(c41681s6);
        C32110EzA c32110EzA = new C32110EzA();
        c32110EzA.A00 = this.A00;
        c32110EzA.A05 = this.A05;
        c32110EzA.A02 = this.A01;
        c32110EzA.A03 = this.A03;
        c32110EzA.A01 = FL5.A03;
        c32110EzA.A04 = this.A04;
        c2SdA05.A2W(c32110EzA);
        c2SdA05.A2a(true);
        c2SdA05.A0K();
        return c2SdA05.A2N();
    }
}
