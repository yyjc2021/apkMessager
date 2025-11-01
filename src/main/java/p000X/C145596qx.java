package p000X;

import android.app.Activity;
import android.content.Context;
import android.view.Display;
import android.view.WindowManager;
import com.facebook.auth.usersession.FbUserSession;
import com.facebook.cameracore.ardelivery.xplat.models.XplatRemoteAsset;
import com.facebook.common.monitorcontention.MainThreadMonitorContentionReporter;
import com.facebook.inject.FbInjector;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.quicklog.MarkerEditor;
import com.facebook.traffic.knob.InbandTelemetryBweEstimate;
import dalvik.annotation.optimization.NeverInline;
import java.util.Locale;
import java.util.Set;

/* renamed from: X.6qx */
/* loaded from: classes4.dex */
public final class C145596qx {
    public final C0M4 A00;
    public final C0M4 A01;

    public C145596qx(int i) {
        this.A01 = new C271818c(131128);
        this.A00 = new C271818c(16795);
    }

    public InterfaceC164137le A00(final Context context, final String str, final int i, final boolean z) {
        InterfaceC90234Iy interfaceC90234Iy = (InterfaceC90234Iy) AbstractC272018e.A07(context, 65552);
        FbUserSession fbUserSession = C19p.A07;
        C1BN.A06(interfaceC90234Iy);
        final LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger = (LightweightQuickPerformanceLogger) this.A01.get();
        final C2TX c2tx = (C2TX) this.A00.get();
        InterfaceC164147lf interfaceC164147lf = new InterfaceC164147lf(context, c2tx, lightweightQuickPerformanceLogger, str, i, z) { // from class: X.6qz
            public int A00;
            public long A01;
            public long A02;
            public long A03;
            public long A04;
            public long A05;
            public long A06;
            public long A07;
            public long A08;
            public long A09;
            public long A0A;
            public long A0B;
            public LightweightQuickPerformanceLogger A0C;
            public String A0D;
            public Set A0E;
            public boolean A0F;
            public boolean A0G;
            public double[] A0H;
            public String A0I;
            public boolean A0J;
            public final int A0K;
            public final C0M4 A0L;
            public final C2TX A0M;
            public final C0M4 A0N;
            public final boolean A0O;

            {
                Number number;
                WindowManager windowManager;
                Display defaultDisplay;
                C24750yX.A0G(lightweightQuickPerformanceLogger, 1);
                C24750yX.A0G(str, 4);
                this.A0C = lightweightQuickPerformanceLogger;
                this.A00 = i;
                this.A0D = str;
                Object systemService = context != null ? context.getSystemService("window") : null;
                if ((systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null && defaultDisplay.getSupportedRefreshRates() != null) {
                    float[] supportedRefreshRates = defaultDisplay.getSupportedRefreshRates();
                    C24750yX.A0C(supportedRefreshRates);
                    int length = supportedRefreshRates.length;
                    double[] dArr = new double[length];
                    for (int i2 = 0; i2 < length; i2++) {
                        dArr[i2] = supportedRefreshRates[i2];
                    }
                    this.A0H = dArr;
                }
                this.A0E = null;
                this.A0L = new C271818c(148444);
                this.A0G = false;
                this.A08 = 0L;
                this.A07 = 0L;
                this.A05 = 0L;
                this.A06 = 0L;
                this.A01 = 0L;
                this.A02 = 0L;
                this.A0B = 0L;
                this.A0A = 0L;
                this.A03 = 0L;
                this.A09 = 0L;
                this.A0F = false;
                this.A04 = 0L;
                this.A0N = new C271818c(69449);
                this.A0J = false;
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
                FbUserSession fbUserSession2 = C19p.A07;
                C1BN.A06(interfaceC90234Iy2);
                String strBGD = ((MobileConfigUnsafeContext) C1CO.A08()).BGD(36875274943529480L);
                int iIntValue = 0;
                if (strBGD != null && !strBGD.isEmpty()) {
                    C0SJ c0sj = new C0SJ(0);
                    for (String str2 : strBGD.split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1)) {
                        String[] strArrSplit = str2.split(":");
                        if (strArrSplit.length == 2) {
                            try {
                                c0sj.put(strArrSplit[0], Integer.valueOf(AbstractC93734aB.A01(1, strArrSplit)));
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                    if (c0sj.containsKey(str) && (number = (Number) c0sj.get(str)) != null) {
                        iIntValue = number.intValue();
                    }
                }
                this.A0K = iIntValue;
                this.A0M = c2tx;
                this.A0O = z;
                C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552));
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                this.A0G = mobileConfigUnsafeContext.Ac4(36323053818695486L);
                boolean zAc4 = mobileConfigUnsafeContext.Ac4(36323053819613004L);
                this.A0F = zAc4;
                if (zAc4) {
                    this.A04 = mobileConfigUnsafeContext.AxI(36604528796376297L);
                }
            }

            @NeverInline
            public static QL4 A00(C145616qz c145616qz) {
                return (QL4) c145616qz.A0L.get();
            }

            private String A01() {
                C2TX c2tx2 = this.A0M;
                return c2tx2.A00().isPresent() ? c2tx2.A00().get().toString() : XplatRemoteAsset.UNKNOWN;
            }

            private void A02(int i2, String str2) {
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = this.A0C;
                int i3 = this.A0K;
                lightweightQuickPerformanceLogger2.markerAnnotate(i2, i3, "navigation_module", this.A0M.A02());
                lightweightQuickPerformanceLogger2.markerAnnotate(i2, i3, "navigation_endpoint", str2);
                lightweightQuickPerformanceLogger2.markerEnd(i2, i3, (short) 2);
            }

            private void A03(String str2, int i2) {
                if (i2 == 16001407) {
                    LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger2 = this.A0C;
                    int i3 = this.A0K;
                    String lowerCase = str2.replace(':', '_').replace('/', '_').toLowerCase(Locale.ROOT);
                    if (lowerCase.length() > 80) {
                        lowerCase = AnonymousClass001.A0d(lowerCase, 80);
                    }
                    lightweightQuickPerformanceLogger2.markerLinkPivot(i2, i3, lowerCase);
                }
                LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger3 = this.A0C;
                int i4 = this.A0K;
                String str3 = this.A0D;
                lightweightQuickPerformanceLogger3.markerStart(i2, i4, "module", str3);
                lightweightQuickPerformanceLogger3.markerAnnotate(i2, i4, "endpoint", str2);
                lightweightQuickPerformanceLogger3.markerAnnotate(i2, i4, "endpoint_module", AbstractC10760Rg.A0k(str2, ":", str3));
                if (this.A0O) {
                    lightweightQuickPerformanceLogger3.markerAnnotate(i2, i4, "horizontal_scroll", true);
                }
            }

            private boolean A04(String str2) {
                if (!((MobileConfigUnsafeContext) C1CO.A08()).Ac4(36323053818367805L)) {
                    return false;
                }
                Set setA0y = this.A0E;
                if (setA0y == null) {
                    setA0y = AnonymousClass001.A0y(((MobileConfigUnsafeContext) C1CO.A08()).BGD(36886003771836057L).split(InbandTelemetryBweEstimate.COMPACT_DEBUG_STR_DELIMITER_LEVEL_1));
                    this.A0E = setA0y;
                }
                return setA0y.contains(str2);
            }

            private final void A05(HVX hvx, int i2) {
                MarkerEditor markerEditorWithMarker = this.A0C.withMarker(i2);
                markerEditorWithMarker.annotate("1_frame_drop", hvx.A02);
                markerEditorWithMarker.annotate("2_frame_drop", hvx.A01);
                markerEditorWithMarker.annotate("4_frame_drop", hvx.A00);
                markerEditorWithMarker.annotate("total_time_spent", hvx.A03);
                markerEditorWithMarker.annotate("tracker_version", hvx.A04);
                double[] dArr = this.A0H;
                if (dArr != null) {
                    markerEditorWithMarker.annotate("supported_refresh_rates", dArr);
                }
                if (hvx instanceof C127545zg) {
                    C127545zg c127545zg = (C127545zg) hvx;
                    markerEditorWithMarker.annotate("total_stall_time", c127545zg.A07);
                    markerEditorWithMarker.annotate("drop_count", c127545zg.A03);
                    if (c127545zg.A0A) {
                        markerEditorWithMarker.annotate("scroll_distance", c127545zg.A02);
                    }
                    if (c127545zg.A09) {
                        markerEditorWithMarker.annotate("gpu_time", c127545zg.A05);
                        markerEditorWithMarker.annotate("long_gpu_time", c127545zg.A06);
                    }
                    if (c127545zg.A08) {
                        markerEditorWithMarker.annotate("exp_frame_data", true);
                        markerEditorWithMarker.annotate("exp_total_stall_time", c127545zg.A04);
                        markerEditorWithMarker.annotate("exp_1_frame_drop", c127545zg.A01);
                        markerEditorWithMarker.annotate("exp_4_frame_drop", c127545zg.A00);
                    }
                }
                String str2 = this.A0I;
                if (str2 == null) {
                    str2 = AbstractC56282fG.A00;
                    this.A0I = str2;
                }
                markerEditorWithMarker.annotate("surface_session_id", str2);
                String strA02 = AbstractC12590aM.A02("debug.automation.runner_id");
                if (strA02.length() > 0) {
                    markerEditorWithMarker.annotate("automation_runner_id", strA02);
                }
                markerEditorWithMarker.markerEditingCompleted();
            }

            @Override // p000X.InterfaceC164147lf
            public void C0j() {
                String strA01 = A01();
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
                FbUserSession fbUserSession2 = C19p.A07;
                C1BN.A06(interfaceC90234Iy2);
                if (this.A0G) {
                    if (this.A08 != -1) {
                        this.A0C.markerAnnotate(this.A00, this.A0K, "op_render_tree_mounted_time_ns", A00(this).A08 - this.A08);
                    }
                    if (this.A07 != -1) {
                        this.A0C.markerAnnotate(this.A00, this.A0K, "op_render_tree_mounted_num_mountable_outputs", A00(this).A07 - this.A07);
                    }
                    if (this.A05 != -1) {
                        this.A0C.markerAnnotate(this.A00, this.A0K, "op_mount_item_mount_count", A00(this).A04 - this.A05);
                    }
                    if (this.A06 != -1) {
                        this.A0C.markerAnnotate(this.A00, this.A0K, "op_mount_item_mount_time_ns", A00(this).A05 - this.A06);
                    }
                    if (this.A01 != -1) {
                        this.A0C.markerAnnotate(this.A00, this.A0K, "op_component_host_mount_count", A00(this).A01 - this.A01);
                    }
                    if (this.A02 != -1) {
                        this.A0C.markerAnnotate(this.A00, this.A0K, "op_component_host_mount_time_ns", A00(this).A02 - this.A02);
                    }
                    if (this.A0B != -1) {
                        this.A0C.markerAnnotate(this.A00, this.A0K, "op_ui_thread_component_tree_resolve_time_ns", A00(this).A0D - this.A0B);
                    }
                    if (this.A0A != -1) {
                        this.A0C.markerAnnotate(this.A00, this.A0K, "op_ui_thread_component_tree_layout_time_ns", A00(this).A0B - this.A0A);
                    }
                    if (this.A03 != -1) {
                        this.A0C.markerAnnotate(this.A00, this.A0K, "op_incremental_mount_num_items_mounted", A00(this).A03 - this.A03);
                    }
                    if (this.A09 != -1) {
                        this.A0C.markerAnnotate(this.A00, this.A0K, "op_state_update_enqueued_count", A00(this).A09 - this.A09);
                    }
                    QL4 ql4A00 = A00(this);
                    AnonymousClass493 anonymousClass493 = ql4A00.A0E;
                    if (anonymousClass493 != null) {
                        int i2 = ql4A00.A00 - 1;
                        ql4A00.A00 = i2;
                        if (i2 == 0) {
                            ql4A00.A0F.removeCallbacksAndMessages(null);
                            C24750yX.A0G(anonymousClass493, 0);
                            C1H9.A00.remove(anonymousClass493);
                        }
                    }
                }
                if (this.A0F) {
                    this.A0C.markerAnnotate(this.A00, this.A0K, "lock_time", MainThreadMonitorContentionReporter.stop() / 1000000.0d);
                }
                A02(this.A00, strA01);
                if (A04(strA01)) {
                    A02(16001407, strA01);
                }
                if (!AbstractC1721181q.A03) {
                    Context contextA00 = FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02;
                    C24750yX.A0C(contextA00);
                    C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(contextA00, 65552));
                    MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A03();
                    mobileConfigUnsafeContext.Ac4(72341809205550823L);
                    mobileConfigUnsafeContext.AxI(72623284182451544L);
                    mobileConfigUnsafeContext.AxI(72623284182517081L);
                    AbstractC1721181q.A04 = mobileConfigUnsafeContext.Ac4(72341809205616360L);
                    AbstractC1721181q.A01 = (int) mobileConfigUnsafeContext.AxI(72623284182386007L);
                    AbstractC1721181q.A00 = (int) mobileConfigUnsafeContext.AxI(72623284182582618L);
                    AbstractC1721181q.A03 = true;
                }
                if (AbstractC1721181q.A04) {
                    ((C4C8) AbstractC272018e.A05(16425)).Chn(new AR8(AbstractC1721181q.A00, AbstractC1721181q.A01));
                }
                if (this.A0J) {
                    final C207579tA c207579tA = (C207579tA) this.A0N.get();
                    if (c207579tA.A03.decrementAndGet() == 0 && c207579tA.A02.get() != 0) {
                        c207579tA.A01.execute(new Runnable() { // from class: X.APD
                            public static final String __redex_internal_original_name = "ScrollIdleExecutor$$ExternalSyntheticLambda1";

                            @Override // java.lang.Runnable
                            public final void run() {
                                C207579tA c207579tA2 = c207579tA;
                                int i3 = 0;
                                while (true) {
                                    Runnable runnable = (Runnable) c207579tA2.A00.poll();
                                    if (runnable == null) {
                                        c207579tA2.A02.addAndGet(-i3);
                                        return;
                                    } else {
                                        runnable.run();
                                        i3++;
                                    }
                                }
                            }
                        });
                    }
                    this.A0J = false;
                }
            }

            @Override // p000X.InterfaceC164147lf
            public void C2n() {
                if (!this.A0J) {
                    ((C207579tA) this.A0N.get()).A03.incrementAndGet();
                    this.A0J = true;
                }
                String strA01 = A01();
                AbstractC93764aE.A0i();
                A03(strA01, this.A00);
                if (A04(strA01)) {
                    A03(strA01, 16001407);
                }
                if (this.A0G) {
                    C0M4 c0m4 = this.A0L;
                    QL4 ql4 = (QL4) c0m4.get();
                    AnonymousClass493 anonymousClass493 = ql4.A0E;
                    if (anonymousClass493 != null) {
                        if (ql4.A00 == 0) {
                            C1H9.A03(anonymousClass493);
                        }
                        ql4.A00++;
                    }
                    this.A08 = ((QL4) c0m4.get()).A08;
                    this.A07 = ((QL4) c0m4.get()).A07;
                    this.A05 = ((QL4) c0m4.get()).A04;
                    this.A06 = ((QL4) c0m4.get()).A05;
                    this.A01 = ((QL4) c0m4.get()).A01;
                    this.A02 = ((QL4) c0m4.get()).A02;
                    this.A0B = ((QL4) c0m4.get()).A0D;
                    this.A0A = ((QL4) c0m4.get()).A0B;
                    this.A03 = ((QL4) c0m4.get()).A03;
                    this.A09 = ((QL4) c0m4.get()).A09;
                }
                if (this.A0F) {
                    MainThreadMonitorContentionReporter.stop();
                    MainThreadMonitorContentionReporter.start(this.A04);
                }
            }

            @Override // p000X.InterfaceC164147lf
            public void CPQ(HVX hvx) {
                A05(hvx, this.A00);
                InterfaceC90234Iy interfaceC90234Iy2 = (InterfaceC90234Iy) AbstractC272018e.A07(FbInjector.A02 == null ? FbInjector.A00() : FbInjector.A02, 65552);
                FbUserSession fbUserSession2 = C19p.A07;
                C1BN.A06(interfaceC90234Iy2);
                if (A04(A01())) {
                    A05(hvx, 16001407);
                }
            }
        };
        Activity activity = (Activity) AnonymousClass039.A00(context, Activity.class);
        C1BN.A06((InterfaceC90234Iy) AbstractC272018e.A07(context, 65552));
        InterfaceC90164Io interfaceC90164IoA08 = C1CO.A08();
        if (activity == null || activity.getWindow() == null) {
            C24750yX.A0G(context, 2);
            return new S23(context, interfaceC164147lf);
        }
        MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) interfaceC90164IoA08;
        C127495za c127495za = new C127495za(activity.getWindow(), interfaceC164147lf, mobileConfigUnsafeContext.Ac4(36311908379201620L), mobileConfigUnsafeContext.Ac4(36311908379267157L), mobileConfigUnsafeContext.Ac4(36311908379332694L));
        c127495za.A0D = (long) Math.max(1.6666666E7d, 1.0d);
        c127495za.A0B = (long) Math.max(6.6666664E7d, 1.0d);
        return c127495za;
    }

    public C145596qx() {
        this(0);
    }
}
