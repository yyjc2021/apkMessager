package com.facebook.account.common.logging;

import android.os.Looper;
import com.facebook.fbservice.service.ServiceException;
import com.facebook.quicklog.QuickPerformanceLogger;
import dalvik.annotation.optimization.NeverInline;
import p000X.C18O;
import p000X.C1PH;
import p000X.C24750yX;
import p000X.C273418w;
import p000X.C273518x;
import p000X.C39511nr;
import p000X.L73;
import p000X.N4J;

/* loaded from: classes2.dex */
public final class AccountSwitchPerfLogger {
    public long A00;
    public long A01;
    public String A02;
    public int A03;
    public final C273418w A08 = C273518x.A00(16494);
    public final C273418w A07 = C273518x.A00(65750);
    public final C273418w A05 = C273518x.A00(67322);
    public final C273418w A06 = C273518x.A00(131160);
    public final C1PH A04 = new C1PH();

    public static final QuickPerformanceLogger A00(AccountSwitchPerfLogger accountSwitchPerfLogger) {
        return (QuickPerformanceLogger) accountSwitchPerfLogger.A08.A00.get();
    }

    @NeverInline
    public static final void A01(AccountSwitchPerfLogger accountSwitchPerfLogger, String str) {
        if (accountSwitchPerfLogger.A06()) {
            A00(accountSwitchPerfLogger).markerPoint(2293791, str);
        }
    }

    public static final void A02(AccountSwitchPerfLogger accountSwitchPerfLogger, short s) {
        A00(accountSwitchPerfLogger).endAllInstancesOfMarker(2293791, s);
        A00(accountSwitchPerfLogger).endAllInstancesOfMarker(2299785, s);
        A00(accountSwitchPerfLogger).endAllInstancesOfMarker(2305672, s);
    }

    public final void A03() {
        if (!A06() || ((C39511nr) C273418w.A0D(this.A05)).A00.Ac4(18311940959198255L)) {
            return;
        }
        A00(this).markerAnnotate(2293791, "ACCOUNT_SWITCH_OPERATION_TYPE", "Cancelling account switch due to operation failure");
        A02(this, (short) 467);
    }

    public final void A04(ServiceException serviceException) {
        C24750yX.A0G(serviceException, 0);
        int iA00 = N4J.A00(serviceException);
        String strA01 = N4J.A01(serviceException);
        if (((C39511nr) C273418w.A0D(this.A05)).A00.Ac4(18311940959198255L) && A06()) {
            A00(this).markerAnnotate(2293791, "ACCOUNT_SWITCH_OPERATION_FAILURE_CODE", iA00);
            A00(this).markerAnnotate(2293791, "ACCOUNT_SWITCH_OPERATION_ERROR", strA01);
            A02(this, (short) 3);
        }
    }

    public final void A05(String str, Boolean bool) {
        QuickPerformanceLogger quickPerformanceLoggerA00 = A00(this);
        quickPerformanceLoggerA00.markerStart(2293791);
        quickPerformanceLoggerA00.markerStart(2299785);
        quickPerformanceLoggerA00.markerAnnotate(2293791, "ACCOUNT_SWITCH_OPERATION_TYPE", str);
        int i = this.A03 + 1;
        this.A03 = i;
        quickPerformanceLoggerA00.markerAnnotate(2293791, "LOGIN_ATTEMPT_COUNT", i);
        quickPerformanceLoggerA00.markerAnnotate(2293791, "is_dbl_eligible", C18O.A1Y(bool, true));
        C1PH c1ph = this.A04;
        L73 l73 = new L73(24, this, quickPerformanceLoggerA00);
        C273418w.A07(c1ph.A02).A01();
        if (c1ph.A00) {
            return;
        }
        c1ph.A04.set(l73);
        Looper.myQueue().addIdleHandler(c1ph.A01);
        c1ph.A00 = true;
    }

    public final boolean A06() {
        return A00(this).isMarkerOn(2293791);
    }
}
