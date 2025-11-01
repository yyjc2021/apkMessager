package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.xapp.messaging.threadview.model.businessfeedback.BusinessFeedbackMetadata;

/* renamed from: X.8bk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public abstract class AbstractC179258bk {
    public static final boolean A00(FbUserSession fbUserSession, Message message) {
        if (message == null || AbstractC182408iA.A07(message)) {
            return false;
        }
        BusinessFeedbackMetadata businessFeedbackMetadata = message.A0p;
        ParticipantInfo participantInfo = message.A0L;
        return ((participantInfo != null ? participantInfo.A08 : null) == C1CR.A08) && !C24750yX.areEqual(participantInfo != null ? participantInfo.A0G.f3830id : null, ((FbUserSessionImpl) fbUserSession).A00) && businessFeedbackMetadata != null && businessFeedbackMetadata.A00;
    }
}
