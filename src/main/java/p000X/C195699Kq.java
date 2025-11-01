package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import redex.C$StoreFenceHelper;

/* renamed from: X.9Kq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C195699Kq extends C1H4 {
    public FbUserSession A00;
    public MigColorScheme A01;
    public Function0 A02;
    public Function0 A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C24750yX.A0G(c479229a, 0);
        List<C0MK> list = (List) C2J4.A00(c479229a, new C22590Ao9(c479229a, 48), new Object[0]);
        C29Y c29y = C29X.A02;
        long jA0C = AbstractC165627oS.A0C();
        long jA05 = C18O.A05(EnumC45451zD.A05);
        C29X c29xA00 = C61682qx.A00(null, C0RG.A06, 0, AbstractC165627oS.A0E());
        Integer num = C0RG.A1O;
        C29X c29xA0K = AbstractC165637oT.A0K(c29xA00, AbstractC165607oQ.A0s(num, 0, jA0C), 0, jA05);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        FbUserSession fbUserSession = this.A00;
        ArrayList arrayListA1R = AnonymousClass177.A1R(list);
        for (C0MK c0mk : list) {
            EnumC34131dQ enumC34131dQ = (EnumC34131dQ) c0mk.first;
            String str = (String) c0mk.second;
            String str2 = (String) c0mk.third;
            MigColorScheme migColorScheme = this.A01;
            long j = C9NL.A06;
            C18Q.A0J(1, fbUserSession, migColorScheme, str, str2);
            C24750yX.A0G(enumC34131dQ, 5);
            C9NL c9nl = new C9NL();
            c9nl.A00 = fbUserSession;
            c9nl.A02 = migColorScheme;
            c9nl.A04 = str;
            c9nl.A03 = str2;
            c9nl.A01 = enumC34131dQ;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            arrayListA1R.add(c9nl);
        }
        C41681s6 c41681s62 = c2h4A0V.A00;
        C2H4 c2h4A0V2 = AbstractC165627oS.A0V(c41681s62);
        Iterator it = arrayListA1R.iterator();
        while (it.hasNext()) {
            c2h4A0V2.A00((C1GB) it.next());
        }
        c2h4A0V.A00(C2H5.A03(c41681s62, c2h4A0V2));
        C29X c29xA0O = AbstractC165637oT.A0O(null, num, 44.0d, 0);
        C2H4 c2h4A0V3 = AbstractC165627oS.A0V(c41681s62);
        AbstractC165627oS.A1H(new C25024BpF(fbUserSession, this.A01, AbstractC480029j.A08(c2h4A0V3, 2132021612), AbstractC480029j.A08(c2h4A0V3, 2132035098), this.A02, this.A03), c41681s62, c2h4A0V3, c2h4A0V, c29xA0O);
        return C2H5.A0E(c41681s6, c2h4A0V, c29xA0K);
    }
}
