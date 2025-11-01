package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Ba1, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24080Ba1 extends C1H4 {
    public FbUserSession A00;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        C45611zV c45611zVA0f = AbstractC22358AkJ.A0f();
        if (c45611zVA0f.A0H()) {
            FbUserSession fbUserSession = this.A00;
            if (C18N.A1X(C1CO.A08(), 36321868407785885L)) {
                C45761zk c45761zkA0O = AbstractC93754aD.A0O();
                C41681s6 c41681s6 = c479229a.A06;
                MigColorScheme migColorSchemeA0d = AbstractC22360AkL.A0d(c41681s6, 66203);
                C29Y c29y = C29X.A02;
                long jA0F = AbstractC165627oS.A0F();
                C29X c29xA0K = AbstractC165637oT.A0K(null, AbstractC165607oQ.A0r(0, jA0F), 0, AbstractC165627oS.A0B());
                C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
                C24068BZp c24068BZpA06 = C24068BZp.A06(fbUserSession, c2h4A0V.A00);
                c24068BZpA06.A2P(2132021750);
                int iA04 = c45761zkA0O.A04(EnumC34131dQ.A0J);
                c24068BZpA06.A01.A02 = ((AbstractC88894Cm) c24068BZpA06).A02.A0A(iA04);
                c24068BZpA06.A2R(migColorSchemeA0d);
                c24068BZpA06.A0J();
                c24068BZpA06.A01.A03 = new ViewOnClickListenerC48817NbU(12, c2h4A0V, c45611zVA0f, this);
                return AbstractC165617oR.A0J(c24068BZpA06.A2N(), c41681s6, c2h4A0V, c29xA0K);
            }
        }
        return null;
    }
}
