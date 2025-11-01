package p000X;

import android.os.Handler;
import dalvik.annotation.optimization.NeverInline;

/* loaded from: classes8.dex */
public final class HW5 implements Runnable {
    public static final String __redex_internal_original_name = "CustomThemeLargeTileComponent$getBgAlphaAnimationRunnable$1";
    public float A00;
    public final /* synthetic */ Handler A03;
    public final /* synthetic */ C45441zC A04;
    public final float A02 = 0.15f * 0.01f;
    public boolean A01 = true;

    @NeverInline
    public HW5(Handler handler, C45441zC c45441zC) {
        this.A04 = c45441zC;
        this.A03 = handler;
    }

    @Override // java.lang.Runnable
    public void run() {
        float f;
        boolean z;
        boolean z2 = this.A01;
        float f2 = this.A00;
        float f3 = this.A02;
        if (z2) {
            f = f2 + f3;
            this.A00 = f;
            if (f >= 0.15f) {
                z = false;
                this.A01 = z;
            }
        } else {
            f = f2 - f3;
            this.A00 = f;
            if (f <= 0.0f) {
                z = true;
                this.A01 = z;
            }
        }
        this.A04.A00(Float.valueOf(f));
        this.A03.postDelayed(this, 17L);
    }
}
