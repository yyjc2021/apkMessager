package p000X;

import com.facebook.common.callercontext.CallerContext;

/* renamed from: X.KXc, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43080KXc implements Runnable {
    public static final String __redex_internal_original_name = "FDSProfilePhoto$render$$inlined$traceRender$1";
    public final /* synthetic */ C41797Jnk A00;
    public final /* synthetic */ IRB A01;
    public final /* synthetic */ C479229a A02;
    public final /* synthetic */ C03G A03;

    public RunnableC43080KXc(C41797Jnk c41797Jnk, IRB irb, C479229a c479229a, C03G c03g) {
        this.A00 = c41797Jnk;
        this.A03 = c03g;
        this.A01 = irb;
        this.A02 = c479229a;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A00;
            int i = c41797Jnk.A00;
            c41797Jnk.A03(i);
            c41797Jnk.A05("component", "FDSProfilePhotoKComponent");
            c41797Jnk.A00();
            this.A03.element = this.A01.A06(this.A02.A06).A0T(CallerContext.A08);
            c41797Jnk.A02(i);
        } catch (Throwable th) {
            AbstractC36435HSq.A1U(this.A00);
            throw th;
        }
    }
}
