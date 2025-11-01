package p000X;

import android.os.Handler;
import android.view.View;

/* loaded from: classes8.dex */
public final class KR2 implements Runnable {
    public static final String __redex_internal_original_name = "Tooltip$hideRunnable$2$1";
    public final /* synthetic */ I04 A00;

    public KR2(I04 i04) {
        this.A00 = i04;
    }

    @Override // java.lang.Runnable
    public void run() {
        I04 i04 = this.A00;
        View viewA00 = AbstractC49542Gf.A00(i04.A0J);
        if (!AbstractC49542Gf.A09(i04.A0J) && viewA00 == null) {
            i04.A0Q = false;
            i04.A07();
            return;
        }
        Handler handler = i04.A04;
        if (handler == null) {
            C24750yX.A0O("handler");
            throw C0RU.createAndThrow();
        }
        handler.postDelayed(this, i04.A03);
    }
}
