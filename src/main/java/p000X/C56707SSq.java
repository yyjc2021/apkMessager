package p000X;

import com.instagram.direct.modularsync.manager.impl.MDCoreSyncManagerImpl;
import com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks;

/* renamed from: X.SSq */
/* loaded from: classes11.dex */
public final class C56707SSq extends MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidReceiveResnapshotCallback {
    public final /* synthetic */ MDCoreSyncManagerImpl A00;

    public C56707SSq(MDCoreSyncManagerImpl mDCoreSyncManagerImpl) {
        this.A00 = mDCoreSyncManagerImpl;
    }

    @Override // com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidReceiveResnapshotCallback
    public boolean callback(int i, int i2, String str) {
        MDCoreSyncManagerImpl mDCoreSyncManagerImpl = this.A00;
        String str2 = mDCoreSyncManagerImpl.DEBUG_LOG_TAG;
        StringBuilder sbA0n = AnonymousClass001.A0n("Resnapshot requested groupId ");
        sbA0n.append(i);
        sbA0n.append(", errorType ");
        sbA0n.append(i2);
        sbA0n.append(", errorMessage ");
        C24750yX.A0I(str2, AnonymousClass001.A0e(str, sbA0n));
        mDCoreSyncManagerImpl.coreSyncEventListener.COJ(str);
        C24750yX.A0I(mDCoreSyncManagerImpl.DEBUG_LOG_TAG, AbstractC10760Rg.A0V("Resnapshot completed groupId ", i));
        return true;
    }
}
