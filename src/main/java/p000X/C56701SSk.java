package p000X;

import com.instagram.direct.modularsync.manager.impl.MDCoreSyncManagerImpl;
import com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks;

/* renamed from: X.SSk */
/* loaded from: classes11.dex */
public final class C56701SSk extends MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidIrisSubscribeCallback {
    public final /* synthetic */ MDCoreSyncManagerImpl A00;

    public C56701SSk(MDCoreSyncManagerImpl mDCoreSyncManagerImpl) {
        this.A00 = mDCoreSyncManagerImpl;
    }

    @Override // com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidIrisSubscribeCallback
    public boolean callback(int i, long j, long j2) {
        MDCoreSyncManagerImpl mDCoreSyncManagerImpl = this.A00;
        String str = mDCoreSyncManagerImpl.DEBUG_LOG_TAG;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Subscribed to iris groupId ");
        sbA0k.append(i);
        sbA0k.append(", seqId ");
        sbA0k.append(j);
        sbA0k.append(", latestSeqId ");
        C24750yX.A0I(str, AbstractC50863Ofy.A0u(sbA0k, j2));
        mDCoreSyncManagerImpl.coreSyncEventListener.CA7(j, j2);
        return true;
    }
}
