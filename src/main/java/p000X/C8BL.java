package p000X;

import com.facebook.auth.usersession.FbUserSession;
import com.facebook.papaya.p085fb.messenger.MessengerPapayaFederatedAnalyticsWorker;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.rtc.interfaces.RtcCallStartParams;

/* renamed from: X.8BL, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C8BL implements InterfaceC22176Ah4 {
    public final /* synthetic */ AnonymousClass463 A00;
    public final /* synthetic */ RtcCallStartParams A01;

    public C8BL(AnonymousClass463 anonymousClass463, RtcCallStartParams rtcCallStartParams) {
        this.A00 = anonymousClass463;
        this.A01 = rtcCallStartParams;
    }

    @Override // p000X.InterfaceC22176Ah4
    public void C30(FbUserSession fbUserSession, boolean z) {
        AnonymousClass463 anonymousClass463 = this.A00;
        C186958qt c186958qt = (C186958qt) anonymousClass463.A02.A00.get();
        C273418w.A0C(c186958qt.A07).markerPoint(16252929, "engine_init_end");
        C8BM c8bm = (C8BM) c186958qt.A05.A00.get();
        synchronized (c8bm) {
            C8Qj c8Qj = c8bm.A00;
            if (c8Qj != null) {
                C8Qj c8QjA00 = C8BM.A00();
                C0M4 c0m4 = c8bm.A01.A00;
                ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(16252929, "engine_init_th_cpu_ms", c8QjA00.A03 - c8Qj.A03);
                ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(16252929, "engine_init_class_load_attempts", c8QjA00.A00 - c8Qj.A00);
                ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(16252929, "engine_init_start_mem", c8Qj.A01);
                ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(16252929, "engine_init_end_mem", c8QjA00.A01);
                ((QuickPerformanceLogger) c0m4.get()).markerAnnotate(16252929, "engine_init_ps_cpu_ms", c8QjA00.A02 - c8Qj.A02);
                c8bm.A00 = null;
            }
        }
        c186958qt.A0I = true;
        C186958qt.A02(c186958qt);
        RtcCallStartParams rtcCallStartParams = this.A01;
        if (rtcCallStartParams != null) {
            C191158zE c191158zEA01 = AnonymousClass463.A01(anonymousClass463);
            String str = rtcCallStartParams.A0E;
            if (z) {
                C24750yX.A0C(str);
                c191158zEA01.A04(str, 11);
                return;
            }
            C24750yX.A0C(str);
            c191158zEA01.A04(str, 12);
            C174218Bn c174218Bn = (C174218Bn) C1C7.A02(null, fbUserSession, 66400);
            if (c174218Bn.A08) {
                C78343kV.A03.A06("RtcLauncherImpl", AbstractC10760Rg.A0Z("Engine init completed, but failed. Aborting call ", str), new Object[0]);
                C273418w.A0G(anonymousClass463.A0M);
                C201419hA c201419hAA01 = C210099zF.A00().A01(MessengerPapayaFederatedAnalyticsWorker.POPULATION_NAME);
                c201419hAA01.A01("error", "null_engine_abort");
                c201419hAA01.A01("site", "RtcLauncherImpl");
                c201419hAA01.A01("oncall", "rp_msgr_calling_android");
                c201419hAA01.A00();
                c174218Bn.A0A(str);
            }
        }
    }

    @Override // p000X.InterfaceC22176Ah4
    public void C31(Throwable th) {
        RtcCallStartParams rtcCallStartParams = this.A01;
        if (rtcCallStartParams != null) {
            C191158zE c191158zEA01 = AnonymousClass463.A01(this.A00);
            String str = rtcCallStartParams.A0E;
            C24750yX.A0C(str);
            c191158zEA01.A04(str, 12);
        }
        C186958qt c186958qt = (C186958qt) C273418w.A0D(this.A00.A02);
        C8BM c8bm = (C8BM) C273418w.A0D(c186958qt.A05);
        synchronized (c8bm) {
            c8bm.A00 = null;
        }
        if (C273418w.A0C(c186958qt.A07).isMarkerOn(16252929)) {
            C273418w.A0C(c186958qt.A07).markerAnnotate(16252929, "fail_reason", "engine_init");
            C186958qt.A05(c186958qt, 16252929, (short) 87);
        }
    }

    @Override // p000X.InterfaceC22176Ah4
    public void C32(Integer num) {
        C186958qt c186958qt = (C186958qt) this.A00.A02.A00.get();
        C273418w.A0C(c186958qt.A07).markerPoint(16252929, "engine_init_start");
        C8BM c8bm = (C8BM) c186958qt.A05.A00.get();
        synchronized (c8bm) {
            if (num == C0RG.A00) {
                c8bm.A00 = C8BM.A00();
            }
        }
        c186958qt.A0I = false;
    }
}
