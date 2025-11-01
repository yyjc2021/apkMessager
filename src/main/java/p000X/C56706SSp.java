package p000X;

import com.facebook.messaging.modularsync.manager.impl.MessengerMsysBasedMDCoreSyncManagerImpl;
import com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks;

/* renamed from: X.SSp, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56706SSp extends MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidReceiveResnapshotCallback {
    public final /* synthetic */ C57187SiI A00;

    public C56706SSp(C57187SiI c57187SiI) {
        this.A00 = c57187SiI;
    }

    @Override // com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidReceiveResnapshotCallback
    public boolean callback(int i, int i2, String str) {
        C57187SiI c57187SiI = this.A00;
        StringBuilder sbA0n = AnonymousClass001.A0n("MDCoreSyncEngineDidReceiveResnapshotCallback: resnapshot requested for syncGroupId=");
        sbA0n.append(i);
        sbA0n.append(" errorType=");
        sbA0n.append(i2);
        sbA0n.append(" errorMessage=");
        C24750yX.A0I("MDCoreSyncEngineRouter", AnonymousClass001.A0e(str, sbA0n));
        C58337TAl c58337TAl = (C58337TAl) AbstractC50863Ofy.A0o(c57187SiI.A05, i);
        if (c58337TAl == null) {
            return true;
        }
        MessengerMsysBasedMDCoreSyncManagerImpl messengerMsysBasedMDCoreSyncManagerImpl = c58337TAl.A00;
        C24750yX.A0I(messengerMsysBasedMDCoreSyncManagerImpl.getTag(), AbstractC10760Rg.A0F(i2, "Resnapshot requested. errorType=", " errorMessage=", str));
        messengerMsysBasedMDCoreSyncManagerImpl.coreSyncEventListener.COJ(str);
        return true;
    }
}
