package p000X;

import com.instagram.common.bloks.componentquery.cache.ComponentQueryDiskCacheRecord;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.jvm.functions.Function1;

/* renamed from: X.Kb1, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class CallableC43219Kb1 implements Callable {

    /* renamed from: $t */
    public final int f2466$t;
    public final Object A00;
    public final Object A01;
    public final Object A02;
    public final Object A03;
    public final Object A04;
    public final String A05;

    public CallableC43219Kb1(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, String str, int i) {
        this.f2466$t = i;
        this.A05 = str;
        this.A01 = obj4;
        this.A03 = obj3;
        this.A04 = obj;
        this.A00 = obj2;
        this.A02 = obj5;
    }

    @Override // java.util.concurrent.Callable
    public /* bridge */ /* synthetic */ Object call() {
        ComponentQueryDiskCacheRecord componentQueryDiskCacheRecordA00;
        G8Y g8y;
        if (this.f2466$t != 0) {
            C35325Gq7 c35325Gq7 = (C35325Gq7) this.A00;
            G65 g65 = (G65) this.A01;
            String str = this.A05;
            C32831Fcy c32831Fcy = (C32831Fcy) this.A02;
            C31768EsK c31768EsK = (C31768EsK) this.A03;
            HPM hpm = (HPM) this.A04;
            if (g65 != null && (g8y = g65.A01) != null && g8y.A00(str)) {
                return null;
            }
            ((C30237EEj) c35325Gq7.A03.get()).A0D(c31768EsK, hpm, c32831Fcy);
            return null;
        }
        String str2 = this.A05;
        String strA0Z = AbstractC10760Rg.A0Z("fetchResponseForKey:", str2);
        C39358Inf c39358Inf = (C39358Inf) this.A03;
        C36722HcA c36722HcA = (C36722HcA) this.A04;
        try {
            AbstractC36436HSr.A1W("BloksComponentQueryDiskCache", strA0Z);
            L00 l00 = c36722HcA.A03;
            c39358Inf.A02("io_read_start", l00.currentMonotonicTimestamp());
            C36720Hc8 c36720Hc8 = c36722HcA.A01;
            C24750yX.A0G(str2, 0);
            byte[] resourceToMemory = c36720Hc8.A00.readResourceToMemory(str2);
            c39358Inf.A02("io_read_end", l00.currentMonotonicTimestamp());
            if (resourceToMemory != null) {
                LEE lee = (LEE) this.A00;
                c39358Inf.A02("deserialize_start", l00.currentMonotonicTimestamp());
                componentQueryDiskCacheRecordA00 = C36722HcA.A00(c36722HcA, lee, C41122JcX.A00(resourceToMemory));
                c39358Inf.A02("deserialize_end", l00.currentMonotonicTimestamp());
            } else {
                componentQueryDiskCacheRecordA00 = null;
            }
            ((Executor) this.A01).execute(new RunnableC43040KVo(c39358Inf, componentQueryDiskCacheRecordA00, (Function1) this.A02));
            return C0Es.A00;
        } finally {
            AbstractC40851qU.A00();
        }
    }
}
