package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R;
import java.util.Arrays;

/* renamed from: X.BgU, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24481BgU extends C1H4 {
    public int A00;
    public FbUserSession A01;
    public C26788CjZ A02;
    public BVI A03;
    public MigColorScheme A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        long jA06 = AbstractC22357AkI.A06();
        C29X c29xA0P = AbstractC22361AkM.A0P(AbstractC165637oT.A0L(null, AbstractC165607oQ.A0s(C0RG.A06, 0, jA06), 0, AbstractC165617oR.A05()), new C29971E3m(35, c479229a, this));
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C29X c29xA00 = C61672qw.A00(null, C0RG.A01, 1.0f, 1);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        C41681s6 c41681s63 = c2h4A0V2.A00;
        C2HE c2heA05 = C2H9.A05(c41681s63, 0);
        MigColorScheme migColorScheme = this.A04;
        c2heA05.A2p(migColorScheme);
        AbstractC22358AkJ.A1Q(c2heA05, this.A03.A01);
        C2HE c2heA0Y = AbstractC22361AkM.A0Y(c41681s63, c2h4A0V2, migColorScheme, c2heA05, 0);
        C41731sB c41731sBA01 = AbstractC480329m.A01(c2h4A0V2);
        int i = this.A00;
        AbstractC22358AkJ.A1P(c2heA0Y, c41731sBA01.A02.getQuantityString(R.plurals._name_removed__res_0x7f12001b, i, Arrays.copyOf(AnonymousClass001.A1Z(i), 1)));
        AbstractC22361AkM.A1E(c41681s62, c2h4A0V2, c2h4A0V, c29xA00, c2heA0Y);
        return C2H5.A0Y(c41681s6, c2h4A0V, c29xA0P);
    }
}
