package p000X;

import com.facebook.messaging.model.messages.Message;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MontageShareIntentModel;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.GtF */
/* loaded from: classes7.dex */
public final class C35490GtF implements HPS {
    @Override // p000X.HPS
    public Class BH7() {
        return MontageShareIntentModel.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HPS
    public /* bridge */ /* synthetic */ C34320GIa Bdp(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        C35447GsR c35447GsR;
        MontageShareIntentModel montageShareIntentModel = (MontageShareIntentModel) broadcastFlowIntentModel;
        C24750yX.A0G(montageShareIntentModel, 0);
        Message message = montageShareIntentModel.A00;
        if (message == null) {
            throw AnonymousClass001.A0O();
        }
        ImmutableList immutableList = message.A18;
        if (immutableList.size() > 1) {
            C35446GsQ c35446GsQ = new C35446GsQ();
            c35446GsQ.A00 = immutableList;
            c35447GsR = c35446GsQ;
        } else {
            C35447GsR c35447GsR2 = new C35447GsR();
            c35447GsR2.A00 = message;
            c35447GsR = c35447GsR2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C34320GIa(c35447GsR);
    }
}
