package p000X;

import com.facebook.messaging.modularsync.manager.impl.MessengerMsysBasedMDCoreSyncManagerImpl;
import com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks;
import java.util.Iterator;

/* renamed from: X.SSl, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56702SSl extends MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidIrisUnsubscribeCallback {
    public final /* synthetic */ C57187SiI A00;

    public C56702SSl(C57187SiI c57187SiI) {
        this.A00 = c57187SiI;
    }

    @Override // com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidIrisUnsubscribeCallback
    public boolean callback(boolean z, int i, boolean z2) {
        C57187SiI c57187SiI = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MDCoreSyncEngineDidIrisUnsubscribeCallback: unsubscribed from Iris fromNetworkError=");
        sbA0k.append(z);
        sbA0k.append(" networkErrorCode=");
        sbA0k.append(i);
        C24750yX.A0I("MDCoreSyncEngineRouter", AbstractC50864Ofz.A17(" didScheduleNewSync=", sbA0k, z2));
        Iterator itA10 = AnonymousClass001.A10(c57187SiI.A05);
        while (itA10.hasNext()) {
            MessengerMsysBasedMDCoreSyncManagerImpl messengerMsysBasedMDCoreSyncManagerImpl = ((C58337TAl) C18P.A0g(itA10)).A00;
            String tag = messengerMsysBasedMDCoreSyncManagerImpl.getTag();
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("Unsubscribed from Iris fromNetworkError=");
            sbA0k2.append(z);
            sbA0k2.append(" networkErrorCode=");
            sbA0k2.append(i);
            C24750yX.A0I(tag, AbstractC50864Ofz.A17(" didScheduleNewSync=", sbA0k2, z2));
            messengerMsysBasedMDCoreSyncManagerImpl.coreSyncEventListener.CA8();
        }
        return true;
    }
}
