package p000X;

import android.animation.TimeInterpolator;
import com.facebook.systrace.Systrace;

/* renamed from: X.KaJ, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43175KaJ implements Runnable {
    public static final String __redex_internal_original_name = "FDSMainThreadGlimmerDrawable$prepareAnimator$$inlined$traceRender$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C41601rw A02;
    public final /* synthetic */ D50 A03;
    public final /* synthetic */ C37105Hic A04;
    public final /* synthetic */ EnumC25909CJh A05;
    public final /* synthetic */ C41797Jnk A06;
    public final /* synthetic */ C03G A07;
    public final /* synthetic */ boolean A08;
    public final /* synthetic */ boolean A09;
    public final /* synthetic */ boolean A0A;

    public RunnableC43175KaJ(C41601rw c41601rw, D50 d50, C37105Hic c37105Hic, EnumC25909CJh enumC25909CJh, C41797Jnk c41797Jnk, C03G c03g, int i, long j, boolean z, boolean z2, boolean z3) {
        this.A06 = c41797Jnk;
        this.A07 = c03g;
        this.A03 = d50;
        this.A04 = c37105Hic;
        this.A05 = enumC25909CJh;
        this.A00 = i;
        this.A08 = z;
        this.A02 = c41601rw;
        this.A01 = j;
        this.A0A = z2;
        this.A09 = z3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        Runnable kys;
        try {
            C41797Jnk c41797Jnk = this.A06;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", "glimmer_drawable_prepareAnimator");
            c41797Jnk.A00();
            C03G c03g = this.A07;
            D50 d50 = this.A03;
            C37105Hic c37105Hic = this.A04;
            TimeInterpolator timeInterpolator = C37105Hic.A0D;
            if (!C24750yX.areEqual(d50, c37105Hic.A05) || this.A05 != c37105Hic.A06 || this.A00 != c37105Hic.A01) {
                if (this.A08) {
                    str = "flat_tail_load_setup";
                    C03G c03gA0x = AbstractC22352AkD.A0x();
                    kys = new RunnableC43152KZw(this.A02, d50, c37105Hic, this.A05, c41797Jnk, c03gA0x, this.A00, this.A01);
                } else {
                    C03G c03gA0x2 = AbstractC22352AkD.A0x();
                    boolean z = this.A0A;
                    Systrace.A07(new RunnableC43135KZf(c37105Hic, this.A05, c41797Jnk, c03gA0x2, this.A00, this.A01, z), "standard_animation_setup");
                    Systrace.A07(new KW9(c37105Hic, c41797Jnk, AbstractC22352AkD.A0x()), "paint_setup");
                    Systrace.A07(new RunnableC43078KXa(d50, c37105Hic, c41797Jnk, AbstractC22352AkD.A0x()), "animator_creation");
                    C03G c03gA0x3 = AbstractC22352AkD.A0x();
                    C41601rw c41601rw = this.A02;
                    Systrace.A07(new KZE(c41601rw, d50, c37105Hic, c41797Jnk, c03gA0x3, this.A09), "color_calculations");
                    if (c37105Hic.A08) {
                        str = "tail_load_overlay_setup";
                        kys = new KYS(c41601rw, d50, c37105Hic, c41797Jnk, AbstractC22352AkD.A0x());
                    }
                }
                Systrace.A07(kys, str);
            }
            c03g.element = C0Es.A00;
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(this.A06);
            throw th;
        }
    }
}
