package p000X;

import com.instagram.direct.modularsync.manager.impl.MDCoreSyncManagerImpl;
import com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks;

/* renamed from: X.SSw */
/* loaded from: classes11.dex */
public final class C56713SSw extends MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineShouldExecuteSyncCallback {
    public final /* synthetic */ MDCoreSyncManagerImpl A00;

    public C56713SSw(MDCoreSyncManagerImpl mDCoreSyncManagerImpl) {
        this.A00 = mDCoreSyncManagerImpl;
    }

    @Override // com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineShouldExecuteSyncCallback
    public boolean callback(int i) {
        String str = this.A00.DEBUG_LOG_TAG;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("Should execute sync ");
        sbA0k.append(true);
        sbA0k.append(" for sync group ");
        C24750yX.A0I(str, AbstractC93734aB.A1A(sbA0k, i));
        return true;
    }
}
