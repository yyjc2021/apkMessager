package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.MemberActionsState;
import com.facebook.user.model.User;

/* renamed from: X.Cby, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26346Cby {
    public static final boolean A00(Context context, FbUserSession fbUserSession, C26140CTq c26140CTq, User user) {
        Long l;
        AbstractC93764aE.A13(context, c26140CTq, user);
        C24750yX.A0G(fbUserSession, 3);
        AbstractC272018e.A05(83069);
        if (!DA9.A02(fbUserSession, c26140CTq, 8) || DA9.A03(fbUserSession, user)) {
            return false;
        }
        MemberActionsState memberActionsState = c26140CTq.A00;
        return DA9.A00((memberActionsState == null || (l = memberActionsState.A00) == null) ? -1L : l.longValue(), 3);
    }
}
