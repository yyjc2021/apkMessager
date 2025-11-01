package p000X;

import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.MediaShareIntentModel;
import com.google.common.collect.ImmutableList;
import redex.C$StoreFenceHelper;

/* renamed from: X.GtE */
/* loaded from: classes7.dex */
public final class C35489GtE implements HPS {
    @Override // p000X.HPS
    public Class BH7() {
        return MediaShareIntentModel.class;
    }

    @Override // p000X.HPS
    public /* bridge */ /* synthetic */ C34320GIa Bdp(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        MediaShareIntentModel mediaShareIntentModel = (MediaShareIntentModel) broadcastFlowIntentModel;
        C24750yX.A0G(mediaShareIntentModel, 0);
        ImmutableList immutableList = mediaShareIntentModel.A03;
        C35446GsQ c35446GsQ = new C35446GsQ();
        c35446GsQ.A00 = immutableList;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return new C34320GIa(c35446GsQ);
    }
}
