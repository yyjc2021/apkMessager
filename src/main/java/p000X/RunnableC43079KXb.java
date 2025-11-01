package p000X;

import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.KXb */
/* loaded from: classes8.dex */
public final class RunnableC43079KXb implements Runnable {
    public static final String __redex_internal_original_name = "FDSButton$render$$inlined$traceRender$1";
    public final /* synthetic */ C41797Jnk A00;
    public final /* synthetic */ C38567IQi A01;
    public final /* synthetic */ C479229a A02;
    public final /* synthetic */ C03G A03;

    public RunnableC43079KXb(C41797Jnk c41797Jnk, C38567IQi c38567IQi, C479229a c479229a, C03G c03g) {
        this.A00 = c41797Jnk;
        this.A03 = c03g;
        this.A01 = c38567IQi;
        this.A02 = c479229a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A00;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", "FDSButtonKComponent");
            c41797Jnk.A00();
            this.A03.element = this.A01.A00(this.A02.A06).A0T(CallerContext.A08);
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(this.A00);
            throw th;
        }
    }
}
