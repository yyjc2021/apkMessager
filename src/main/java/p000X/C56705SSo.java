package p000X;

import com.instagram.direct.modularsync.manager.impl.MDCoreSyncManagerImpl;
import com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks;

/* renamed from: X.SSo */
/* loaded from: classes11.dex */
public final class C56705SSo extends MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidReceiveDeltaCallback {
    public final /* synthetic */ MDCoreSyncManagerImpl A00;

    public C56705SSo(MDCoreSyncManagerImpl mDCoreSyncManagerImpl) {
        this.A00 = mDCoreSyncManagerImpl;
    }

    @Override // com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidReceiveDeltaCallback
    public boolean callback(int i, byte[] bArr) {
        C24750yX.A0G(bArr, 1);
        MDCoreSyncManagerImpl mDCoreSyncManagerImpl = this.A00;
        C24750yX.A0I(mDCoreSyncManagerImpl.DEBUG_LOG_TAG, AbstractC10760Rg.A0V("Received delta for sync group: ", i));
        try {
            mDCoreSyncManagerImpl.coreSyncEventListener.COF(bArr);
            return true;
        } catch (Exception e) {
            String str = mDCoreSyncManagerImpl.DEBUG_LOG_TAG;
            String strA0V = AbstractC10760Rg.A0V("Error processing delta for sync group ", i);
            AbstractC93754aD.A1N(str, strA0V, 1);
            C18960nH.A0H(str, strA0V, e);
            return true;
        }
    }
}
