package p000X;

import com.facebook.auth.protocol.UserTypeResult;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public abstract class MaX {
    public static UserTypeResult A00(AbstractC38141kx abstractC38141kx) {
        String strA0J = C0FA.A0J(abstractC38141kx.A0G("account_id"), null);
        String strA0J2 = C0FA.A0J(abstractC38141kx.A0G("first_name"), "");
        String strA0q = AbstractC93744aC.A0q(abstractC38141kx, "last_name", "");
        String strA0q2 = AbstractC93744aC.A0q(abstractC38141kx, "full_name", "");
        String strA0q3 = AbstractC93744aC.A0q(abstractC38141kx, "profile_pic", "");
        String strA0q4 = AbstractC93744aC.A0q(abstractC38141kx, "instagram_username", null);
        String strA0q5 = AbstractC93744aC.A0q(abstractC38141kx, "account_type", null);
        String strA0q6 = AbstractC93744aC.A0q(abstractC38141kx, "instagram_login_screen_style", null);
        String strA0q7 = AbstractC93744aC.A0q(abstractC38141kx, "instagram_phone_number", null);
        boolean zA1X = AbstractC44812L6r.A1X(abstractC38141kx, ECE.A00(561));
        UserTypeResult userTypeResult = new UserTypeResult();
        userTypeResult.A00 = strA0J;
        userTypeResult.A02 = strA0J2;
        userTypeResult.A07 = strA0q;
        userTypeResult.A03 = strA0q2;
        userTypeResult.A08 = strA0q3;
        userTypeResult.A06 = strA0q4;
        userTypeResult.A01 = strA0q5;
        if (strA0q6 == null) {
            strA0q6 = "ig_sso_two_button_pink";
        }
        userTypeResult.A04 = strA0q6;
        userTypeResult.A05 = strA0q7;
        userTypeResult.A09 = zA1X;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return userTypeResult;
    }
}
