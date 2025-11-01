package p000X;

import android.text.SpannableString;
import android.text.style.TypefaceSpan;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.litho.annotations.Comparable;
import com.facebook.litho.annotations.Prop;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* renamed from: X.Btn, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C25286Btn extends AbstractC63432tz {

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public FbUserSession A00;

    @Comparable(type = 13)
    @Prop(optional = false, resType = EnumC680238d.NONE)
    public MigColorScheme A01;

    public C25286Btn() {
        super("AccountSwitchCompleteNotificationComponent");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0139  */
    @Override // p000X.AbstractC63432tz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public C1GB A0m(C41681s6 c41681s6) {
        String str;
        C51332Ox c51332OxA0D;
        FbUserSession fbUserSession = this.A00;
        MigColorScheme migColorScheme = this.A01;
        C24750yX.A0G(c41681s6, 0);
        C18P.A1I(fbUserSession, migColorScheme);
        User userA0Y = C18P.A0Y();
        C36571hz c36571hz = (C36571hz) C1C7.A02(null, fbUserSession, 16670);
        AnonymousClass273 anonymousClass273A01 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A01.A0T();
        anonymousClass273A01.A1A(C01882._name_removed__res_0x7f190018);
        anonymousClass273A01.A2V();
        C6G4 c6g4A05 = C6G3.A05(c41681s6);
        c6g4A05.A0T();
        c6g4A05.A01.A08 = ((AbstractC88894Cm) c6g4A05).A02.A05(C01882._name_removed__res_0x7f190019);
        c6g4A05.A2X(migColorScheme.BHB());
        c6g4A05.A2W(migColorScheme.BHB());
        c6g4A05.A2c(419430400);
        AnonymousClass277 anonymousClass277 = AnonymousClass277.LEFT;
        c6g4A05.A21(anonymousClass277, 2132344837);
        c6g4A05.A21(AnonymousClass277.RIGHT, 2132344837);
        c6g4A05.A2Z(2132344837);
        c6g4A05.A2Y(C01882._name_removed__res_0x7f19000d);
        c6g4A05.A0K();
        if (userA0Y == null || (str = userA0Y.A0a.displayName) == null) {
            str = "";
        }
        AnonymousClass273 anonymousClass273A012 = AbstractC474926y.A01(c41681s6, null);
        AbstractC22353AkE.A1G(anonymousClass273A012, migColorScheme);
        anonymousClass273A012.A0T();
        AnonymousClass273 anonymousClass273A013 = AbstractC474926y.A01(c41681s6, null);
        C53332Zj c53332ZjA05 = C53322Zi.A05(c41681s6);
        c53332ZjA05.A2P(fbUserSession);
        c53332ZjA05.A2Q(AbstractC53282Ze.A06);
        c53332ZjA05.A2R(migColorScheme);
        UserKey userKey = null;
        if (userA0Y == null) {
            c51332OxA0D = userKey != null ? c36571hz.A0D() : c36571hz.A0L(userKey, EnumC53342Zk.A0G.tileBadge);
        } else if (userA0Y.A04() != null) {
            c51332OxA0D = c36571hz.A0N(userA0Y.A04(), EnumC53342Zk.A0G.tileBadge);
        } else {
            userKey = userA0Y.A0n;
            if (userKey != null) {
            }
        }
        c53332ZjA05.A2S(c51332OxA0D);
        c53332ZjA05.A0L();
        c53332ZjA05.A20(anonymousClass277, AbstractC22353AkE.A02());
        anonymousClass273A013.A2P(c53332ZjA05.A2N());
        anonymousClass273A013.A2U();
        anonymousClass273A012.A2O(anonymousClass273A013);
        C0DK c0dkA0H = AbstractC165637oT.A0H(c41681s6.A0C);
        TypefaceSpan typefaceSpan = new TypefaceSpan("sans-serif-medium");
        c0dkA0H.A02(2132017863);
        c0dkA0H.A04(str, "%1$s", new Object[]{typefaceSpan}, 0);
        SpannableString spannableStringA00 = c0dkA0H.A00();
        AnonymousClass273 anonymousClass273A014 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A014.A21(anonymousClass277, C01882._name_removed__res_0x7f19000e);
        anonymousClass273A014.A2U();
        C2HE c2heA0i = AbstractC22359AkK.A0i(c41681s6, spannableStringA00, false);
        c2heA0i.A2p(migColorScheme);
        c2heA0i.A0L();
        c2heA0i.A2g(1);
        c2heA0i.A0K();
        c2heA0i.A2Z();
        c2heA0i.A2U();
        anonymousClass273A014.A2O(c2heA0i);
        anonymousClass273A012.A2O(anonymousClass273A014);
        AnonymousClass273 anonymousClass273A015 = AbstractC474926y.A01(c41681s6, null);
        anonymousClass273A015.A1N(C01882._name_removed__res_0x7f190014);
        anonymousClass273A015.A21(AnonymousClass277.BOTTOM, C01882._name_removed__res_0x7f19000e);
        anonymousClass273A015.A2O(anonymousClass273A012);
        anonymousClass273A015.A2U();
        c6g4A05.A2d(anonymousClass273A015.A00);
        return AbstractC22352AkD.A0S(c6g4A05.A2N(), anonymousClass273A01);
    }

    @Override // p000X.C1GB
    public final Object[] getProps() {
        return new Object[]{this.A00, this.A01};
    }
}
