package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* loaded from: classes7.dex */
public final class GGA {
    public static GAJ A00(FbUserSession fbUserSession, ThreadKey threadKey, int i) {
        C18P.A1I(fbUserSession, threadKey);
        GAJ gaj = new GAJ();
        gaj.A01 = fbUserSession;
        gaj.A02 = threadKey;
        gaj.A00 = i;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return gaj;
    }
}
