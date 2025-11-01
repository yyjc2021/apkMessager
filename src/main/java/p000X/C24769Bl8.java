package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.Bl8, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24769Bl8 extends C1H4 {
    public C0X0 A00;
    public FbUserSession A01;
    public C45761zk A02;
    public C120855mo A03;
    public InterfaceC187048r6 A04;
    public BOZ A05;
    public C194679Gh A06;
    public MigColorScheme A07;
    public Function0 A08;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C26T c26tA0I;
        BOZ boz;
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6A0N);
        C41681s6 c41681s6 = c2h4A0V.A00;
        C93934aX c93934aXA05 = C93914aV.A05(c41681s6);
        MigColorScheme migColorScheme = this.A07;
        c93934aXA05.A2T(migColorScheme);
        c93934aXA05.A2c(false);
        c93934aXA05.A2S(2132030989);
        c93934aXA05.A2a(true);
        AbstractC22358AkJ.A1I(c2h4A0V, c93934aXA05, new C28262DSi(this.A08, 7));
        C194679Gh c194679Gh = this.A06;
        if (c194679Gh == null || (boz = this.A05) == null) {
            C29Y c29y = C29X.A02;
            C29X c29xA0I = AbstractC22361AkM.A0I(null);
            C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s6);
            C22876At8 c22876At8A05 = C22877At9.A05(c2h4A0V2.A00);
            c22876At8A05.A2Q(migColorScheme);
            c26tA0I = AbstractC22355AkG.A0I(c22876At8A05.A2N(), c41681s6, c2h4A0V2, c29xA0I);
        } else {
            FbUserSession fbUserSession = this.A01;
            InterfaceC187048r6 interfaceC187048r6 = this.A04;
            C45761zk c45761zk = this.A02;
            C0X0 c0x0 = this.A00;
            C120855mo c120855mo = this.A03;
            AbstractC22363AkO.A0u(1, fbUserSession, migColorScheme, interfaceC187048r6, c45761zk);
            AbstractC165617oR.A1U(c0x0, 7, c120855mo);
            C24737Bkc c24737Bkc = new C24737Bkc();
            c24737Bkc.A01 = fbUserSession;
            c24737Bkc.A06 = c194679Gh;
            c24737Bkc.A05 = boz;
            c24737Bkc.A07 = migColorScheme;
            c24737Bkc.A04 = interfaceC187048r6;
            c24737Bkc.A02 = c45761zk;
            c24737Bkc.A00 = c0x0;
            c24737Bkc.A03 = c120855mo;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            c26tA0I = c24737Bkc;
        }
        return AbstractC165617oR.A0H(c26tA0I, c41681s6A0N, c2h4A0V);
    }
}
