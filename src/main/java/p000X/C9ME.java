package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9ME, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9ME extends C1H4 {
    public C1GB A00;
    public C44101wk A01;
    public MigColorScheme A02;
    public InterfaceC875945w A03;
    public C113955Wf A04;
    public InterfaceC22078AfE A05;
    public InterfaceC21913AcX A06;
    public boolean A07;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C113955Wf c113955Wf = this.A04;
        C9IU c9iu = (C9IU) c113955Wf.B09(C68U.A00);
        if (c9iu == null) {
            return null;
        }
        C41681s6 c41681s6 = c479229a.A06;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c41681s6.A0C);
        List list = (List) C2J4.A00(c479229a, new HU8(15, fbUserSessionA0G, c9iu, this), new Object[]{c9iu.A00, c113955Wf});
        long jDoubleToRawLongBits = Double.doubleToRawLongBits(this.A07 ? 14.0d : (EnumC45451zD.A04.A00() * 2) + 28);
        C29Y c29y = C29X.A02;
        C29X c29xA01 = C61692qy.A01(C61672qw.A00(null, C0RG.A01, 1.0f, 1), C0RG.A08, "HSCROLL_XMA_DECORATOR_KEY", 2);
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C1GB c1gb = this.A00;
        C29X c29xA00 = C61682qx.A00(null, C0RG.A04, 0, jDoubleToRawLongBits);
        C41681s6 c41681s62 = c2h4A0V.A00;
        AbstractC165627oS.A1H(c1gb, c41681s62, AbstractC165627oS.A0V(c41681s62), c2h4A0V, c29xA00);
        C44101wk c44101wk = this.A01;
        MigColorScheme migColorScheme = this.A02;
        boolean zA00 = C6EN.A00(c113955Wf);
        C24750yX.A0G(fbUserSessionA0G, 1);
        AbstractC93764aE.A0k(2, c44101wk, migColorScheme, list);
        C195989Lt c195989Lt = new C195989Lt();
        c195989Lt.A01 = fbUserSessionA0G;
        c195989Lt.A02 = c44101wk;
        c195989Lt.A03 = migColorScheme;
        c195989Lt.A04 = list;
        c195989Lt.A05 = zA00;
        c195989Lt.A00 = jDoubleToRawLongBits;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return AbstractC165607oQ.A0Y(c195989Lt, c41681s6, c2h4A0V, c29xA01);
    }
}
