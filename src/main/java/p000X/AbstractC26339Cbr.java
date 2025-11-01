package p000X;

import android.content.Context;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.MemberActionsState;
import com.facebook.user.model.User;

/* renamed from: X.Cbr, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26339Cbr {
    public static final boolean A00(Context context, FbUserSession fbUserSession, C26140CTq c26140CTq, User user) {
        Long l;
        C24750yX.A0I(context, c26140CTq);
        C18O.A1L(user, 2, fbUserSession);
        AbstractC272018e.A05(83069);
        if (!DA9.A02(fbUserSession, c26140CTq, 8) || DA9.A03(fbUserSession, user)) {
            return false;
        }
        MemberActionsState memberActionsState = c26140CTq.A00;
        return DA9.A00((memberActionsState == null || (l = memberActionsState.A00) == null) ? 0L : l.longValue(), 2);
    }
}
