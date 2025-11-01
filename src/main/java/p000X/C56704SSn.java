package p000X;

import com.facebook.messaging.modularsync.manager.impl.MessengerMsysBasedMDCoreSyncManagerImpl;
import com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks;
import redex.C$StoreFenceHelper;

/* renamed from: X.SSn, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56704SSn extends MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidReceiveDeltaCallback {
    public final /* synthetic */ C57187SiI A00;

    public C56704SSn(C57187SiI c57187SiI) {
        this.A00 = c57187SiI;
    }

    @Override // com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineDidReceiveDeltaCallback
    public boolean callback(int i, byte[] bArr) {
        C24750yX.A0G(bArr, 1);
        C57187SiI c57187SiI = this.A00;
        C24750yX.A0I("MDCoreSyncEngineRouter", AbstractC10760Rg.A0V("MDCoreSyncEngineDidReceiveDeltaCallback: received delta for syncGroupID=", i));
        C58337TAl c58337TAl = (C58337TAl) AbstractC50863Ofy.A0o(c57187SiI.A05, i);
        if (c58337TAl == null) {
            return true;
        }
        MessengerMsysBasedMDCoreSyncManagerImpl messengerMsysBasedMDCoreSyncManagerImpl = c58337TAl.A00;
        C24750yX.A0I(messengerMsysBasedMDCoreSyncManagerImpl.getTag(), "Received delta");
        try {
            InterfaceC43091uq interfaceC43091uq = messengerMsysBasedMDCoreSyncManagerImpl.deltaQueue.A03;
            CRL crl = new CRL();
            crl.A00 = bArr;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            interfaceC43091uq.DGA(crl);
            return true;
        } catch (Exception e) {
            String tag = messengerMsysBasedMDCoreSyncManagerImpl.getTag();
            AbstractC93754aD.A1N(tag, "Error processing delta", 1);
            C18960nH.A0H(tag, "Error processing delta", e);
            return true;
        }
    }
}
