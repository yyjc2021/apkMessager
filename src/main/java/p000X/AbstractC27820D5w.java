package p000X;

import android.content.Context;
import android.content.Intent;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.msys.advancedcrypto.threadsettings.AdvancedCryptoThreadOpener;
import com.facebook.orca.threadview.ThreadViewActivity;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import java.util.concurrent.Executor;

/* renamed from: X.D5w, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC27820D5w {
    public static final void A00(Context context, FbUserSession fbUserSession, User user) {
        C24750yX.A0I(context, fbUserSession);
        EnumC28021Bz enumC28021BzValueOf = EnumC28021Bz.A1r;
        try {
            enumC28021BzValueOf = EnumC28021Bz.valueOf("SECRET_CONVERSATION_OPEN_THREAD_BANNER");
        } catch (IllegalArgumentException unused) {
        }
        ((AdvancedCryptoThreadOpener) C1C7.A05(fbUserSession, 82943)).A04(context, enumC28021BzValueOf, user);
    }

    public static final void A01(Context context, FbUserSession fbUserSession, User user, String str) {
        C24750yX.A0G(fbUserSession, 1);
        Fh9 fh9 = (Fh9) C28231Dh.A01(context, 100125);
        Executor executorA10 = AbstractC22358AkJ.A10();
        C1E6.A0E(new C35961H8z(context, fbUserSession, user, str, 4), fh9.A00(context, fbUserSession, null, user), executorA10);
    }

    public static final void A02(Context context, User user, String str) {
        AbstractC93754aD.A1K(context, user);
        EnumC28021Bz enumC28021BzValueOf = EnumC28021Bz.A1r;
        try {
            enumC28021BzValueOf = EnumC28021Bz.valueOf(str);
        } catch (IllegalArgumentException unused) {
        }
        C51S c51s = (C51S) C28231Dh.A01(context, 65901);
        UserKey userKey = user.A0n;
        C24750yX.A0C(userKey);
        Intent intentA1A = ThreadViewActivity.A1A(context, C51S.A00(c51s, userKey));
        intentA1A.putExtra("extra_thread_view_source", enumC28021BzValueOf);
        AbstractC10200Or.A09(context, intentA1A);
    }
}
