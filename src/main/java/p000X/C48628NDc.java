package p000X;

import com.facebook.quicklog.QuickPerformanceLogger;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* renamed from: X.NDc */
/* loaded from: classes9.dex */
public final class C48628NDc {
    public JSONObject A00;
    public final C0M4 A02 = AbstractC44811L6q.A0D();
    public final C0M4 A03 = C271918d.A00(131787);
    public final C0M4 A04 = AbstractC36436HSr.A0X();
    public final C0M4 A01 = C271918d.A00(132778);
    public final AtomicReference A05 = new AtomicReference();

    public static void A00(C48628NDc c48628NDc, Throwable th) {
        C0M4 c0m4 = c48628NDc.A04;
        C18N.A0V(c0m4).markerPoint(48889857, "cloaking_error_text");
        QuickPerformanceLogger quickPerformanceLoggerA0V = C18N.A0V(c0m4);
        StackTraceElement[] stackTrace = th.getStackTrace();
        StringBuilder sbA0k = AnonymousClass001.A0k();
        AnonymousClass001.A1H(sbA0k, th);
        sbA0k.append("\n");
        for (StackTraceElement stackTraceElement : stackTrace) {
            AnonymousClass001.A1H(sbA0k, stackTraceElement);
            sbA0k.append("\n");
        }
        quickPerformanceLoggerA0V.markerAnnotate(48889857, "cloaking_error_text_annotation", sbA0k.toString());
    }
}
