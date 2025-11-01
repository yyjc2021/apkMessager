package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.avatar.avatardetail.activity.AvatarDetailActivity;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;

/* renamed from: X.Car */
/* loaded from: classes6.dex */
public abstract class AbstractC26282Car {
    public static final void A00(Context context, ThreadKey threadKey, UserKey userKey, Integer num) {
        String str;
        AbstractC93754aD.A1L(context, num);
        FbUserSession fbUserSessionA08 = AbstractC93764aE.A08(context);
        AbstractC272018e.A05(82836);
        if (C5TS.A00(fbUserSessionA08)) {
            AbstractC272018e.A05(82646);
            String str2 = userKey.f3830id;
            C24750yX.A0C(str2);
            C62112rg c62112rgA0A = C18O.A0A(C18P.A0J(fbUserSessionA08), "avatar_details_opened");
            if (c62112rgA0A.isSampled()) {
                switch (num.intValue()) {
                    case 0:
                        str = "sticker";
                        break;
                    case 1:
                        str = "thread_profile";
                        break;
                    case 2:
                        str = "thread_details";
                        break;
                    case 3:
                        str = "thread_item_preview";
                        break;
                    default:
                        str = "settings";
                        break;
                }
                c62112rgA0A.A7f("surface", str);
                c62112rgA0A.A7f("avatar_user_id", str2);
                c62112rgA0A.Beo();
            }
            Intent intentA0E = C18N.A0E(context, AvatarDetailActivity.class);
            intentA0E.setFlags(268435456);
            intentA0E.putExtra("avatar_detail_thread_key", threadKey);
            intentA0E.putExtra("avatar_detail_user_key", userKey);
            AbstractC22354AkF.A10(context, intentA0E, AbstractC22359AkK.A0q());
        }
    }
}
