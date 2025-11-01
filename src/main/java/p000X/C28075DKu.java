package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.dextricks.Constants;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.DKu */
/* loaded from: classes6.dex */
public final class C28075DKu implements EBL {
    @Override // p000X.EBL
    public C26T AK4(FbUserSession fbUserSession, C41681s6 c41681s6, C57162hE c57162hE, MigColorScheme migColorScheme, String str, boolean z, boolean z2, boolean z3) {
        C2H9 c2h9A2N;
        if (z) {
            c2h9A2N = null;
        } else {
            C2HE c2heA05 = C2H9.A05(c41681s6, 0);
            c2heA05.A0K();
            c2heA05.A2p(migColorScheme);
            c2heA05.A2q(AbstractC165607oQ.A09(c41681s6).getString(2132019863));
            c2heA05.A2b();
            c2heA05.A2V();
            AbstractC93744aC.A1E(c2heA05, EnumC45451zD.A05);
            AbstractC165617oR.A1G(c2heA05, EnumC45451zD.A07);
            AbstractC165617oR.A1H(c2heA05, EnumC45451zD.A03);
            c2h9A2N = c2heA05.A2N();
        }
        C26u c26uA0X = AbstractC22354AkF.A0X(c41681s6);
        AbstractC165617oR.A1D(c26uA0X, EnumC45451zD.A05);
        c26uA0X.A2P(c2h9A2N);
        C24073BZu c24073BZuA06 = C24073BZu.A06(fbUserSession, c41681s6);
        AbstractC165617oR.A1H(c24073BZuA06, EnumC45451zD.A03);
        c24073BZuA06.A01.A02 = Constants.LOAD_RESULT_DEX2OAT_CLASSPATH_SET;
        c24073BZuA06.A2X(migColorScheme);
        c24073BZuA06.A2Z(AbstractC165607oQ.A09(c41681s6).getString(2132034645));
        c24073BZuA06.A2R(3);
        c24073BZuA06.A2Q(3);
        c24073BZuA06.A2b(true);
        c24073BZuA06.A2P(200);
        c24073BZuA06.A2V(c41681s6.A0E(C25426BwQ.class, "ChannelEditingLayout", 185501895));
        c24073BZuA06.A2Y(str);
        c24073BZuA06.A1m(c57162hE);
        return AbstractC165607oQ.A0X(c26uA0X, c24073BZuA06.A2N());
    }

    @Override // p000X.EBL
    public C26T ALB(FbUserSession fbUserSession, C41681s6 c41681s6, C27437Cv5 c27437Cv5, MigColorScheme migColorScheme, String str, String str2, String str3, boolean z, boolean z2) {
        C26u c26uA00 = C26D.A00(c41681s6);
        c26uA00.A0T();
        AbstractC93744aC.A1E(c26uA00, EnumC45451zD.A03);
        C89744Gn c89744GnA0E = c41681s6.A0E(C25426BwQ.class, "ChannelEditingLayout", 1620391348);
        int i = z ? 134217728 : 6;
        C24750yX.A0G(fbUserSession, 1);
        C25065Bpu c25065Bpu = new C25065Bpu();
        c25065Bpu.A01 = fbUserSession;
        c25065Bpu.A02 = c41681s6;
        c25065Bpu.A04 = migColorScheme;
        c25065Bpu.A03 = c89744GnA0E;
        c25065Bpu.A07 = "";
        c25065Bpu.A06 = str2;
        c25065Bpu.A00 = i;
        c25065Bpu.A05 = null;
        return AbstractC165617oR.A0G(c26uA00, c25065Bpu);
    }
}
