package p000X;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import kotlin.jvm.functions.Function0;

/* renamed from: X.Kez */
/* loaded from: classes8.dex */
public final class C43408Kez extends C0RQ implements Function0 {
    public static final C43408Kez A00 = new C43408Kez();

    public C43408Kez() {
        super(0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        Choreographer choreographer;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            choreographer = Choreographer.getInstance();
        } else {
            AbstractC63382tr abstractC63382tr = AbstractC42501to.A00;
            choreographer = (Choreographer) AbstractC102924rJ.A00(AbstractC42631u1.A00, new AWo(0, null));
        }
        C44063Kq2 c44063Kq2 = new C44063Kq2(Handler.createAsync(Looper.getMainLooper()), choreographer);
        return C0AQ.A02(c44063Kq2, c44063Kq2.A06);
    }
}
