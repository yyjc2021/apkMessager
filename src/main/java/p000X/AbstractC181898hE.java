package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8hE */
/* loaded from: classes5.dex */
public abstract class AbstractC181898hE {
    /* JADX WARN: Removed duplicated region for block: B:46:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final boolean A00(Context context, FbUserSession fbUserSession, ThreadKey threadKey, ThreadSummary threadSummary, C80183nt c80183nt, C60U c60u, Capabilities capabilities) {
        UserKey userKeyA0R;
        User userA00;
        C24750yX.A0G(fbUserSession, 0);
        C24750yX.A0G(context, 1);
        C24750yX.A0G(threadSummary, 2);
        C24750yX.A0G(threadKey, 3);
        C24750yX.A0G(capabilities, 5);
        C24750yX.A0G(c80183nt, 6);
        if (((C34331dm) C272118f.A01(67365)).A03(fbUserSession, 37)) {
            boolean zA00 = C80183nt.A00(fbUserSession, threadKey);
            User user = c60u.A05;
            boolean zA02 = c80183nt.A02(fbUserSession, threadSummary, user, true, false, false);
            if (capabilities.A00(24)) {
                boolean z = zA02 ? false : true;
                if (ThreadKey.A0m(threadKey)) {
                    boolean z2 = zA02 ? false : true;
                    if (((C54182bI) C272118f.A01(67425)).A00(threadKey)) {
                        return z;
                    }
                    if (zA00 || z2 || z) {
                        if ((user != null && user.A0D()) || ((userKeyA0R = ThreadKey.A0R(threadKey)) != null && (userA00 = ((C48332Ba) C1C7.A05(fbUserSession, 65744)).A00(userKeyA0R)) != null && userA00.A0D())) {
                            C33901cz c33901cz = c60u.A06;
                            if (c33901cz != null) {
                                c33901cz.A01(C179818cm.class);
                            }
                            AbstractC272018e.A05(67833);
                            if (C18N.A1X(C1CO.A08(), 36313570532531566L)) {
                                return false;
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }
}
