package p000X;

import com.facebook.profilo.provider.memory.MemoryAllocationProvider;
import java.lang.ref.ReferenceQueue;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import redex.C$StoreFenceHelper;

/* renamed from: X.0wk */
/* loaded from: classes.dex */
public final class C24010wk {
    public static final AtomicInteger A09 = new AtomicInteger(0);
    public C23960wf A00;
    public C23990wi A01;
    public MemoryAllocationProvider A02;
    public MemoryAllocationProvider A03;
    public ReferenceQueue A04;
    public Set A05;
    public boolean A06;
    public long[] A07;
    public String[] A08;

    /* JADX WARN: Multi-variable type inference failed */
    public void allocationCallback(Object obj, long j, String str) {
        C23980wh c23980wh;
        if (obj == null) {
            long[] jArr = this.A07;
            jArr[0] = j;
            String[] strArr = this.A08;
            MemoryAllocationProvider.nativeRegisterDeallocation(jArr, 1);
            strArr[0] = null;
            return;
        }
        ReferenceQueue referenceQueue = this.A04;
        if (referenceQueue != null) {
            Long lValueOf = Long.valueOf(j);
            if (this.A06) {
                C24000wj c24000wj = new C24000wj(obj, referenceQueue);
                c24000wj.A00 = lValueOf;
                c23980wh = c24000wj;
            } else {
                C23980wh c23980wh2 = new C23980wh(obj, referenceQueue);
                c23980wh2.A00 = lValueOf;
                c23980wh = c23980wh2;
            }
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Set set = this.A05;
            synchronized (set) {
                set.add(c23980wh);
            }
        }
    }
}
