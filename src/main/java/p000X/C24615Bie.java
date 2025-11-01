package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Bie, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24615Bie extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;
    public Function0 A03;
    public C0WF A04;
    public C0WF A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C1GB c1gbA2N;
        C24750yX.A0G(c479229a, 0);
        BSk bSk = (BSk) AbstractC51082Nu.A00(c479229a, this.A04);
        String str = (String) AbstractC51082Nu.A00(c479229a, this.A05);
        C29Y c29y = C29X.A02;
        C29X c29xA0I = AbstractC22362AkN.A0I(C61682qx.A00(null, C0RG.A0C, 0, AbstractC22356AkH.A06()), 12.0d, 0);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C45761zk c45761zkA0F = AbstractC22355AkG.A0F();
        C41681s6 c41681s62 = c2h4A0V.A00;
        C94034ah c94034ahA05 = C94024ag.A05(c41681s62);
        MigColorScheme migColorScheme = this.A01;
        c94034ahA05.A2T(migColorScheme);
        c94034ahA05.A28("android.widget.Button");
        c94034ahA05.A17(2132018021);
        c94034ahA05.A01.A09 = true;
        AbstractC22359AkK.A1P(migColorScheme, c94034ahA05, 32.0f);
        c94034ahA05.A2Q(c45761zkA0F.A00());
        DSI.A02(c94034ahA05, this, 73);
        C2HE c2heA0e = AbstractC22353AkE.A0e(c94034ahA05.A2N(), c41681s62, c2h4A0V, 0);
        AbstractC22358AkJ.A1O(this.A01, c2heA0e);
        c2heA0e.A2q(str);
        AbstractC93744aC.A1H(c2h4A0V, c2heA0e);
        if (bSk.A00) {
            C45761zk c45761zkA0F2 = AbstractC22355AkG.A0F();
            C94034ah c94034ahA052 = C94024ag.A05(c41681s62);
            MigColorScheme migColorScheme2 = this.A01;
            c94034ahA052.A2T(migColorScheme2);
            c94034ahA052.A28("android.widget.Button");
            c94034ahA052.A2R(migColorScheme2.B7P());
            c94034ahA052.A17(2132018024);
            c94034ahA052.A01.A09 = true;
            c94034ahA052.A2P(32.0f);
            AbstractC22353AkE.A1F(EnumC34131dQ.A2l, c45761zkA0F2, c94034ahA052);
            DSI.A02(c94034ahA052, this, 72);
            c1gbA2N = c94034ahA052.A2N();
        } else {
            c1gbA2N = C2H5.A0q(c41681s62, AbstractC22361AkM.A0J(null, 32.0d, 0));
        }
        c2h4A0V.A00(c1gbA2N);
        return C2H5.A0X(c41681s6, c2h4A0V, c29xA0I);
    }
}
