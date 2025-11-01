package p000X;

import com.facebook.profilo.core.ProvidersRegistry;
import com.facebook.profilo.core.TriggerRegistry;
import com.facebook.profilo.ipc.TraceConfigExtras;

/* renamed from: X.006 */
/* loaded from: classes.dex */
public final class AnonymousClass006 extends C0KV {
    public static final int A00 = TriggerRegistry.A00.A02("manual");
    public static final AnonymousClass006 A01 = new AnonymousClass006();

    public static AnonymousClass006 A00() {
        return A01;
    }

    @Override // p000X.C0KV
    public boolean A04() {
        return false;
    }

    @Override // p000X.C0KV
    public boolean A05(Object obj, Object obj2, long j, long j2) {
        return obj == obj2 && j == j2;
    }

    @Override // p000X.C0KV
    public int A02() {
        C24790yb c24790yb = C0OP.A00().A00;
        if (c24790yb == null) {
            return 0;
        }
        return ProvidersRegistry.A00.A00(c24790yb.A01);
    }

    @Override // p000X.C0KV
    public TraceConfigExtras A03() {
        C24790yb c24790yb = C0OP.A00().A00;
        return c24790yb == null ? new TraceConfigExtras(null, null, null, null, null) : c24790yb.A00;
    }
}
