package p000X;

import com.facebook.profilo.core.TriggerRegistry;
import java.util.Random;

/* renamed from: X.00A */
/* loaded from: classes.dex */
public final class C00A extends AbstractC09650Lw implements InterfaceC24760yY {
    public static final int A01 = TriggerRegistry.A00.A02("cold_start");
    public final ThreadLocal A00 = new ThreadLocal() { // from class: X.00C
        public C00C() {
        }

        @Override // java.lang.ThreadLocal
        public /* bridge */ /* synthetic */ Object initialValue() {
            return new Random();
        }
    };

    @Override // p000X.C0KV
    public boolean A05(Object obj, Object obj2, long j, long j2) {
        return ((int) j) == ((int) j2);
    }

    @Override // p000X.C0KV
    public boolean A04() {
        return true;
    }

    @Override // p000X.AbstractC09650Lw
    public /* bridge */ /* synthetic */ Object A06(C0Mj c0Mj) {
        for (int i : c0Mj.getTraceConfigIdxs("qpl", "start")) {
            if (c0Mj.optTraceConfigParamBool(i, "trace_config.is_cold_start", false)) {
                AnonymousClass022 anonymousClass022 = new AnonymousClass022();
                anonymousClass022.A01 = i;
                anonymousClass022.A00 = c0Mj.getTraceConfigParamInt(i, "trace_config.coinflip_sample_rate");
                return anonymousClass022;
            }
        }
        return new AnonymousClass022();
    }

    @Override // p000X.C0KV
    public int A01(C0Mj c0Mj, long j) {
        AnonymousClass022 anonymousClass022 = (AnonymousClass022) A07(c0Mj);
        if (anonymousClass022.A01 == -1) {
            return -100;
        }
        if (((Random) this.A00.get()).nextInt(anonymousClass022.A00) == 0) {
            return anonymousClass022.A01;
        }
        return -101;
    }
}
