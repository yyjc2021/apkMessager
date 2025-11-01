package p000X;

import android.content.Context;
import android.content.res.Resources;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import com.facebook.user.model.Name;
import com.facebook.user.model.User;

/* renamed from: X.Cwh */
/* loaded from: classes6.dex */
public final class C27525Cwh {
    public Context A00;
    public MigColorScheme A01;
    public HT1 A02;

    /* JADX WARN: Removed duplicated region for block: B:30:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final String A00(User user) throws Resources.NotFoundException {
        boolean z;
        String string = user.A02() != C2MA.NOT_BLOCKED ? this.A02.getString(2132019309) : "";
        C24750yX.A0F(string);
        String str = user.A1O;
        if (str != null) {
            z = AbstractC18130li.A0Q(str);
        }
        String strA0y = AbstractC22358AkJ.A0y(user);
        if (AbstractC18130li.A0Q(strA0y)) {
            strA0y = AbstractC93744aC.A0k(this.A02, 2132026132);
        }
        return !z ? !AbstractC29281Ij.A09(string) ? AbstractC10760Rg.A0k(strA0y, " \u2022 ", string) : strA0y : string;
    }

    public final InterfaceC163557ke A01(FbUserSession fbUserSession, E8L e8l, User user) {
        long j;
        C18P.A1I(fbUserSession, e8l);
        if (user == null) {
            return null;
        }
        C36571hz c36571hz = (C36571hz) C1C7.A05(fbUserSession, 16670);
        C1083656w c1083656wA0c = AbstractC22352AkD.A0c();
        String str = user.A17;
        C24750yX.A0C(str);
        try {
            j = Long.parseLong(str);
        } catch (NumberFormatException e) {
            C18960nH.A0I("GroupBlockMemberListItemCreator", "Could not parse id as long", e);
            j = 0;
        }
        c1083656wA0c.A00 = j;
        c1083656wA0c.A05(this.A01);
        c1083656wA0c.A08 = c36571hz.A0Q(user);
        Name name = user.A0a;
        String strA00 = name.A00();
        C24750yX.A0C(strA00);
        if (AbstractC18130li.A0Q(strA00)) {
            strA00 = AbstractC93744aC.A0k(this.A02, 2132026132);
        }
        String str2 = user.A1O;
        if (str2 != null && !AbstractC18130li.A0Q(str2)) {
            strA00 = str2;
        }
        c1083656wA0c.A08(strA00);
        c1083656wA0c.A07(A00(user));
        String strA002 = name.A00();
        C24750yX.A0C(strA002);
        if (AbstractC18130li.A0Q(strA002)) {
            strA002 = AbstractC93744aC.A0k(this.A02, 2132026132);
        }
        if (str2 != null && !AbstractC18130li.A0Q(str2)) {
            strA002 = str2;
        }
        c1083656wA0c.A0A = AbstractC10760Rg.A0b(strA002, A00(user), '\u00b7');
        DRR.A00(c1083656wA0c, e8l, user, 34);
        return c1083656wA0c.A00();
    }
}
