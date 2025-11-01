package p000X;

import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.ipc.TraceContext;
import com.facebook.profilo.logger.MultiBufferLogger;
import com.facebook.profilo.provider.atrace.Atrace;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* renamed from: X.010, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass010 extends AbstractC24870yj {
    public static final int A00 = ProvidersRegistry.A00.A02("atrace");

    public AnonymousClass010() {
        super("profilo_atrace", new Runnable() { // from class: X.011
            public static final String __redex_internal_original_name = "SystraceProvider$$ExternalSyntheticLambda0";

            @Override // java.lang.Runnable
            public final void run() {
                int i = AnonymousClass010.A00;
                C20050pB.loadLibrary("profilo_atrace");
            }
        });
    }

    @Override // p000X.AbstractC24870yj
    public int getSupportedProviders() {
        return A00;
    }

    @Override // p000X.AbstractC24870yj
    public void disable() throws IllegalAccessException, IllegalArgumentException {
        Method method;
        int iA03 = C0DX.A03(1420678510);
        getLogger();
        TraceContext traceContext = this.mEnablingContext;
        boolean z = false;
        if (traceContext != null && traceContext.A08.A02("provider.atrace.use_syscall_for_safe_write", false)) {
            z = true;
        }
        synchronized (Atrace.class) {
            if (Atrace.sHasHook) {
                Atrace.restoreSystraceNative(z);
                Field field = C0H0.A00;
                if (field != null && (method = C0H0.A01) != null) {
                    try {
                        field.set(null, method.invoke(null, null));
                    } catch (IllegalAccessException | InvocationTargetException unused) {
                    }
                }
            }
        }
        C0DX.A09(-1450636393, iA03);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029 A[PHI: r8
      0x0029: PHI (r8v5 boolean) = (r8v0 boolean), (r8v6 boolean) binds: [B:7:0x001c, B:9:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002c A[PHI: r7 r8
      0x002c: PHI (r7v0 boolean) = (r7v4 boolean), (r7v5 boolean) binds: [B:11:0x002a, B:9:0x0027] A[DONT_GENERATE, DONT_INLINE]
      0x002c: PHI (r8v1 boolean) = (r8v5 boolean), (r8v6 boolean) binds: [B:11:0x002a, B:9:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0037 A[PHI: r7 r8
      0x0037: PHI (r7v3 boolean) = (r7v0 boolean), (r7v4 boolean) binds: [B:13:0x0035, B:11:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x0037: PHI (r8v4 boolean) = (r8v1 boolean), (r8v5 boolean) binds: [B:13:0x0035, B:11:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0040 A[PHI: r6 r7 r8
      0x0040: PHI (r6v1 boolean) = (r6v0 boolean), (r6v3 boolean) binds: [B:13:0x0035, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r7v1 boolean) = (r7v0 boolean), (r7v3 boolean) binds: [B:13:0x0035, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]
      0x0040: PHI (r8v2 boolean) = (r8v1 boolean), (r8v4 boolean) binds: [B:13:0x0035, B:15:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e A[PHI: r8
      0x001e: PHI (r8v6 boolean) = (r8v0 boolean), (r8v7 boolean) binds: [B:7:0x001c, B:5:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // p000X.AbstractC24870yj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void enable() throws IllegalAccessException, IllegalArgumentException {
        boolean z;
        boolean z2;
        boolean z3;
        int iA00;
        int iA002;
        boolean zInstallSystraceHook;
        Method method;
        int iA03 = C0DX.A03(2059097745);
        TraceContext traceContext = this.mEnablingContext;
        MultiBufferLogger logger = getLogger();
        if (traceContext != null) {
            z = true;
            if (!traceContext.A08.A02("provider.atrace.use_syscall_for_safe_write", false)) {
                z = false;
                if (traceContext != null) {
                    z2 = true;
                    if (!traceContext.A08.A02("provider.atrace.set_match_id", false)) {
                        z2 = false;
                        if (traceContext != null) {
                            z3 = true;
                            if (!traceContext.A08.A02("provider.atrace.tag_unsymbolicated_class_names", false)) {
                                z3 = false;
                                if (traceContext == null) {
                                    iA00 = 0;
                                    iA002 = 0;
                                } else {
                                    iA00 = traceContext.A08.A00("provider.atrace.long_events_monitor_threshold_ms", 0);
                                    iA002 = traceContext.A08.A00("provider.atrace.threads_to_monitor_for_long_events", 0);
                                }
                            }
                        }
                    }
                }
            }
        }
        synchronized (Atrace.class) {
            zInstallSystraceHook = Atrace.sHasHook;
            if (!zInstallSystraceHook && !Atrace.sHookFailed) {
                zInstallSystraceHook = Atrace.installSystraceHook(logger, A00, z, z2, z3);
                Atrace.sHasHook = zInstallSystraceHook;
                Atrace.sHookFailed = !zInstallSystraceHook;
            }
        }
        if (zInstallSystraceHook) {
            Atrace.enableSystraceNative(z, iA00, iA002);
            Field field = C0H0.A00;
            if (field != null && (method = C0H0.A01) != null) {
                try {
                    field.set(null, method.invoke(null, null));
                } catch (IllegalAccessException | InvocationTargetException unused) {
                }
            }
        }
        C0DX.A09(-252517447, iA03);
    }

    @Override // p000X.AbstractC24870yj
    public int getTracingProviders() {
        if (Atrace.isEnabled()) {
            return A00;
        }
        return 0;
    }
}
