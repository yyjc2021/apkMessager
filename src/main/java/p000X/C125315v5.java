package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.rsys.call.gen.CallModel;
import com.facebook.rsys.callcontext.gen.CallContext;
import com.facebook.user.model.User;
import com.facebook.user.model.UserKey;

/* renamed from: X.5v5 */
/* loaded from: classes4.dex */
public final class C125315v5 {
    public static final User A00(FbUserSession fbUserSession, ThreadKey threadKey) {
        UserKey userKeyA0R;
        if (threadKey == null || (userKeyA0R = ThreadKey.A0R(threadKey)) == null) {
            return null;
        }
        return ((C48332Ba) C1C7.A02(null, fbUserSession, 65744)).A00(userKeyA0R);
    }

    public final boolean A01(FbUserSession fbUserSession, ThreadKey threadKey) {
        CallModel callModel;
        CallContext callContext;
        String str;
        C24750yX.A0G(fbUserSession, 1);
        C80113nm c80113nmA00 = AbstractC79973nY.A00();
        if (c80113nmA00 != null && (callModel = (CallModel) ((C80023nd) c80113nmA00.getState()).A00(CallModel.class)) != null && (callContext = callModel.callContext) != null && (str = callContext.selfActorId) != null && str.length() != 0) {
            return true;
        }
        if (threadKey == null) {
            return false;
        }
        User userA00 = ((C48332Ba) C1C7.A02(null, fbUserSession, 65744)).A00(new UserKey(EnumC27841Bf.FACEBOOK, String.valueOf(threadKey.A05)));
        if (userA00 == null) {
            return false;
        }
        User userA002 = A00(fbUserSession, threadKey);
        return (userA002 != null && (userA002.A0D() || userA002.A0X == C1CR.A0B)) || userA00.A0D() || userA00.A0X == C1CR.A0B;
    }

    public final boolean A02(FbUserSession fbUserSession, ThreadKey threadKey) {
        User userA0O;
        User userA00;
        C24750yX.A0G(fbUserSession, 1);
        return threadKey != null && ((userA0O = AbstractC93764aE.A0O(C18N.A0a(String.valueOf(threadKey.A05)), fbUserSession)) == null || !userA0O.A0D()) && (userA00 = A00(fbUserSession, threadKey)) != null && (userA00.A0D() || userA00.A0X == C1CR.A0B);
    }
}
