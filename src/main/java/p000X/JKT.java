package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* loaded from: classes8.dex */
public final class JKT {
    public final JU7 A00;

    public JKT(FbUserSession fbUserSession, ThreadKey threadKey, String str, String str2, String str3) {
        if (!str.equals("All")) {
            throw C18P.A0h(str);
        }
        JU7 ju7 = new JU7();
        ju7.A01 = C1Y9.A02;
        ju7.A03 = C1YE.A01;
        ju7.A00 = fbUserSession;
        ju7.A02 = threadKey;
        ju7.A06 = str2;
        ju7.A05 = str3;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = ju7;
    }
}
