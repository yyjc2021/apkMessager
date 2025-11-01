package p000X;

import com.facebook.systrace.Systrace;

/* loaded from: classes8.dex */
public final class KWD implements Runnable {
    public static final String __redex_internal_original_name = "FDSPressedStateExperimental$Builder$onBuild$$inlined$traceRender$1";
    public final /* synthetic */ C41797Jnk A00;
    public final /* synthetic */ I1O A01;
    public final /* synthetic */ C03G A02;

    public KWD(C41797Jnk c41797Jnk, I1O i1o, C03G c03g) {
        this.A00 = c41797Jnk;
        this.A02 = c03g;
        this.A01 = i1o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC88894Cm abstractC88894Cm;
        Integer num;
        try {
            C41797Jnk c41797Jnk = this.A00;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", "fds_pressed_state_experimental_render");
            c41797Jnk.A00();
            C03G c03g = this.A02;
            C03G c03gA0x = AbstractC22352AkD.A0x();
            I1O i1o = this.A01;
            AbstractC88894Cm abstractC88894Cm2 = ((AbstractC37926I0w) i1o).A04;
            if (abstractC88894Cm2 == null) {
                abstractC88894Cm = null;
            } else {
                c03gA0x.element = abstractC88894Cm2;
                Systrace.A07(new RunnableC43081KXd(c41797Jnk, i1o, AbstractC22352AkD.A0x(), c03gA0x), "fds_pressed_state_experimental_basic_setup");
                JXI jxi = ((AbstractC37926I0w) i1o).A02;
                if (jxi != null && (num = jxi.A08) != null && AbstractC40393JCk.A00(num)) {
                    Systrace.A07(new KYT(c41797Jnk, i1o, jxi, AbstractC22352AkD.A0x(), c03gA0x), "fds_pressed_state_experimental_shadow_creation");
                }
                if (i1o.A06 != null) {
                    Systrace.A07(new KYU(c41797Jnk, i1o, jxi, AbstractC22352AkD.A0x(), c03gA0x), "fds_pressed_state_experimental_click_handler_setup");
                }
                abstractC88894Cm = (AbstractC88894Cm) c03gA0x.element;
            }
            c03g.element = abstractC88894Cm;
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(this.A00);
            throw th;
        }
    }
}
