package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;

/* renamed from: X.80N */
/* loaded from: classes5.dex */
public final class C80N {
    public final boolean A00(Context context, FbUserSession fbUserSession, C200209db[] c200209dbArr) {
        boolean zA0Q = C24750yX.A0Q(0, fbUserSession, context);
        int length = c200209dbArr.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            if (c200209dbArr[i].A00 == C0RG.A0u) {
                if (AbstractC31971Xk.A00(context) || !C18N.A1X(C1CO.A03(), 72341001749928225L)) {
                    break;
                }
                return zA0Q;
            }
            i++;
        }
        return false;
    }
}
