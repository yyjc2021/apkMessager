package p000X;

import com.facebook.messaging.modularsync.manager.impl.MessengerMsysBasedMDCoreSyncManagerImpl;
import com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks;

/* renamed from: X.SSj, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56700SSj extends MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidIrisSubscribeCallback {
    public final /* synthetic */ C57187SiI A00;

    public C56700SSj(C57187SiI c57187SiI) {
        this.A00 = c57187SiI;
    }

    @Override // com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidIrisSubscribeCallback
    public boolean callback(int i, long j, long j2) {
        C57187SiI c57187SiI = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MDCoreSyncEngineDidIrisSubscribeCallback: subscribed to Iris syncGroupID=");
        sbA0k.append(i);
        sbA0k.append(" subscribedSeqId=");
        sbA0k.append(j);
        sbA0k.append(" latestSeqId=");
        C24750yX.A0I("MDCoreSyncEngineRouter", AbstractC50863Ofy.A0u(sbA0k, j2));
        C58337TAl c58337TAl = (C58337TAl) AbstractC50863Ofy.A0o(c57187SiI.A05, i);
        if (c58337TAl == null) {
            return true;
        }
        MessengerMsysBasedMDCoreSyncManagerImpl messengerMsysBasedMDCoreSyncManagerImpl = c58337TAl.A00;
        C24750yX.A0I(messengerMsysBasedMDCoreSyncManagerImpl.getTag(), AbstractC10760Rg.A0j("Subscribed to Iris subscribedSeqId=", " latestSeqId=", j, j2));
        ((AbstractC879847y) messengerMsysBasedMDCoreSyncManagerImpl.msysFirstSubscribedAtSeqId).A0U(Long.valueOf(j));
        messengerMsysBasedMDCoreSyncManagerImpl.coreSyncEventListener.CA7(j, j2);
        return true;
    }
}
