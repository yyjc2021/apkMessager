package p000X;

import android.os.SystemClock;
import com.facebook.profilo.ipc.TraceContext;
import dalvik.annotation.optimization.NeverInline;
import java.util.Map;

/* renamed from: X.0zf */
/* loaded from: classes.dex */
public final class C0zf {
    public static C01a A00;
    public static final Map A01 = AnonymousClass001.A0w();

    @NeverInline
    public static synchronized C01a A00() {
        C01a c01a;
        c01a = A00;
        if (c01a == null) {
            c01a = new C0JP() { // from class: X.0zd
                @Override // p000X.C0JP, p000X.C01a
                public void onTraceAbort(TraceContext traceContext) {
                    SystemClock.uptimeMillis();
                    Map map = C0zf.A01;
                    synchronized (map) {
                        map.get(traceContext.A0D);
                    }
                }

                @Override // p000X.C0JP, p000X.C01a
                public void onTraceStart(TraceContext traceContext) {
                    SystemClock.uptimeMillis();
                    Map map = C0zf.A01;
                    synchronized (map) {
                        map.put(traceContext.A0D, new C25030ze());
                    }
                }

                @Override // p000X.C0JP, p000X.C01a
                public void onTraceStop(TraceContext traceContext) {
                    SystemClock.uptimeMillis();
                    Map map = C0zf.A01;
                    synchronized (map) {
                        map.get(traceContext.A0D);
                    }
                }
            };
            A00 = c01a;
        }
        return c01a;
    }
}
