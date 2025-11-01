package p000X;

import android.content.res.Resources;
import android.widget.ImageView;

/* loaded from: classes8.dex */
public final class KYW implements Runnable {
    public static final String __redex_internal_original_name = "JavaFDSIcon$AbstractBuilder$onBuild$$inlined$traceRender$1";
    public final /* synthetic */ C40334JAd A00;
    public final /* synthetic */ C41797Jnk A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ I13 A03;
    public final /* synthetic */ C03G A04;

    public KYW(C40334JAd c40334JAd, C41797Jnk c41797Jnk, C41797Jnk c41797Jnk2, I13 i13, C03G c03g) {
        this.A02 = c41797Jnk;
        this.A04 = c03g;
        this.A03 = i13;
        this.A00 = c40334JAd;
        this.A01 = c41797Jnk2;
    }

    /* JADX WARN: Not initialized variable reg: 4, insn: 0x00a7: IGET (r0 I:X.Jnk) = (r4 I:X.KYW) X.KYW.A02 X.Jnk, block:B:26:0x00a7 */
    /* JADX WARN: Type inference failed for: r4v0, types: [X.KYW] */
    @Override // java.lang.Runnable
    public final void run() {
        ?? r4;
        EnumC40081Izv enumC40081Izv;
        EnumC40079Izt enumC40079Izt;
        C49312Fh c49312FhA0g;
        try {
            C41797Jnk c41797Jnk = this.A02;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", "render_fds_icon_build");
            c41797Jnk.A00();
            C03G c03g = this.A04;
            I13 i13 = this.A03;
            K4Z k4z = (K4Z) C273418w.A0D(i13.A0R().A04);
            if (k4z != null) {
                C40334JAd c40334JAd = this.A00;
                JWP jwp = i13.A01;
                if (jwp != null && (enumC40081Izv = i13.A03) != null && (enumC40079Izt = i13.A02) != null) {
                    C41681s6 c41681s6 = ((AbstractC37931I1b) i13).A04;
                    Resources resourcesA0E = AbstractC22358AkJ.A0E(c41681s6);
                    C41797Jnk c41797Jnk2 = this.A01;
                    C03G c03gA0x = AbstractC22352AkD.A0x();
                    c49312FhA0g = AbstractC165607oQ.A0g(AbstractC36436HSr.A0K(new RunnableC43172KaG(resourcesA0E, jwp, k4z, enumC40079Izt, enumC40081Izv, c40334JAd, c41797Jnk2, c41797Jnk2, i13, c03gA0x), "fds_icon_get_drawable", c03gA0x), c41681s6, 0);
                    c49312FhA0g.A0Z(0.0f);
                    c49312FhA0g.A0Y(0.0f);
                    if (i13.A02 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c49312FhA0g.A0p(r0.mSizeDp + 0.0f);
                    if (i13.A02 == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    c49312FhA0g.A0a(r0.mSizeDp + 0.0f);
                    c49312FhA0g.A2T(ImageView.ScaleType.CENTER);
                }
                throw AnonymousClass001.A0P("Required value was null.");
            }
            c49312FhA0g = null;
            c03g.element = c49312FhA0g;
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(r4.A02);
            throw th;
        }
    }
}
