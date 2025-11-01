package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.List;
import redex.C$StoreFenceHelper;

/* renamed from: X.9LY, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C9LY extends C1H4 {
    public MigColorScheme A00;
    public InterfaceC875945w A01;
    public C113955Wf A02;
    public C166127pQ A03;
    public InterfaceC22078AfE A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C166127pQ c166127pQ = this.A03;
        List list = c166127pQ.A07;
        FbUserSession fbUserSessionA0G = AbstractC165637oT.A0G(c479229a.A06.A0C);
        List list2 = (List) C2J4.A00(c479229a, new HU8(14, fbUserSessionA0G, list, this), new Object[]{list, this.A02});
        MigColorScheme migColorScheme = this.A00;
        C24750yX.A0G(migColorScheme, 1);
        C9O2 c9o2 = new C9O2();
        c9o2.A00 = migColorScheme;
        c9o2.A01 = c166127pQ;
        c9o2.A02 = list2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c9o2;
    }
}
