package p000X;

import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.core.TraceEvents;
import com.facebook.profilo.ipc.TraceContext;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.014, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass014 extends AbstractC24870yj {
    public static final int A02 = ProvidersRegistry.A00.A02("looper_messages");
    public int A00;
    public final C0K4 A01;

    public AnonymousClass014() {
        super(null, null);
        this.A00 = 100;
        this.A01 = AnonymousClass016.A00(C0RG.A0C, new AnonymousClass015(this));
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return A02;
    }

    @Override // p000X.AbstractC24870yj
    public int getTracingProviders() {
        int i = A02;
        if (TraceEvents.isEnabled(i)) {
            return i;
        }
        return 0;
    }

    public static final void A00(AnonymousClass014 anonymousClass014, String str, String str2, int i) {
        anonymousClass014.getLogger().writeBytesEntry(0, 57, anonymousClass014.getLogger().writeBytesEntry(0, 56, i, str), str2);
    }

    @Override // p000X.AbstractC24870yj
    public void disable() {
        C0DX.A09(1858494950, C0DX.A03(19858689));
    }

    @Override // p000X.AbstractC24870yj
    public void enable() {
        C0DX.A09(593456889, C0DX.A03(-2004806000));
    }

    @Override // p000X.AbstractC24870yj
    public void onTraceEnded(TraceContext traceContext, C0MU c0mu) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int iA03 = C0DX.A03(1359893250);
        try {
            Method method = (Method) C0zQ.A03.getValue();
            if (method != null) {
                method.invoke(C0zQ.A01.getValue(), null);
            }
        } catch (Exception unused) {
        }
        C0DX.A09(118425991, iA03);
    }

    @Override // p000X.AbstractC24870yj
    public void onTraceStarted(TraceContext traceContext, C0MU c0mu) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int iA03 = C0DX.A03(-411942607);
        C24750yX.A0G(traceContext, 0);
        this.A00 = traceContext.A08.A00("provider.looper_messages.min_duration_ms", 100);
        C0K4 c0k4 = C0zQ.A00;
        Object value = this.A01.getValue();
        C24750yX.A0G(value, 0);
        try {
            Method method = (Method) C0zQ.A02.getValue();
            if (method != null) {
                method.invoke(C0zQ.A01.getValue(), value);
            }
        } catch (Exception unused) {
        }
        C0DX.A09(-1860136271, iA03);
    }
}
