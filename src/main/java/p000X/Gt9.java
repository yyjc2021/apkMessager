package p000X;

import com.facebook.messaging.sharing.broadcastflow.intent.model.AiActivityShareIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;

/* loaded from: classes7.dex */
public final class Gt9 implements HPS {
    @Override // p000X.HPS
    public Class BH7() {
        return AiActivityShareIntentModel.class;
    }

    @Override // p000X.HPS
    public /* bridge */ /* synthetic */ C34320GIa Bdp(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        AiActivityShareIntentModel aiActivityShareIntentModel = (AiActivityShareIntentModel) broadcastFlowIntentModel;
        C24750yX.A0G(aiActivityShareIntentModel, 0);
        String strValueOf = String.valueOf(aiActivityShareIntentModel.A01);
        ECF.A1W(strValueOf);
        String str = aiActivityShareIntentModel.A03;
        String str2 = aiActivityShareIntentModel.A04;
        return new C34320GIa(new C21237ADs(str2 != null ? C0C4.A04(String.valueOf(str2)) : null, null, strValueOf, null, null, str));
    }
}
