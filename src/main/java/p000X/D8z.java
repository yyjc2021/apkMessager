package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.common.stringformat.StringFormatUtil;

/* loaded from: classes6.dex */
public final class D8z {
    public static final String A02;
    public static final String A03;
    public static final String A04;
    public final C273418w A01 = C273318u.A00(98361);
    public final C273418w A00 = AbstractC22354AkF.A0A();

    static {
        String str = C33651cP.A1C;
        A02 = AbstractC10760Rg.A0Z(str, "groups/chats/moderation?moderation_type=%s&group_id=%s&user_id=%s");
        A03 = AbstractC10760Rg.A0Z(str, "groups/admin_home_surface?group_feed_id=%s&source=messenger");
        A04 = AbstractC10760Rg.A0Z(str, "group/%s");
    }

    public static final void A00(Context context, FbUserSession fbUserSession, D8z d8z, String str, String str2) {
        C273418w.A0E(d8z.A00).execute(new RunnableC28874DiB(context, fbUserSession, d8z, str, str2));
    }

    public final void A01(Context context, FbUserSession fbUserSession, String str) {
        AbstractC93754aD.A1K(fbUserSession, context);
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(A03, str);
        String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("https://m.facebook.com/groups/%s?view=info", str);
        C24750yX.A0F(strLocaleSafe);
        C24750yX.A0F(strLocaleSafe2);
        A00(context, fbUserSession, this, strLocaleSafe, strLocaleSafe2);
    }

    public final void A02(Context context, FbUserSession fbUserSession, String str, String str2) {
        C24750yX.A0I(fbUserSession, str);
        C24750yX.A0G(context, 3);
        if (C1289065j.A01(AbstractC22358AkJ.A0t(str2), AbstractC93754aD.A0A(AbstractC18180ln.A0g(str)))) {
            return;
        }
        String strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(A04, str);
        String strLocaleSafe2 = StringFormatUtil.formatStrLocaleSafe("https://m.facebook.com/groups/%s", str);
        C24750yX.A0F(strLocaleSafe);
        C24750yX.A0F(strLocaleSafe2);
        A00(context, fbUserSession, this, strLocaleSafe, strLocaleSafe2);
    }
}
