package p000X;

import com.facebook.messaging.model.share.Share;
import com.facebook.messaging.model.share.ShareMedia;
import com.facebook.messaging.sharing.broadcastflow.intent.model.BroadcastFlowIntentModel;
import com.facebook.messaging.sharing.broadcastflow.intent.model.FacebookStoryIntentModel;
import com.google.common.collect.ImmutableList;

/* renamed from: X.GtB */
/* loaded from: classes7.dex */
public final class C35486GtB implements HPS {
    @Override // p000X.HPS
    public Class BH7() {
        return FacebookStoryIntentModel.class;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000X.HPS
    public /* bridge */ /* synthetic */ C34320GIa Bdp(BroadcastFlowIntentModel broadcastFlowIntentModel) {
        FacebookStoryIntentModel facebookStoryIntentModel = (FacebookStoryIntentModel) broadcastFlowIntentModel;
        C24750yX.A0G(facebookStoryIntentModel, 0);
        Share share = facebookStoryIntentModel.A00;
        ImmutableList immutableList = share.A04;
        return new C34320GIa(new C35454GsY(!immutableList.isEmpty() ? ((ShareMedia) immutableList.get(0)).A03 : null, share.A0D, share.A0A, share.A07, share.A0H));
    }
}
