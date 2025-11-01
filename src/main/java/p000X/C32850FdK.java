package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.auth.usersession.manager.FbUserSessionImpl;
import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.model.messages.ParticipantInfo;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.ForwardIntentModel;

/* renamed from: X.FdK */
/* loaded from: classes7.dex */
public final class C32850FdK {
    public FbUserSession A00;

    public final boolean A00(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        if (broadcastFlowIntentModel instanceof ForwardIntentModel) {
            ForwardIntentModel forwardIntentModel = (ForwardIntentModel) broadcastFlowIntentModel;
            if (forwardIntentModel.BDW() == EnumC32463FLf.A0A || forwardIntentModel.BDW() == EnumC32463FLf.A0B) {
                AbstractC272018e.A05(68352);
                Message message = forwardIntentModel.A00;
                boolean zA00 = C113755Vh.A00(message);
                ParticipantInfo participantInfo = message.A0L;
                boolean zAreEqual = C24750yX.areEqual(participantInfo != null ? participantInfo.A0G.f3830id : null, ((FbUserSessionImpl) this.A00).A02);
                if (zA00 || !zAreEqual) {
                    return true;
                }
            }
        }
        return false;
    }
}
