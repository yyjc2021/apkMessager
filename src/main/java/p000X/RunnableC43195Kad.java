package p000X;

import android.view.Choreographer;
import java.util.List;

/* renamed from: X.Kad */
/* loaded from: classes8.dex */
public final class RunnableC43195Kad implements Runnable, Choreographer.FrameCallback {
    public static final String __redex_internal_original_name = "AndroidUiDispatcher$dispatchCallback$1";
    public final /* synthetic */ C44063Kq2 A00;

    public RunnableC43195Kad(C44063Kq2 c44063Kq2) {
        this.A00 = c44063Kq2;
    }

    @Override // android.view.Choreographer.FrameCallback
    public void doFrame(long j) {
        C44063Kq2 c44063Kq2 = this.A00;
        c44063Kq2.A04.removeCallbacks(this);
        C44063Kq2.A00(c44063Kq2);
        synchronized (c44063Kq2.A08) {
            if (c44063Kq2.A02) {
                c44063Kq2.A02 = false;
                List list = c44063Kq2.A01;
                c44063Kq2.A01 = c44063Kq2.A00;
                c44063Kq2.A00 = list;
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    ((Choreographer.FrameCallback) list.get(i)).doFrame(j);
                }
                list.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        C44063Kq2 c44063Kq2 = this.A00;
        C44063Kq2.A00(c44063Kq2);
        synchronized (c44063Kq2.A08) {
            if (c44063Kq2.A01.isEmpty()) {
                c44063Kq2.A05.removeFrameCallback(this);
                c44063Kq2.A02 = false;
            }
        }
    }
}
