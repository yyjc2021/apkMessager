package p000X;

import java.lang.ref.ReferenceQueue;
import java.util.Set;

/* renamed from: X.Tsh, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final /* synthetic */ class RunnableC59574Tsh implements Runnable {
    public static final String __redex_internal_original_name = "zzb";
    public /* synthetic */ ReferenceQueue A00;
    public /* synthetic */ Set A01;

    @Override // java.lang.Runnable
    public final void run() {
        ReferenceQueue referenceQueue = this.A00;
        while (!this.A01.isEmpty()) {
            try {
                C59891TzP c59891TzP = (C59891TzP) referenceQueue.remove();
                if (c59891TzP.A01.remove(c59891TzP)) {
                    c59891TzP.clear();
                    c59891TzP.A00.run();
                }
            } catch (InterruptedException unused) {
            }
        }
    }
}
