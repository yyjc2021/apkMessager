package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import java.io.File;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;
import redex.C$StoreFenceHelper;

/* renamed from: X.5PB */
/* loaded from: classes4.dex */
public final class C5PB extends AbstractC159207dG implements InterfaceC883849v {
    public final C273418w A00;

    public C5PB() {
        C32411Zu c32411Zu = (C32411Zu) AbstractC272018e.A05(67165);
        C1HD c1hd = (C1HD) AbstractC272018e.A05(131135);
        C18P.A1I(c32411Zu, c1hd);
        this.A02 = c32411Zu;
        this.A01 = c1hd;
        super.A00 = c32411Zu.A01("stale_removal");
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        this.A00 = C273518x.A00(131128);
    }

    @Override // p000X.InterfaceC883849v
    public /* bridge */ /* synthetic */ void CJJ(final C1S5 c1s5, C4KT c4kt, final File file) {
        final C1S7 c1s7 = (C1S7) c4kt;
        boolean zA0V = C24750yX.A0V(c1s5, c1s7);
        C24750yX.A0G(file, 2);
        try {
            ((LightweightQuickPerformanceLogger) C273418w.A0D(this.A00)).markerStart(38469637);
            if (((LightweightQuickPerformanceLogger) C273418w.A0D(this.A00)).isMarkerOn(38469637, zA0V)) {
                ((LightweightQuickPerformanceLogger) C273418w.A0D(this.A00)).markerAnnotate(38469637, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, c1s5.A03);
                ((LightweightQuickPerformanceLogger) C273418w.A0D(this.A00)).markerAnnotate(38469637, "plugin", "stale_removal");
            }
            this.A02.A03(C0RG.A00).execute(new Runnable() { // from class: X.3Zq
                public static final String __redex_internal_original_name = "DefaultStaleRemovalPluginController$onPathRequested$1";

                @Override // java.lang.Runnable
                public final void run() throws JSONException, IOException {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    File file2 = file;
                    file2.setLastModified(jCurrentTimeMillis);
                    AbstractC159207dG abstractC159207dG = this;
                    String str = c1s5.A03;
                    C1S7 c1s72 = c1s7;
                    C24750yX.A0G(str, 1);
                    C5PO c5po = new C5PO(c1s72, str);
                    c5po.A00 = jCurrentTimeMillis / 1000;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    try {
                        String strA00 = C1SX.A00(file2);
                        JSONObject jSONObjectDF8 = c5po.DF8();
                        jSONObjectDF8.put("usage_timestamp_s", c5po.A00);
                        abstractC159207dG.A00.A02(strA00, jSONObjectDF8);
                    } catch (JSONException unused) {
                    }
                }
            });
        } finally {
            ((LightweightQuickPerformanceLogger) C273418w.A0D(this.A00)).markerEnd(38469637, (short) 2);
        }
    }
}
