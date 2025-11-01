package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Map;

/* renamed from: X.Bgx, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24510Bgx extends C1H4 {
    public FbUserSession A00;
    public C26943Cm6 A01;
    public MigColorScheme A02;
    public List A03;
    public Map A04;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        C24750yX.A0G(c479229a, 0);
        AbstractC272018e.A05(83005);
        C27464CvY c27464CvYA0k = AbstractC22358AkJ.A0k();
        C41681s6 c41681s6 = c479229a.A06;
        MigColorScheme migColorScheme = this.A02;
        DBB dbbA00 = c27464CvYA0k.A00(c41681s6, migColorScheme);
        List<C28565Dct> list = this.A03;
        Map map = this.A04;
        C26943Cm6 c26943Cm6 = this.A01;
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(list, 0);
        AbstractC93764aE.A0k(1, map, c26943Cm6, migColorScheme);
        C24750yX.A0G(fbUserSession, 5);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        C27789D4g c27789D4g = new C27789D4g();
        c27789D4g.A03 = migColorScheme;
        c27789D4g.A06 = c41681s6.A0P(2132020534);
        builderA0x.add((Object) c27789D4g.A01());
        for (C28565Dct c28565Dct : list) {
            User user = c28565Dct.A03;
            UserKey userKey = user.A0n;
            boolean z = false;
            int iA03 = C18P.A03(C18N.A0m(userKey.f3830id, map));
            C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorScheme);
            c1083656wA0W.A08 = ((C36571hz) C1C7.A05(fbUserSession, 16670)).A0K(userKey);
            c1083656wA0W.A08(((FbUserSessionImpl) fbUserSession).A00.equals(user.A17) ? AbstractC22353AkE.A0w(c41681s6, 2132023361) : AbstractC22358AkJ.A0y(user));
            StringBuilder sbA0k = AnonymousClass001.A0k();
            if (iA03 == 0) {
                i = 2132020531;
            } else {
                sbA0k.append(String.valueOf(iA03));
                sbA0k.append(" ");
                i = 2132020532;
                if (iA03 >= 2) {
                    i = 2132020533;
                }
            }
            sbA0k.append(c41681s6.A0P(i));
            c1083656wA0W.A07(C24750yX.A03(sbA0k));
            if (iA03 > 0) {
                z = true;
            }
            c1083656wA0W.A0C = z;
            DRR.A00(c1083656wA0W, c26943Cm6, c28565Dct, 22);
            AbstractC22358AkJ.A1N(c1083656wA0W, builderA0x);
        }
        dbbA00.A0K(C1C4.A01(builderA0x));
        String strA08 = AbstractC480029j.A08(c479229a, 2132024557);
        String strA082 = AbstractC480029j.A08(c479229a, 2132024558);
        EFW efwA0p = AbstractC165627oS.A0p();
        Context context = c41681s6.A0C;
        dbbA00.A0L(AbstractC22360AkL.A0G(AbstractC22361AkM.A0D(context, strA08), AbstractC22352AkD.A0h(context, DFI.A01(c41681s6, fbUserSession, 42), migColorScheme, efwA0p), strA082));
        return dbbA00.A0A();
    }
}
