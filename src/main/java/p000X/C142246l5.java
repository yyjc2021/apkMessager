package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.quicklog.QuickPerformanceLoggerProvider;
import com.messagingclient.componentslogger.MCIComponentAttributionLoggerAndroidBridge;
import com.messagingclient.componentslogger.MCIComponentAttributionLoggerAndroidBridge$Companion$EndCallback;
import com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger;
import java.util.Map;

/* renamed from: X.6l5 */
/* loaded from: classes4.dex */
public final class C142246l5 extends AbstractC56276RzS implements FBFOAMessagingSendToSentLogger {
    public static String A00(Integer num) {
        switch (num.intValue()) {
            case 0:
                return "failed_retry";
            case 1:
                return "exit_thread_view";
            case 2:
                return "send_trigger";
            case 3:
                return "is_e2ee";
            case 4:
                return "send_plugin_start";
            case 5:
                return "message_sender_info";
            case 6:
                return "message_send_binder";
            case 7:
                return "message_send_binder_start";
            case 8:
                return AnonymousClass000.A00(79);
            case 9:
                return AbstractC165597oP.A00(208);
            case 10:
                return "app_api_entry";
            case 11:
                return "sdk_api";
            case 12:
                return "bootstrap_status";
            case 13:
                return "mailbox_phase";
            case 14:
                return "mailbox_send_binder_executor";
            case 15:
                return "binder_send_message_not_called_reason";
            case 16:
                return "active_sends_info";
            case 17:
                return "sender_pk_init_error";
            case 18:
                return "sender_pk_init_start";
            case 19:
                return "bs2s_start";
            case 20:
                return "sender_pk_init_end";
            case 21:
                return "client_trigger_mailbox_sdk";
            case 22:
                return "app_layer_timeout_scheduled";
            default:
                return "user_session_mismatch";
        }
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogActiveSendsInfo(String str) {
        C24750yX.A0G(str, 0);
        markerAnnotate(((AbstractC56276RzS) this).A01, A00(C0RG.A08), str);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogAppApiEntry(String str) {
        C24750yX.A0G(str, 0);
        markerAnnotate(((AbstractC56276RzS) this).A01, A00(C0RG.A02), str);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogBS2SStart() {
        AbstractC56275RzR.A03(((AbstractC56276RzS) this).A01, A00(C0RG.A0B), this);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogBinderSendMessageNotCalledReason(String str) {
        C24750yX.A0G(str, 0);
        markerAnnotate(((AbstractC56276RzS) this).A01, A00(C0RG.A07), str);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogBootstrapStatus(int i) {
        markerAnnotate(((AbstractC56276RzS) this).A01, A00(C0RG.A04), i);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogClientTriggerMailboxSdk() {
        AbstractC56275RzR.A03(((AbstractC56276RzS) this).A01, A00(C0RG.A0E), this);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogExitThreadView() {
        AbstractC56275RzR.A03(((AbstractC56276RzS) this).A01, A00(C0RG.A01), this);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogFailedRetry() {
        AbstractC56275RzR.A03(((AbstractC56276RzS) this).A01, A00(C0RG.A00), this);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogIsE2ee(int i) {
        markerAnnotate(((AbstractC56276RzS) this).A01, A00(C0RG.A0N), i);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogMailboxPhase(String str) {
        C24750yX.A0G(str, 0);
        markerAnnotate(((AbstractC56276RzS) this).A01, A00(C0RG.A05), str);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogMailboxSendBinderExecutor(String str) {
        C24750yX.A0G(str, 0);
        markerAnnotate(((AbstractC56276RzS) this).A01, A00(C0RG.A06), str);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogMessageSendBinder(String str) {
        C24750yX.A0G(str, 0);
        C142236l4 c142236l4 = ((AbstractC56276RzS) this).A01;
        markerAnnotate(c142236l4, A00(C0RG.A0u), str);
        AbstractC56275RzR.A03(c142236l4, A00(C0RG.A15), this);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogMessageSenderInfo(String str) {
        C24750yX.A0G(str, 0);
        markerAnnotate(((AbstractC56276RzS) this).A01, A00(C0RG.A0j), str);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogNavigationChain(String str) {
        if (str != null) {
            markerAnnotate(((AbstractC56276RzS) this).A01, A00(C0RG.A1O), str);
        }
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogSDKApi(String str) {
        C24750yX.A0G(str, 0);
        markerAnnotate(((AbstractC56276RzS) this).A01, A00(C0RG.A03), str);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogScheduledAppLayerTimeout() {
        markerAnnotate(((AbstractC56276RzS) this).A01, A00(C0RG.A0F), true);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogSendAttribution(String str) {
        if (str != null) {
            markerAnnotate(((AbstractC56276RzS) this).A01, A00(C0RG.A1G), str);
        }
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogSendPluginStart() {
        AbstractC56275RzR.A03(((AbstractC56276RzS) this).A01, A00(C0RG.A0Y), this);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogSendTrigger(String str) {
        C24750yX.A0G(str, 0);
        markerAnnotate(((AbstractC56276RzS) this).A01, A00(C0RG.A0C), str);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogSenderPkInitEnd() {
        AbstractC56275RzR.A03(((AbstractC56276RzS) this).A01, A00(C0RG.A0D), this);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogSenderPkInitError(String str) {
        C24750yX.A0G(str, 0);
        markerAnnotate(((AbstractC56276RzS) this).A01, A00(C0RG.A09), str);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogSenderPkInitStart() {
        AbstractC56275RzR.A03(((AbstractC56276RzS) this).A01, A00(C0RG.A0A), this);
    }

    @Override // com.meta.foa.facebook.performancelogging.s2s.FBFOAMessagingSendToSentLogger
    public void onLogUserSessionMismatch() {
        markerAnnotate(((AbstractC56276RzS) this).A01, A00(C0RG.A0G), true);
    }

    @Override // p000X.AbstractC56276RzS, com.meta.foa.performancelogging.s2s.FOAMessagingSendToSentLogger
    public void onStartFlow() {
        super.onStartFlow();
        C142236l4 c142236l4 = ((AbstractC56276RzS) this).A01;
        final int i = c142236l4.A08.A00;
        final int i2 = c142236l4.A06;
        MCIComponentAttributionLoggerAndroidBridge.MCIComponentAttributionLoggerAddLoggingRule(i, i2, 128, true, 15, true, 100, "ps2s_");
        MCIComponentAttributionLoggerAndroidBridge.MCIComponentAttributionLoggerAddEndCallbackRule(i, i2, 128, true, new MCIComponentAttributionLoggerAndroidBridge$Companion$EndCallback() { // from class: X.6lD
            @Override // com.messagingclient.componentslogger.MCIComponentAttributionLoggerAndroidBridge$Companion$EndCallback
            public void onComponentEnd(long j, long j2, boolean z, int i3) {
                String strA1A;
                C142246l5 c142246l5 = this.A02;
                int i4 = i;
                int i5 = i2;
                Map map = ((AbstractC56276RzS) c142246l5).A03;
                C142236l4 c142236l42 = ((AbstractC56276RzS) c142246l5).A01;
                if (map.containsValue(c142236l42)) {
                    int i6 = c142236l42.A08.A00;
                    if (i6 == i4 && c142236l42.A06 == i5) {
                        strA1A = null;
                    } else {
                        StringBuilder sbA0k = AnonymousClass001.A0k();
                        sbA0k.append("appMarker does not match ");
                        sbA0k.append(i6);
                        sbA0k.append(':');
                        sbA0k.append(c142236l42.A06);
                        sbA0k.append(" vs ");
                        sbA0k.append(i4);
                        sbA0k.append(':');
                        strA1A = AbstractC93734aB.A1A(sbA0k, i5);
                    }
                } else {
                    strA1A = "null appMarker";
                }
                QuickPerformanceLogger qPLInstance = QuickPerformanceLoggerProvider.getQPLInstance();
                if (strA1A != null && qPLInstance != null) {
                    qPLInstance.markerPoint(i4, i5, "not_end_with_fmil");
                    qPLInstance.markerAnnotate(i4, i5, "not_end_with_fmil_reason", strA1A);
                }
                String strA00 = AbstractC065906w.A00(i3);
                short s = (short) i3;
                if (s == 2) {
                    c142246l5.onEndFlowSucceed(strA00);
                    return;
                }
                if (s == 4) {
                    c142246l5.onEndFlowCancel(strA00);
                } else if (s == 113) {
                    C24750yX.A0F(strA00);
                    c142246l5.onEndFlowTimeout(strA00);
                } else {
                    C24750yX.A0F(strA00);
                    c142246l5.onEndFlowFail(strA00);
                }
            }
        });
    }
}
