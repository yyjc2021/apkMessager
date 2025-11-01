package p000X;

import android.text.SpannableString;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.mig.scheme.schemes.LightColorScheme;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.collect.ImmutableList;
import java.util.List;
import java.util.Map;

/* renamed from: X.Bih, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C24618Bih extends C1H4 {
    public FbUserSession A00;
    public ThreadKey A01;
    public C26941Cm4 A02;
    public MigColorScheme A03;
    public List A04;
    public Map A05;

    @Override // p000X.C1H4
    public C1GB render(C479229a c479229a) {
        int i;
        C24750yX.A0G(c479229a, 0);
        AbstractC272018e.A05(83006);
        C41681s6 c41681s6 = c479229a.A06;
        C2H4 c2h4A0V = AbstractC165627oS.A0V(c41681s6);
        C41681s6 c41681s62 = c2h4A0V.A00;
        C22957AuU c22957AuUA05 = C22945AuI.A05(c41681s62);
        MigColorScheme migColorScheme = this.A03;
        AbstractC22353AkE.A1G(c22957AuUA05, migColorScheme);
        c22957AuUA05.A0J();
        List<C28565Dct> list = this.A04;
        Map map = this.A05;
        ThreadKey threadKey = this.A01;
        C26941Cm4 c26941Cm4 = this.A02;
        FbUserSession fbUserSession = this.A00;
        C24750yX.A0G(list, 0);
        AbstractC93764aE.A0k(1, map, threadKey, c26941Cm4);
        C24750yX.A0G(fbUserSession, 6);
        ImmutableList.Builder builderA0x = AbstractC93734aB.A0x();
        int i2 = D9Y.A00;
        LightColorScheme.A00();
        C0DK c0dkA0H = AbstractC165637oT.A0H(c41681s62.A0C);
        c0dkA0H.A03(c41681s62.A0P(2132025495));
        SpannableString spannableStringA0G = AbstractC22360AkL.A0G(c0dkA0H, new C23031Avk(7, migColorScheme, c41681s62, fbUserSession), c41681s62.A0P(2132025494));
        C24750yX.A0G(spannableStringA0G, 0);
        C29T c29t = C29T.A02;
        EnumC45451zD enumC45451zD = EnumC45451zD.A09;
        builderA0x.add((Object) D9Y.A00(C29V.A0B, c29t, migColorScheme, spannableStringA0G, enumC45451zD.A00(), i2, enumC45451zD.A00(), -1L, true));
        InterfaceC90634Ku interfaceC90634Ku = AbstractC43861wL.A04;
        C24750yX.A0D(interfaceC90634Ku);
        builderA0x.add((Object) new C1086258j(null, null, interfaceC90634Ku, null, migColorScheme, AbstractC22353AkE.A0w(c41681s62, threadKey.A11() ? 2132023386 : 2132023385), null, null, null, 1, 0L, true));
        for (C28565Dct c28565Dct : list) {
            User user = c28565Dct.A03;
            UserKey userKey = user.A0n;
            boolean z = false;
            int iA03 = C18P.A03(C18N.A0m(userKey.f3830id, map));
            C1083656w c1083656wA0W = AbstractC22355AkG.A0W(migColorScheme);
            c1083656wA0W.A08 = ((C36571hz) C1C7.A02(null, fbUserSession, 16670)).A0K(userKey);
            c1083656wA0W.A08(((FbUserSessionImpl) fbUserSession).A00.equals(user.A17) ? AbstractC22353AkE.A0w(c41681s62, 2132023361) : AbstractC22358AkJ.A0y(user));
            StringBuilder sbA0k = AnonymousClass001.A0k();
            if (iA03 == 0) {
                i = 2132023353;
            } else {
                sbA0k.append(String.valueOf(iA03));
                sbA0k.append(" ");
                i = 2132023359;
                if (iA03 >= 2) {
                    i = 2132023360;
                }
            }
            sbA0k.append(c41681s62.A0P(i));
            c1083656wA0W.A07(C24750yX.A03(sbA0k));
            if (iA03 > 0) {
                z = true;
            }
            c1083656wA0W.A0C = z;
            DRR.A00(c1083656wA0W, c26941Cm4, c28565Dct, 21);
            AbstractC22358AkJ.A1N(c1083656wA0W, builderA0x);
        }
        C22957AuU.A07(c22957AuUA05, builderA0x);
        c22957AuUA05.A0D();
        return AbstractC165617oR.A0H(c22957AuUA05.A01, c41681s6, c2h4A0V);
    }
}
