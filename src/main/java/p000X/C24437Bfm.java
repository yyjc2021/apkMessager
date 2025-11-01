package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bfm, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24437Bfm extends C1H4 {
    public FbUserSession A00;
    public C22685Apl A01;
    public C1GB A02;
    public MigColorScheme A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0I = AbstractC165617oR.A0I(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0I);
        MigColorScheme migColorScheme = this.A03;
        C22685Apl c22685Apl = this.A01;
        EnumC25966CLm enumC25966CLm = (EnumC25966CLm) c22685Apl.A01;
        InterfaceC36401HRb interfaceC36401HRb = (InterfaceC36401HRb) c22685Apl.A02;
        CharSequence charSequence = (CharSequence) c22685Apl.A04;
        CharSequence charSequence2 = (CharSequence) c22685Apl.A03;
        boolean z = c22685Apl.A05;
        List list = (List) c22685Apl.A00;
        C24750yX.A0G(migColorScheme, 1);
        C24702Bk3 c24702Bk3 = new C24702Bk3();
        c24702Bk3.A00 = migColorScheme;
        c24702Bk3.A01 = enumC25966CLm;
        c24702Bk3.A02 = interfaceC36401HRb;
        c24702Bk3.A04 = charSequence;
        c24702Bk3.A03 = charSequence2;
        c24702Bk3.A06 = z;
        c24702Bk3.A05 = list;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c2h4A0V.A00(c24702Bk3);
        return AbstractC165617oR.A0H(this.A02, c41681s6A0I, c2h4A0V);
    }
}
