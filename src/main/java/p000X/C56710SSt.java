package p000X;

import com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks;
import java.util.Iterator;

/* renamed from: X.SSt, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56710SSt extends MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineRequestCallback {
    public final /* synthetic */ C57187SiI A00;

    public C56710SSt(C57187SiI c57187SiI) {
        this.A00 = c57187SiI;
    }

    @Override // com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineRequestCallback
    public void callback(long j, int i) {
        C57187SiI c57187SiI = this.A00;
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("MDCoreSyncEngineRequestCallback: sequenceId=");
        sbA0k.append(j);
        sbA0k.append(" subscriptionReason=");
        C24750yX.A0I("MDCoreSyncEngineRouter", AbstractC93734aB.A1A(sbA0k, i));
        Iterator itA10 = AnonymousClass001.A10(c57187SiI.A05);
        while (itA10.hasNext()) {
            String tag = ((C58337TAl) C18P.A0g(itA10)).A00.getTag();
            StringBuilder sbA0k2 = AnonymousClass001.A0k();
            sbA0k2.append("MessengerMsysBasedMDCoreSyncManagerImpl: sequenceId=");
            sbA0k2.append(j);
            sbA0k2.append(" subscriptionReason=");
            C24750yX.A0I(tag, AbstractC93734aB.A1A(sbA0k2, i));
        }
    }
}
