package p000X;

import android.content.res.Configuration;
import android.util.DisplayMetrics;

/* renamed from: X.KWx */
/* loaded from: classes8.dex */
public final class RunnableC43075KWx implements Runnable {
    public static final String __redex_internal_original_name = "StringOverrideResourceWrapper$updateConfiguration$1";
    public final /* synthetic */ Configuration A00;
    public final /* synthetic */ DisplayMetrics A01;
    public final /* synthetic */ C37034HhT A02;

    public RunnableC43075KWx(Configuration configuration, DisplayMetrics displayMetrics, C37034HhT c37034HhT) {
        this.A02 = c37034HhT;
        this.A00 = configuration;
        this.A01 = displayMetrics;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C37034HhT c37034HhT = this.A02;
            if (c37034HhT.A03) {
                return;
            }
            c37034HhT.A00.updateConfiguration(this.A00, this.A01);
            c37034HhT.A03 = true;
        } catch (Throwable unused) {
        }
    }
}
