package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.battery.instrumentation.BatteryMetricsReporter;
import com.facebook.common.util.TriState;
import com.facebook.messaging.analytics.perf.efficiency.MessagingStateChangePerformanceLogger;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import java.util.concurrent.Executor;

/* renamed from: X.8JT, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8JT implements Runnable {
    public static final String __redex_internal_original_name = "MessengerWebrtcUiHandler$setupCall$1";
    public final /* synthetic */ C8BY A00;
    public final /* synthetic */ String A01;

    public C8JT(C8BY c8by, String str) {
        this.A00 = c8by;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8BY c8by = this.A00;
        if (!((C4BJ) c8by.A0v.A00.get()).BYw()) {
            C8oM.A01(C8BY.A02(c8by)).BKZ(c8by.A1W.A0A).ATA("Trying to setup a call when the user is not logged in.");
            ((C0NH) c8by.A0o.A00.get()).DBI("MessengerWebrtcUiHandler", "Trying to setup a call when the user is not logged in.");
            return;
        }
        FbUserSession fbUserSession = c8by.A0O;
        AbstractC29061Hl.A06(fbUserSession, 68193);
        C176998Qn.A01(C0R9.A00, "123");
        final String str = this.A01;
        if (str != null) {
            c8by.A1W.A09(str);
        }
        MessagingStateChangePerformanceLogger messagingStateChangePerformanceLogger = (MessagingStateChangePerformanceLogger) c8by.A0x.A00.get();
        C24750yX.A0G(fbUserSession, 0);
        messagingStateChangePerformanceLogger.A0V = true;
        messagingStateChangePerformanceLogger.A0W = true;
        MessagingStateChangePerformanceLogger.A08(messagingStateChangePerformanceLogger, (short) 2);
        MessagingStateChangePerformanceLogger.A04(messagingStateChangePerformanceLogger, "rtc_call_start");
        final C8MR c8mr = (C8MR) c8by.A0f.A00.get();
        final boolean z = c8by.A1W.A0Q;
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A05(65552);
        FbUserSession fbUserSession2 = C19p.A07;
        final FbUserSession fbUserSessionA06 = C1BN.A06(interfaceC90234Iy);
        if (((MobileConfigUnsafeContext) ((InterfaceC88924Cq) ((C95074ch) c8mr.A06.get()).A00.get())).Ac4(36310808870716903L)) {
            ((Executor) c8mr.A07.get()).execute(new Runnable() { // from class: X.8L1
                public static final String __redex_internal_original_name = "BatteryMetadataReporter$1";

                @Override // java.lang.Runnable
                public void run() {
                    BatteryMetricsReporter batteryMetricsReporter;
                    String str2;
                    C8MR c8mr2 = c8mr;
                    FbUserSession fbUserSession3 = fbUserSessionA06;
                    boolean z2 = z;
                    String str3 = str;
                    synchronized (c8mr2) {
                        if (C8Qe.A00().A01.get() == 1) {
                            batteryMetricsReporter = (BatteryMetricsReporter) c8mr2.A05.get();
                            str2 = ((C1GO) c8mr2.A04.get()).A0E() == TriState.YES ? "background" : "foreground";
                        } else {
                            batteryMetricsReporter = (BatteryMetricsReporter) c8mr2.A05.get();
                            str2 = ((C1GO) c8mr2.A04.get()).A0I() ? "background" : "foreground";
                        }
                        BatteryMetricsReporter.A01(fbUserSession3, batteryMetricsReporter, str2);
                        C8MS c8ms = c8mr2.A02;
                        if (str3 == null) {
                            c8ms.A01 = false;
                            c8ms.A00 = null;
                            c8ms.A02 = false;
                        } else {
                            c8ms.A01 = true;
                            c8ms.A00 = str3;
                            c8ms.A02 = z2;
                        }
                    }
                }
            });
        }
    }
}
