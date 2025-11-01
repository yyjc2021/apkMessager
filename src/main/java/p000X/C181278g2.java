package p000X;

import com.facebook.inject.FbInjector;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threadkey.ThreadKey;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.8g2 */
/* loaded from: classes5.dex */
public final class C181278g2 {
    public final UserKey A00;

    public C181278g2() {
        this.A00 = (UserKey) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 66271);
    }

    public boolean A00(Message message) {
        UserKey userKey;
        Capabilities capabilities;
        ThreadKey threadKey = message.A0V;
        if (threadKey != null && threadKey.A1J() && (capabilities = message.A0i) != null && capabilities.A00(223)) {
            return C18N.A1X(C1CO.A08(), 36318990785657663L);
        }
        UserKey userKey2 = this.A00;
        ParticipantInfo participantInfo = message.A0L;
        return (participantInfo == null || (userKey = participantInfo.A0G) == null || !userKey.equals(userKey2)) ? false : true;
    }
}
