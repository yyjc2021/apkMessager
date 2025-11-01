package p000X;

import android.os.Handler;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class HW6 implements Runnable {
    public static final String __redex_internal_original_name = "CustomThemeLargeTileComponent$getBgAnimationRunnable$1";
    public final /* synthetic */ Handler A00;
    public final /* synthetic */ C45441zC A01;

    @NeverInline
    public HW6(Handler handler, C45441zC c45441zC) {
        this.A01 = c45441zC;
        this.A00 = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.A00(Long.valueOf(((C0Js) C272118f.A01(65750)).now()));
        this.A00.postDelayed(this, 20L);
    }
}
