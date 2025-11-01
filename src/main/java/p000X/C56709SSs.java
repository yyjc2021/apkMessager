package p000X;

import com.instagram.direct.modularsync.manager.impl.MDCoreSyncManagerImpl;
import com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks;

/* renamed from: X.SSs */
/* loaded from: classes11.dex */
public final class C56709SSs extends MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineFatalErrorHandler {
    public final /* synthetic */ MDCoreSyncManagerImpl A00;

    public C56709SSs(MDCoreSyncManagerImpl mDCoreSyncManagerImpl) {
        this.A00 = mDCoreSyncManagerImpl;
    }

    @Override // com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineFatalErrorHandler
    public void callback(String str) {
        C24750yX.A0G(str, 0);
        String str2 = this.A00.DEBUG_LOG_TAG;
        String strA0Z = AbstractC10760Rg.A0Z("MDCoreSyncEngineFatalErrorHandler ", str);
        C24750yX.A0I(str2, strA0Z);
        C18960nH.A0E(str2, strA0Z);
    }
}
