package p000X;

import com.facebook.messaging.sharing.broadcastflow.BroadcastFlowActivity;

/* renamed from: X.Gsd */
/* loaded from: classes7.dex */
public final class C35459Gsd implements HPR {
    public final /* synthetic */ BroadcastFlowActivity A00;

    public C35459Gsd(BroadcastFlowActivity broadcastFlowActivity) {
        this.A00 = broadcastFlowActivity;
    }

    @Override // p000X.HPR
    public void BST() {
        AbstractC1072652a.A00(this.A00);
    }

    @Override // p000X.HPR
    public void close() {
        BroadcastFlowActivity broadcastFlowActivity = this.A00;
        AbstractC1072652a.A00(broadcastFlowActivity);
        broadcastFlowActivity.finishAffinity();
    }
}
