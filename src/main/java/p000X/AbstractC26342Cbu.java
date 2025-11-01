package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.communitymessaging.model.MemberActionsState;
import com.facebook.user.model.User;

/* renamed from: X.Cbu, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public abstract class AbstractC26342Cbu {
    public static final boolean A00(FbUserSession fbUserSession, C26140CTq c26140CTq, User user) {
        Long l;
        C18Q.A0W(c26140CTq, user, fbUserSession);
        if (c26140CTq.A01 != EnumC28011By.A0E) {
            return false;
        }
        AbstractC272018e.A05(83069);
        if (DA9.A03(fbUserSession, user)) {
            return false;
        }
        MemberActionsState memberActionsState = c26140CTq.A00;
        return DA9.A00((memberActionsState == null || (l = memberActionsState.A00) == null) ? 0L : l.longValue(), 11);
    }
}
