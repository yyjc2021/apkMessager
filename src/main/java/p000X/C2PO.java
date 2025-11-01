package p000X;

import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.model.threads.ThreadParticipant;
import com.facebook.messaging.model.threads.ThreadSummary;
import com.facebook.privacy.e2ee.EncryptedBlob;
import com.facebook.user.model.UserKey;
import com.facebook.xapp.messaging.capability.vector.Capabilities;

/* renamed from: X.2PO, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2PO {
    public static final String A00(ThreadSummary threadSummary) {
        ThreadParticipant threadParticipantA02;
        ParticipantInfo participantInfo;
        UserKey userKey;
        String str;
        Capabilities capabilities = threadSummary.A13;
        if (capabilities != null && capabilities.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1)) {
            return C18O.A0g(threadSummary.A0i);
        }
        if (!threadSummary.A2S || (threadParticipantA02 = C2P5.A02(threadSummary)) == null || (participantInfo = threadParticipantA02.A05) == null || (userKey = participantInfo.A0G) == null || (str = userKey.f3830id) == null) {
            return null;
        }
        return str;
    }

    public static final String A01(ThreadSummary threadSummary) {
        Capabilities capabilities = threadSummary.A13;
        if (capabilities != null && capabilities.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1)) {
            return C18O.A0g(threadSummary.A0i);
        }
        if (threadSummary.A2S) {
            return String.valueOf(threadSummary.A1Y);
        }
        return null;
    }

    public static final boolean A02(ThreadSummary threadSummary) {
        C24750yX.A0G(threadSummary, 0);
        Capabilities capabilities = threadSummary.A13;
        return (capabilities != null ? capabilities.A00(EncryptedBlob.ENCRYPTED_DEK_LENGTH_VERSION1) : false) || threadSummary.A2S;
    }

    public static final boolean A03(C29B c29b) {
        C24750yX.A0G(c29b, 0);
        Object objA02 = c29b.A05.A02("NEW_FRIEND_BUMP_ENABLED", null);
        return ((Boolean) (objA02 != null ? objA02 : false)).booleanValue();
    }
}
