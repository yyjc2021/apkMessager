package p000X;

import com.facebook.quicklog.LightweightQuickPerformanceLogger;
import com.facebook.smartcapture.logging.DefaultSmartCaptureLogger;
import dalvik.annotation.optimization.NeverInline;
import java.io.File;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.4sC */
/* loaded from: classes4.dex */
public final class C103254sC extends AbstractC64312vj implements InterfaceC883849v {
    public final C273418w A00;

    @NeverInline
    public C103254sC() {
        super((C1HD) AbstractC272018e.A05(131135), (C32411Zu) AbstractC272018e.A05(67165));
        this.A00 = C273518x.A00(131128);
    }

    public static final LightweightQuickPerformanceLogger A00(C103254sC c103254sC) {
        return (LightweightQuickPerformanceLogger) c103254sC.A00.A00.get();
    }

    @Override // p000X.AbstractC64312vj
    public long A02(C63422tx c63422tx, String str) {
        boolean zA0V = C24750yX.A0V(str, c63422tx);
        String str2 = c63422tx.A01;
        C1S6 c1s6 = (C1S6) c63422tx.A00;
        try {
            A00(this).markerStart(38469643);
            long jA02 = super.A02(c63422tx, str);
            if (A00(this).isMarkerOn(38469643, zA0V)) {
                A00(this).markerAnnotate(38469643, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, String.valueOf(str2));
                A00(this).markerAnnotate(38469643, "maxSizeBytes", c1s6.A00);
                A00(this).markerAnnotate(38469643, "maxSizeOnLowSpaceBytes", c1s6.A01);
                A00(this).markerAnnotate(38469643, "isLowSpaceCondition", this.A02.A04());
                double d = jA02;
                A00(this).markerAnnotate(38469643, "evictedPathSize", (long) Math.abs(d));
                A00(this).markerAnnotate(38469643, "resultCode", (int) Math.signum(d));
            }
            A00(this).markerEnd(38469643, (short) 2);
            return jA02;
        } catch (Throwable th) {
            if (A00(this).isMarkerOn(38469643, zA0V)) {
                A00(this).markerAnnotate(38469643, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, String.valueOf(str2));
                A00(this).markerAnnotate(38469643, "maxSizeBytes", c1s6.A00);
                A00(this).markerAnnotate(38469643, "maxSizeOnLowSpaceBytes", c1s6.A01);
                A00(this).markerAnnotate(38469643, "isLowSpaceCondition", this.A02.A04());
                A00(this).markerAnnotate(38469643, "evictedPathSize", (long) Math.abs(0.0d));
                A00(this).markerAnnotate(38469643, "resultCode", (int) Math.signum(0.0d));
            }
            A00(this).markerEnd(38469643, (short) 2);
            throw th;
        }
    }

    @Override // p000X.InterfaceC883849v
    public /* bridge */ /* synthetic */ void CJJ(final C1S5 c1s5, C4KT c4kt, final File file) {
        final C1S6 c1s6 = (C1S6) c4kt;
        C24750yX.A0G(c1s5, 0);
        C24750yX.A0G(c1s6, 1);
        C24750yX.A0G(file, 2);
        try {
            A00(this).markerStart(38469637);
            if (A00(this).isMarkerOn(38469637, true)) {
                A00(this).markerAnnotate(38469637, DefaultSmartCaptureLogger.ANNOTATION_KEY_FEATURE, c1s5.A03);
                A00(this).markerAnnotate(38469637, "plugin", "max_size");
            }
            if (c1s6.A03) {
                String strA00 = C1SX.A00(file);
                C2O5 c2o5 = this.A01;
                JSONObject jSONObjectA01 = c2o5.A01(strA00);
                long jOptLong = jSONObjectA01.optLong("last_measured_size", -1L);
                C32411Zu c32411Zu = this.A02;
                if (jOptLong > (c32411Zu.A04() ? c1s6.A01 : c1s6.A00)) {
                    try {
                        jSONObjectA01.put("last_measured_size", -1L);
                        c2o5.A02(strA00, jSONObjectA01);
                    } catch (JSONException unused) {
                    }
                    c32411Zu.A05(file);
                    file.mkdirs();
                }
            }
            this.A02.A03(C0RG.A00).execute(new Runnable() { // from class: X.3Zp
                public static final String __redex_internal_original_name = "DefaultMaxSizePluginController$onPathRequested$1";

                @Override // java.lang.Runnable
                public final void run() throws JSONException, IOException {
                    this.A01(new C63422tx(c1s6, c1s5.A03), file, -1L);
                }
            });
        } finally {
            A00(this).markerEnd(38469637, (short) 2);
        }
    }
}
