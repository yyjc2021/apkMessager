package p000X;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;

/* renamed from: X.Kc8 */
/* loaded from: classes8.dex */
public final class C43278Kc8 extends ThreadLocal {
    @Override // java.lang.ThreadLocal
    public /* bridge */ /* synthetic */ Object initialValue() {
        Choreographer choreographer = Choreographer.getInstance();
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper == null) {
            throw AnonymousClass001.A0P("no Looper on this thread");
        }
        C44063Kq2 c44063Kq2 = new C44063Kq2(Handler.createAsync(looperMyLooper), choreographer);
        return C0AQ.A02(c44063Kq2, c44063Kq2.A06);
    }
}
