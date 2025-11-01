package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Blt */
/* loaded from: classes6.dex */
public final class C24816Blt extends C1H4 {
    public C0X0 A00;
    public FbUserSession A01;
    public C52082Sn A02;
    public C50932Nd A03;
    public C44811xz A04;
    public C27155Cpm A05;
    public C26961CmP A06;
    public InterfaceC30085E7w A07;
    public MigColorScheme A08;
    public List A09;
    public boolean A0A;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C0X0 c0x0;
        float fA00 = AbstractC22358AkJ.A00(c479229a, C22415AlF.A00(c479229a, 20), AbstractC22352AkD.A1b(c479229a));
        if (!AnonymousClass001.A1U(C2J4.A00(c479229a, C22415AlF.A00(c479229a, 21), new Object[0]))) {
            fA00 = 0.0f;
        }
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C22994Av5 c22994Av5 = C22994Av5.$redex_init_class;
        C45441zC c45441zC = new C45441zC(Float.valueOf(fA00));
        C27155Cpm c27155Cpm = this.A05;
        MigColorScheme migColorScheme = this.A08;
        FbUserSession fbUserSession = this.A01;
        InterfaceC30085E7w interfaceC30085E7w = this.A07;
        List list = this.A09;
        C44811xz c44811xz = this.A04;
        C26961CmP c26961CmP = this.A06;
        C52082Sn c52082Sn = this.A02;
        AbstractC22363AkO.A1U(c45441zC, c27155Cpm, migColorScheme, fbUserSession);
        AbstractC165617oR.A1U(list, 6, c44811xz);
        C22994Av5 c22994Av52 = new C22994Av5();
        c22994Av52.A01 = c45441zC;
        c22994Av52.A04 = c27155Cpm;
        c22994Av52.A08 = migColorScheme;
        c22994Av52.A00 = fbUserSession;
        c22994Av52.A07 = interfaceC30085E7w;
        c22994Av52.A09 = list;
        c22994Av52.A06 = null;
        c22994Av52.A03 = c44811xz;
        c22994Av52.A0A = true;
        c22994Av52.A05 = c26961CmP;
        c22994Av52.A02 = c52082Sn;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c22994Av52);
        if (this.A0A && (c0x0 = this.A00) != null) {
            c2h4A0V.A00(C50952Nf.A00.A01(c0x0, fbUserSession, c2h4A0V.A00, this.A03, EnumC28021Bz.A1T, migColorScheme, null, null, null, false).A00);
        }
        return C2H5.A03(c41681s6, c2h4A0V);
    }
}
