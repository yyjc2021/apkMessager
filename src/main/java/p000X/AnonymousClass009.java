package p000X;

import com.facebook.profilo.core.TriggerRegistry;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

/* renamed from: X.009 */
/* loaded from: classes.dex */
public final class AnonymousClass009 extends AbstractC09650Lw implements InterfaceC24760yY {
    public static final int A01;
    public Random A00 = new Random();

    static {
        C24890yl c24890yl = TriggerRegistry.A00;
        A01 = c24890yl.A02("qpl");
        c24890yl.A02("sequence_qpl");
    }

    @Override // p000X.C0KV
    public boolean A04() {
        return true;
    }

    @Override // p000X.C0KV
    public boolean A05(Object obj, Object obj2, long j, long j2) {
        return j == j2;
    }

    @Override // p000X.AbstractC09650Lw
    public /* bridge */ /* synthetic */ Object A06(C0Mj c0Mj) {
        int[] traceConfigIdxs = c0Mj.getTraceConfigIdxs("qpl", "start");
        AnonymousClass056 anonymousClass056 = new AnonymousClass056();
        ArrayList arrayList = new ArrayList(traceConfigIdxs.length);
        for (int i : traceConfigIdxs) {
            AnonymousClass057 anonymousClass057 = new AnonymousClass057();
            if (!c0Mj.optTraceConfigParamBool(i, "trace_config.is_cold_start", false)) {
                anonymousClass057.A02 = i;
                anonymousClass057.A01 = c0Mj.getTraceConfigTriggerParamInt(i, "qpl", "start", "trigger.qpl.marker");
                anonymousClass057.A00 = c0Mj.getTraceConfigParamInt(i, "trace_config.coinflip_sample_rate");
                arrayList.add(anonymousClass057);
            }
        }
        int i2 = 0;
        AnonymousClass057[] anonymousClass057Arr = (AnonymousClass057[]) arrayList.toArray(new AnonymousClass057[0]);
        anonymousClass056.A01 = anonymousClass057Arr;
        Arrays.sort(anonymousClass057Arr, AnonymousClass057.A03);
        AnonymousClass057[] anonymousClass057Arr2 = anonymousClass056.A01;
        int length = anonymousClass057Arr2.length;
        int[] iArr = new int[length];
        anonymousClass056.A00 = iArr;
        int i3 = 0;
        while (i2 < length) {
            iArr[i3] = anonymousClass057Arr2[i2].A01;
            i2++;
            i3++;
        }
        return anonymousClass056;
    }

    @Override // p000X.C0KV
    public int A01(C0Mj c0Mj, long j) {
        AnonymousClass056 anonymousClass056 = (AnonymousClass056) A07(c0Mj);
        int iBinarySearch = Arrays.binarySearch(anonymousClass056.A00, (int) j);
        if (iBinarySearch < 0) {
            return -100;
        }
        AnonymousClass057 anonymousClass057 = anonymousClass056.A01[iBinarySearch];
        int i = anonymousClass057.A00;
        if (i == 1 || this.A00.nextInt(i) == 0) {
            return anonymousClass057.A02;
        }
        return -101;
    }
}
