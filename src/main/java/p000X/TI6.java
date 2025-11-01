package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TI6 {
    public static SN0 A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey) {
        C18P.A1J(context, fbUserSession);
        SN0 sn0 = new SN0();
        sn0.A00 = context;
        sn0.A02 = threadKey;
        sn0.A01 = fbUserSession;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return sn0;
    }
}
