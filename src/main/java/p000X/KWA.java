package p000X;

import android.animation.TimeInterpolator;
import com.facebook.systrace.Systrace;

/* loaded from: classes8.dex */
public final class KWA implements Runnable {
    public static final String __redex_internal_original_name = "FDSMainThreadGlimmerDrawable$start$$inlined$traceRender$1";
    public final /* synthetic */ C37105Hic A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C03G A02;

    public KWA(C37105Hic c37105Hic, C41797Jnk c41797Jnk, C03G c03g) {
        this.A01 = c41797Jnk;
        this.A02 = c03g;
        this.A00 = c37105Hic;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        Runnable kwc;
        try {
            C41797Jnk c41797Jnk = this.A01;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", "glimmer_drawable_start");
            c41797Jnk.A00();
            C03G c03g = this.A02;
            C37105Hic c37105Hic = this.A00;
            TimeInterpolator timeInterpolator = C37105Hic.A0D;
            if (c37105Hic.A03 != null) {
                str = "animatorset_start";
                kwc = new KWB(c37105Hic, c41797Jnk, AbstractC22352AkD.A0x());
            } else {
                if (c37105Hic.A04 == null) {
                    throw AnonymousClass001.A0P("Animator is not prepared!");
                }
                str = "animator";
                kwc = new KWC(c37105Hic, c41797Jnk, AbstractC22352AkD.A0x());
            }
            Systrace.A07(kwc, str);
            c03g.element = C0Es.A00;
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(this.A01);
            throw th;
        }
    }
}
