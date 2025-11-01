package p000X;

import com.facebook.bpf.BpfCounters;
import dalvik.annotation.optimization.NeverInline;
import java.io.Closeable;

/* renamed from: X.06P */
/* loaded from: classes.dex */
public final class C06P implements Closeable {
    public int A00;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    @NeverInline
    public void close() {
        int i = this.A00;
        if (i > -1 && BpfCounters.A00) {
            BpfCounters.closeBpfMapImpl(i);
        }
        this.A00 = -1;
    }

    public C06P(String str) {
        String strA0Z = AbstractC10760Rg.A0Z("/sys/fs/bpf/", str);
        boolean z = BpfCounters.A00;
        C24750yX.A0G(strA0Z, 0);
        this.A00 = BpfCounters.A00 ? BpfCounters.openBpfMapImpl(strA0Z) : -1;
    }
}
