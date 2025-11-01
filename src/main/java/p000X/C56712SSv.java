package p000X;

import com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks;

/* renamed from: X.SSv, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56712SSv extends MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineShouldExecuteSyncCallback {
    public final /* synthetic */ C57187SiI A00;

    public C56712SSv(C57187SiI c57187SiI) {
        this.A00 = c57187SiI;
    }

    @Override // com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineShouldExecuteSyncCallback
    public boolean callback(int i) {
        C57187SiI c57187SiI = this.A00;
        C24750yX.A0I("MDCoreSyncEngineRouter", AbstractC10760Rg.A0V("MDCoreSyncEngineShouldExecuteSyncCallback: syncGroupID=", i));
        C58337TAl c58337TAl = (C58337TAl) AbstractC50863Ofy.A0o(c57187SiI.A05, i);
        if (c58337TAl == null) {
            return true;
        }
        C24750yX.A0I(c58337TAl.A00.getTag(), "shouldExecuteSyncCallback");
        return true;
    }
}
