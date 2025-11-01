package p000X;

import com.facebook.msys.mca.MailboxFutureImpl;
import com.messagingclient.componentslogger.components_loggerMCFBridgejniDispatcher;
import com.messenger.mciqpl.QPLAPI;

/* renamed from: X.51e */
/* loaded from: classes4.dex */
public final class C1070751e extends MailboxFutureImpl {
    public int A00;

    public C1070751e(InterfaceExecutorC879147r interfaceExecutorC879147r) {
        super(interfaceExecutorC879147r);
        this.A00 = 0;
    }

    @Override // com.facebook.msys.mca.MailboxObservableImpl
    public void onResultCallbackEnd() {
        int i = this.A00;
        QPLAPI.MCIQPLMarkerPoint(65674998, "result_callback_end", i);
        int iMCIComponentAttributionLoggerErrorCountNative = components_loggerMCFBridgejniDispatcher.MCIComponentAttributionLoggerErrorCountNative(65674998, i, 64);
        int iMCIComponentAttributionLoggerErrorCountNative2 = components_loggerMCFBridgejniDispatcher.MCIComponentAttributionLoggerErrorCountNative(65674998, i, 8);
        components_loggerMCFBridgejniDispatcher.MCIComponentAttributionLoggerEndNative(65674998, i);
        QPLAPI.MCIQPLMarkerEnd(65674998, i, iMCIComponentAttributionLoggerErrorCountNative + iMCIComponentAttributionLoggerErrorCountNative2 == 0 ? (short) 2 : (short) 3);
    }

    @Override // com.facebook.msys.mca.MailboxFutureImpl, p000X.AbstractC62092re, com.facebook.msys.mca.MailboxObservableImpl
    public synchronized void onSetResult() {
        QPLAPI.MCIQPLMarkerPoint(65674998, "result_callback_start", this.A00);
        super.onSetResult();
    }
}
