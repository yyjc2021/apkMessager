package p000X;

import android.view.View;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public final class KR1 implements Runnable {
    public static final String __redex_internal_original_name = "PopoverWindow$1";
    public final /* synthetic */ C42019Jtv A00;

    public KR1(C42019Jtv c42019Jtv) {
        this.A00 = c42019Jtv;
    }

    @Override // java.lang.Runnable
    public void run() {
        View viewA0h;
        C42019Jtv c42019Jtv = this.A00;
        WeakReference weakReference = c42019Jtv.A0P;
        if (weakReference == null || (viewA0h = AbstractC36435HSq.A0h(weakReference)) == null) {
            return;
        }
        C42019Jtv.A01(viewA0h, AbstractC22358AkJ.A0N(c42019Jtv.A0F), c42019Jtv, c42019Jtv.A0S);
    }
}
