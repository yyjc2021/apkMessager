package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public final class NDm {
    public final C0M4 A02 = AbstractC44811L6q.A0D();
    public final C0M4 A03 = C271918d.A00(131787);
    public final C0M4 A04 = AbstractC36436HSr.A0X();
    public final C0M4 A01 = C271918d.A00(132778);
    public final AtomicReference A05 = new AtomicReference();
    public final C0M4 A00 = C271818c.A00(132777);
    public final JSONObject A06 = AnonymousClass001.A15();

    public static void A00(NDm nDm, Throwable th) {
        C0M4 c0m4 = nDm.A04;
        C18N.A0V(c0m4).markerPoint(48889857, "phishing_error_text");
        QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c0m4);
        StackTraceElement[] stackTrace = th.getStackTrace();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AnonymousClass001.A1H(sbA0k, th);
        sbA0k.append("\n");
        for (StackTraceElement stackTraceElement : stackTrace) {
            AnonymousClass001.A1H(sbA0k, stackTraceElement);
            sbA0k.append("\n");
        }
        quickPerformanceLoggerA0V.markerAnnotate(48889857, "phishing_error_text_annotation", sbA0k.toString());
    }
}
