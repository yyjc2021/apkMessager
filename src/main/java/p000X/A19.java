package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;

/* loaded from: classes5.dex */
public final class A19 {
    public C182418iB A00;
    public C206949rk A01;
    public final C273418w A02 = C273518x.A00(65608);
    public final C273418w A03 = C273518x.A00(66115);
    public final C205869pf A04 = new C205869pf(this);
    public final AbstractC89004Da A05 = new C9TX(this, 1);

    public static final void A00(FbUserSession fbUserSession, A19 a19, C201659hZ c201659hZ, String str, String str2, boolean z) {
        ThreadKey threadKey;
        C182418iB c182418iB = a19.A00;
        if (c182418iB == null || (threadKey = c182418iB.A00) == null || a19.A01 == null || str2 == null || !C18O.A0g(threadKey).equals(str)) {
            return;
        }
        Context contextA00 = FbInjector.A00();
        C24750yX.A0F(contextA00);
        C2BR c2br = (C2BR) C273318u.A05(contextA00, 66826);
        UserKey userKeyA0a = C18N.A0a(str2);
        C24750yX.A0F(userKeyA0a);
        c2br.A00(contextA00, fbUserSession, userKeyA0a).A02(new AC3(c182418iB, a19, c201659hZ, userKeyA0a, z));
    }
}
