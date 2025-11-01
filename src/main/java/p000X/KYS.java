package p000X;

import android.animation.TimeInterpolator;
import android.graphics.Paint;

/* loaded from: classes8.dex */
public final class KYS implements Runnable {
    public static final String __redex_internal_original_name = "FDSMainThreadGlimmerDrawable$prepareAnimator$lambda$6$$inlined$tracePoint$6";
    public final /* synthetic */ C41601rw A00;
    public final /* synthetic */ D50 A01;
    public final /* synthetic */ C37105Hic A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ C03G A04;

    public KYS(C41601rw c41601rw, D50 d50, C37105Hic c37105Hic, C41797Jnk c41797Jnk, C03G c03g) {
        this.A03 = c41797Jnk;
        this.A04 = c03g;
        this.A02 = c37105Hic;
        this.A01 = d50;
        this.A00 = c41601rw;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "tail_load_overlay_setup");
            C03G c03g = this.A04;
            C37105Hic c37105Hic = this.A02;
            TimeInterpolator timeInterpolator = C37105Hic.A0D;
            D50 d50 = this.A01;
            C41601rw c41601rw = this.A00;
            Integer num = d50.A02;
            AbstractC40384JCb.A00(c41601rw, num);
            boolean zA00 = AbstractC40384JCb.A00(c41601rw, num);
            float f = 0.0f;
            if (d50.A03.intValue() != 0) {
                int iIntValue = num.intValue();
                if (iIntValue != 0 && iIntValue != 1 && iIntValue != 2 && iIntValue != 3) {
                    throw C18N.A16();
                }
            } else {
                int iIntValue2 = num.intValue();
                if (iIntValue2 == 0 || iIntValue2 == 1 || iIntValue2 == 2) {
                    f = 0.84f;
                    if (zA00) {
                        f = 0.42f;
                    }
                } else if (iIntValue2 != 3) {
                    throw C18N.A16();
                }
            }
            c37105Hic.A00 = f;
            Paint paint = c37105Hic.A0A;
            paint.reset();
            AbstractC36437HSs.A1D(paint);
            paint.setAlpha(AbstractC36435HSq.A0A(255.0f, 0.0f));
            paint.setColor(c41601rw.A00(EnumC41571rt.A29));
            AbstractC36438HSt.A1K(c41797Jnk, C0Es.A00, "tail_load_overlay_setup", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A03, "tail_load_overlay_setup");
            throw th;
        }
    }
}
