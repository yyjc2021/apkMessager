package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* loaded from: classes7.dex */
public abstract class Fi4 {
    public static final boolean A00(Context context, FbUserSession fbUserSession) {
        boolean zA0Q = C24750yX.A0Q(0, context, fbUserSession);
        C34331dm c34331dmA0L = ECI.A0L();
        C271918d c271918dA00 = C271918d.A00(82966);
        if (c34331dmA0L.A03(fbUserSession, 80)) {
            c271918dA00.get();
            if (((C78233kH) AbstractC272018e.A05(98311)).A00(context)) {
                return zA0Q;
            }
        }
        return false;
    }
}
