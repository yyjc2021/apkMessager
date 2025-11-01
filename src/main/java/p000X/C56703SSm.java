package p000X;

import com.instagram.direct.modularsync.manager.impl.MDCoreSyncManagerImpl;
import com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks;

/* renamed from: X.SSm */
/* loaded from: classes11.dex */
public final class C56703SSm extends MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidIrisUnsubscribeCallback {
    public final /* synthetic */ MDCoreSyncManagerImpl A00;

    public C56703SSm(MDCoreSyncManagerImpl mDCoreSyncManagerImpl) {
        this.A00 = mDCoreSyncManagerImpl;
    }

    @Override // com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidIrisUnsubscribeCallback
    public boolean callback(boolean z, int i, boolean z2) {
        MDCoreSyncManagerImpl mDCoreSyncManagerImpl = this.A00;
        String str = mDCoreSyncManagerImpl.DEBUG_LOG_TAG;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Unsubscribed to iris fromNetworkError ");
        sbA0k.append(z);
        sbA0k.append(", networkErrorCode ");
        sbA0k.append(i);
        C24750yX.A0I(str, AbstractC50864Ofz.A17(", didScheduleNewSync ", sbA0k, z2));
        mDCoreSyncManagerImpl.coreSyncEventListener.CA8();
        return true;
    }
}
