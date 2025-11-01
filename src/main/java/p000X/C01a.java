package p000X;

import com.facebook.profilo.ipc.TraceContext;
import java.io.File;

/* renamed from: X.01a */
/* loaded from: classes.dex */
public interface C01a extends C0NV, C0Kt {
    boolean ADp(TraceContext traceContext, File file);

    void Bx6();

    void CHC();

    void CN5(TraceContext traceContext);

    void CN6(TraceContext traceContext, int i);

    void Can(int i, int i2, int i3, int i4);

    void Cao(TraceContext traceContext);

    void onTraceAbort(TraceContext traceContext);

    void onTraceStart(TraceContext traceContext);

    void onTraceStop(TraceContext traceContext);
}
