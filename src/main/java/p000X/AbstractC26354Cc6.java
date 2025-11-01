package p000X;

import android.text.Layout;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.Cc6 */
/* loaded from: classes6.dex */
public abstract class AbstractC26354Cc6 {
    public static final AnonymousClass271 A00(FbUserSession fbUserSession, C45761zk c45761zk, C41681s6 c41681s6, C89744Gn c89744Gn, BOE boe, MigColorScheme migColorScheme, String str, String str2) {
        EnumC34131dQ enumC34131dQ;
        switch (str.hashCode()) {
            case -595646709:
                if (!str.equals("ONLY_ME")) {
                    return null;
                }
                enumC34131dQ = EnumC34131dQ.A4n;
                break;
            case -291702466:
                if (!str.equals("FRIENDS_AND_MUTUAL_GAME_PLAYERS")) {
                    return null;
                }
                enumC34131dQ = EnumC34131dQ.A3r;
                break;
            case 117888373:
                if (!str.equals("FRIENDS")) {
                    return null;
                }
                enumC34131dQ = EnumC34131dQ.A3d;
                break;
            case 1064604011:
                if (!str.equals("EVERYONE")) {
                    return null;
                }
                enumC34131dQ = EnumC34131dQ.A44;
                break;
            default:
                return null;
        }
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A11(8.0f);
        anonymousClass273A01.A2U();
        C2GG c2ggA05 = C2GF.A05(c41681s6);
        AbstractC165617oR.A16(c2ggA05, enumC34131dQ, c45761zk);
        AbstractC22354AkF.A1D(c2ggA05, migColorScheme);
        anonymousClass273A01.A2O(c2ggA05);
        C26u c26uA01 = C26D.A01(c41681s6, null, 0);
        c26uA01.A0P();
        c26uA01.A0J();
        C2HE c2heA0n = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n.A2q(C25506Bxi.A08(c41681s6, str));
        c2heA0n.A2T();
        c2heA0n.A2Y();
        Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
        c2heA0n.A2O(alignment);
        AbstractC165607oQ.A1L(c26uA01, c2heA0n);
        C2HE c2heA0n2 = AbstractC165607oQ.A0n(c41681s6, migColorScheme, 0);
        c2heA0n2.A2q(C25506Bxi.A09(boe, str));
        c2heA0n2.A2V();
        c2heA0n2.A2c();
        c2heA0n2.A2O(alignment);
        AbstractC165607oQ.A1L(c26uA01, c2heA0n2);
        AbstractC22352AkD.A1H(c26uA01, anonymousClass273A01);
        C24059BZg c24059BZgA05 = C25400Bw0.A05(c41681s6);
        c24059BZgA05.A2P(fbUserSession);
        boolean zEquals = str.equals(str2);
        C25400Bw0 c25400Bw0 = c24059BZgA05.A01;
        c25400Bw0.A08 = zEquals;
        c25400Bw0.A03 = Boolean.valueOf(zEquals);
        c25400Bw0.A05 = false;
        c24059BZgA05.A01.A01 = c41681s6.A0G(C25362BvO.class, "CoplayEditPermissionsAppVisibilityComponent", new Object[]{str, c89744Gn}, -1370976166);
        c24059BZgA05.A2Q(migColorScheme);
        return AbstractC22352AkD.A0S(c24059BZgA05.A2N(), anonymousClass273A01);
    }
}
