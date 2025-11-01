package p000X;

import android.content.Intent;
import com.google.common.base.Optional;
import com.mapbox.mapboxsdk.BuildConfig;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes7.dex */
public final class GQX {
    public final AtomicInteger A05 = new AtomicInteger(0);
    public final C273418w A03 = AbstractC165607oQ.A0L();
    public final C273418w A02 = AbstractC165607oQ.A0P();
    public final C273418w A04 = C273518x.A00(98443);
    public final C273418w A00 = C273518x.A00(16795);
    public final C273418w A01 = C273518x.A00(131140);

    private final long A00() {
        long jA01 = C273418w.A01(this.A02);
        C0M4 c0m4 = this.A04.A00;
        long jA00 = AbstractC155977Tj.A00(jA01, ((C81033pY) c0m4.get()).A05, ((C81033pY) c0m4.get()).A04);
        return jA00 < 0 ? jA01 : jA00;
    }

    private final String A01() {
        String str = ((C81033pY) C273418w.A0D(this.A04)).A00;
        if (str != null) {
            return str;
        }
        Optional optionalA00 = ((C2TX) C273418w.A0D(this.A00)).A00();
        if (optionalA00.isPresent()) {
            return optionalA00.get().toString();
        }
        return null;
    }

    public final void A02(Intent intent) {
        intent.putExtra("perf_touch_up_mono_time_ms", A00());
        String strA01 = A01();
        if (strA01 != null) {
            intent.putExtra("perf_touch_up_endpoint", strA01);
        }
        C273418w.A0D(this.A01);
        intent.putExtra("fb_app_id", "256002347743983");
        intent.putExtra("fb_app_version", BuildConfig.VERSION_NAME);
    }

    public final void A03(Intent intent, short s) {
        long longExtra = intent.getLongExtra("perf_touch_up_mono_time_ms", -1L);
        String stringExtra = intent.getStringExtra("perf_touch_up_endpoint");
        if (longExtra < 0) {
            longExtra = A00();
        }
        if (stringExtra == null) {
            stringExtra = A01();
        }
        int iIncrementAndGet = this.A05.incrementAndGet();
        C0M4 c0m4 = this.A03.A00;
        C18N.A0W(c0m4).markerStart(16252975, iIncrementAndGet, longExtra, TimeUnit.MILLISECONDS);
        if (stringExtra != null) {
            C18N.A0W(c0m4).markerAnnotate(16252975, iIncrementAndGet, "touch_up_endpoint", stringExtra);
        }
        C18N.A0W(c0m4).markerAnnotate(16252975, iIncrementAndGet, "destination", "messenger");
        C18N.A0W(c0m4).markerEnd(16252975, iIncrementAndGet, s);
    }
}
