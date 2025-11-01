package p000X;

import android.view.View;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;

/* renamed from: X.EvT */
/* loaded from: classes7.dex */
public final class C31902EvT extends C1H4 {
    public View.OnClickListener A00;
    public FbUserSession A01;
    public MigColorScheme A02;
    public User A03;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        C41681s6 c41681s6A0N = AbstractC22352AkD.A0N(c479229a);
        C2H4 c2h4A00 = C1GB.A00(c41681s6A0N);
        FbUserSession fbUserSession = this.A01;
        MigColorScheme migColorScheme = this.A02;
        User user = this.A03;
        UserKey userKey = user.A0n;
        C24750yX.A0C(userKey);
        ImmutableList immutableListA0y = AbstractC93734aB.A0y(userKey);
        C53292Zf c53292Zf = AbstractC53282Ze.A0A;
        C24750yX.A0D(c53292Zf);
        EnumC53342Zk enumC53342Zk = EnumC53342Zk.A0G;
        C29Y c29y = C29X.A02;
        C29X c29xA0d = AbstractC165607oQ.A0d(null, new C61692qy(C0RG.A00, C28u.CENTER, 1));
        long jA07 = AbstractC22359AkK.A07();
        Integer num = C0RG.A0A;
        C29X c29xA00 = C61682qx.A00(c29xA0d, num, 0, jA07);
        ImmutableList immutableListM410of = ImmutableList.m410of();
        EnumC53302Zg enumC53302Zg = EnumC53302Zg.CIRCULAR;
        c2h4A00.A00(new C33Q(fbUserSession, null, c29xA00, c53292Zf, enumC53302Zg, enumC53302Zg, enumC53342Zk, enumC53342Zk, migColorScheme, immutableListA0y, immutableListM410of, 0, false, false));
        String strA02 = user.A0a.A02();
        C24750yX.A0C(strA02);
        C41681s6 c41681s6 = c2h4A00.A00;
        C2HE c2heA05 = C2H9.A05(c41681s6, 0);
        AbstractC22358AkJ.A1T(c2heA05, AbstractC480029j.A09(c2h4A00, strA02, 2132031195));
        c2heA05.A2g(2);
        c2heA05.A2p(migColorScheme);
        c2heA05.A2Q();
        c2heA05.A0s(14.2f);
        AbstractC93744aC.A1H(c2h4A00, c2heA05);
        C2HE c2heA052 = C2H9.A05(c41681s6, 0);
        c2heA052.A2q(AbstractC480029j.A08(c2h4A00, 2132019939));
        c2heA052.A2Z();
        c2heA052.A2U();
        c2heA052.A2p(migColorScheme);
        c2heA052.A0K();
        c2heA052.A2Q();
        AbstractC93744aC.A1E(c2heA052, EnumC45451zD.A04);
        AbstractC165617oR.A1H(c2heA052, EnumC45451zD.A06);
        AbstractC93744aC.A1H(c2h4A00, c2heA052);
        String strA08 = AbstractC480029j.A08(c2h4A00, 2132019938);
        return AbstractC165617oR.A0H(new C25098BqR(AbstractC22362AkN.A0c(null, EnumC45451zD.A05, num, 0), C29V.A0B, new Gw3(this, 6), EnumC94054aj.A02, migColorScheme, strA08, null, null, null, true), c41681s6A0N, c2h4A00);
    }
}
