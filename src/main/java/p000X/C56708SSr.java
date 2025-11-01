package p000X;

import com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks;

/* renamed from: X.SSr, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C56708SSr extends MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineFatalErrorHandler {
    public final /* synthetic */ C57187SiI A00;

    public C56708SSr(C57187SiI c57187SiI) {
        this.A00 = c57187SiI;
    }

    @Override // com.messagingclient.deliverykit.mdcore.syncengine.MDCoreSyncEngineMCFBridgeCallbacks.MDCoreSyncEngineFatalErrorHandler
    public void callback(String str) {
        C24750yX.A0G(str, 0);
        InterfaceC09250Jq interfaceC09250JqACl = ((C0NX) C273418w.A0D(this.A00.A01)).ACl("Fatal error in MDCoreSyncEngine", 554570342);
        interfaceC09250JqACl.A8c("error_message", str);
        interfaceC09250JqACl.report();
    }
}
