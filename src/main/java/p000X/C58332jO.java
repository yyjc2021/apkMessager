package p000X;

import android.text.TextUtils;
import android.util.Log;
import com.facebook.endtoend.EndToEnd;
import com.facebook.quicklog.EventBuilder;
import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import java.util.HashMap;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* renamed from: X.2jO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C58332jO implements InterfaceC09250Jq {
    public static final Random A04 = new Random();
    public InterfaceC12750aj A00;
    public final EventBuilder A01;
    public final int A02;
    public final boolean A03;

    public C58332jO(LightweightQuickPerformanceLogger lightweightQuickPerformanceLogger, String str, int i, int i2, boolean z, boolean z2) {
        EventBuilder eventBuilderMarkEventBuilder = lightweightQuickPerformanceLogger.markEventBuilder(i, A04.nextInt(), str);
        this.A01 = eventBuilderMarkEventBuilder;
        this.A03 = z;
        this.A02 = i2;
        if (eventBuilderMarkEventBuilder.isSampled()) {
            if (!z && !z2 && !EndToEnd.isRunningEndToEndTest()) {
                this.A01.annotate("UI_UE_KEY_CALLSITE_STACKTRACE", C0EL.A00(C0EL.A01(new Throwable()), i2));
            }
            this.A01.annotate("UI_UE_KEY_END_POINT", C19510oB.A01());
            this.A01.annotate("UI_UE_KEY_CATEGORY", str);
            this.A01.setActionId((short) 11289);
            HashMap mapA03 = AbstractC19550oF.A03();
            String str2 = EndToEnd.A04() ? "mobilelab" : (String) mapA03.get("fb.report_source");
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            EventBuilder eventBuilder = this.A01;
            eventBuilder.annotate(AnonymousClass000.A00(261), str2);
            String strA02 = AbstractC19550oF.A02(mapA03);
            if (strA02 != null) {
                eventBuilder.annotate("report_source_ref", strA02);
            } else {
                this.A00 = new C62752sj(14);
            }
        }
    }

    @Override // p000X.InterfaceC09250Jq
    public void A8Z(String str, double d) {
        this.A01.annotate(str, d);
    }

    @Override // p000X.InterfaceC09250Jq
    public void A8a(String str, int i) {
        this.A01.annotate(str, i);
    }

    @Override // p000X.InterfaceC09250Jq
    public void A8b(String str, long j) {
        this.A01.annotate(str, j);
    }

    @Override // p000X.InterfaceC09250Jq
    public void A8c(String str, String str2) {
        this.A01.annotate(str, str2);
    }

    @Override // p000X.InterfaceC09250Jq
    public void A8d(String str, boolean z) {
        this.A01.annotate(str, z);
    }

    @Override // p000X.InterfaceC09250Jq
    public void A8e(String str, String[] strArr) {
        this.A01.annotate(str, strArr);
    }

    @Override // p000X.InterfaceC09250Jq
    public void CxF(Throwable th) {
        EventBuilder eventBuilder = this.A01;
        if (!eventBuilder.isSampled() || this.A03 || EndToEnd.isRunningEndToEndTest()) {
            return;
        }
        eventBuilder.annotate("UI_UE_KEY_CAUSE_STACKTRACE", C0EL.A00(Log.getStackTraceString(th), this.A02));
    }

    @Override // p000X.InterfaceC09250Jq
    public boolean isSampled() {
        return this.A01.isSampled();
    }

    @Override // p000X.InterfaceC09250Jq
    public void report() {
        if (this.A00 == null) {
            this.A01.report();
            return;
        }
        Executor executorNewFixedThreadPool = C3A5.A00;
        if (executorNewFixedThreadPool == null) {
            executorNewFixedThreadPool = Executors.newFixedThreadPool(3);
            C3A5.A00 = executorNewFixedThreadPool;
        }
        executorNewFixedThreadPool.execute(new Runnable() { // from class: X.3XF
            public static final String __redex_internal_original_name = "UnexpectedEventBuilderImpl$$ExternalSyntheticLambda1";

            @Override // java.lang.Runnable
            public final void run() {
                C58332jO c58332jO = this.A00;
                InterfaceC12750aj interfaceC12750aj = c58332jO.A00;
                if (interfaceC12750aj == null) {
                    throw AnonymousClass001.A0P("mReportSourceRefProvider is null");
                }
                EventBuilder eventBuilder = c58332jO.A01;
                eventBuilder.annotate("report_source_ref", (String) interfaceC12750aj.get());
                eventBuilder.report();
            }
        });
    }
}
