package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.google.common.util.concurrent.SettableFuture;

/* renamed from: X.G9t */
/* loaded from: classes7.dex */
public final class C34156G9t {
    public final C273418w A01 = AbstractC165607oQ.A0J();
    public final C273418w A00 = AbstractC22354AkF.A0A();

    public final void A00(Context context, FbUserSession fbUserSession, User user, String str) {
        C24750yX.A0I(context, fbUserSession);
        HK8 hk8 = new HK8(context, this, str, 23);
        C51S c51s = (C51S) C28231Dh.A01(context, 65901);
        UserKey userKey = user.A0n;
        C24750yX.A0C(userKey);
        ThreadKey threadKeyA00 = C51S.A00(c51s, userKey);
        if (threadKeyA00 != null) {
            SettableFuture settableFutureA04 = ((C112695Px) AbstractC272018e.A07(context, 82912)).A04(fbUserSession, user, false);
            C273418w.A0J(this.A00, ED8.A00(threadKeyA00, hk8, 77), settableFutureA04);
        }
    }
}
