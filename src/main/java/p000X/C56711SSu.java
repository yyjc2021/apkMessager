package p000X;

import com.instagram.direct.modularsync.manager.impl.MDCoreSyncManagerImpl;
import com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks;

/* renamed from: X.SSu */
/* loaded from: classes11.dex */
public final class C56711SSu extends MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineRequestCallback {
    public final /* synthetic */ MDCoreSyncManagerImpl A00;

    public C56711SSu(MDCoreSyncManagerImpl mDCoreSyncManagerImpl) {
        this.A00 = mDCoreSyncManagerImpl;
    }

    @Override // com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineRequestCallback
    public void callback(long j, int i) {
        String str = this.A00.DEBUG_LOG_TAG;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MDCoreSyncManagerImpl MDCoreSyncEngineRequestCallback seqId ");
        sbA0k.append(j);
        sbA0k.append(", subscriptionReason ");
        C24750yX.A0I(str, AbstractC93734aB.A1A(sbA0k, i));
    }
}
