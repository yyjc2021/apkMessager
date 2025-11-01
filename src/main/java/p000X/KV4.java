package p000X;

import android.content.Context;
import android.util.SparseIntArray;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class KV4 implements Runnable {
    public static final String __redex_internal_original_name = "PreinflateManager$resubmitPreInflateRequest$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ WeakReference A01;

    public KV4(WeakReference weakReference, int i) {
        this.A01 = weakReference;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        Context context = (Context) this.A01.get();
        if (context != null) {
            int i = this.A00;
            SparseIntArray sparseIntArray = AbstractC41558Jja.A00;
            new C40892JWv(context).A00(C41184JdY.A00, i);
        }
    }
}
