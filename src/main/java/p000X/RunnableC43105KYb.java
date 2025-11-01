package p000X;

import android.content.Context;

/* renamed from: X.KYb, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43105KYb implements Runnable {
    public static final String __redex_internal_original_name = "FDSSubNavigationBarKComponent$getBackgroundDrawable$$inlined$tracePoint$1";
    public final /* synthetic */ EnumC41571rt A00;
    public final /* synthetic */ C41922Jrn A01;
    public final /* synthetic */ C41797Jnk A02;
    public final /* synthetic */ InterfaceC881248q A03;
    public final /* synthetic */ C03G A04;

    public RunnableC43105KYb(EnumC41571rt enumC41571rt, C41922Jrn c41922Jrn, C41797Jnk c41797Jnk, InterfaceC881248q interfaceC881248q, C03G c03g) {
        this.A02 = c41797Jnk;
        this.A04 = c03g;
        this.A03 = interfaceC881248q;
        this.A00 = enumC41571rt;
        this.A01 = c41922Jrn;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A02;
            AbstractC36438HSt.A1M(c41797Jnk, "sub_navigation_bar_create_background_drawable");
            C03G c03g = this.A04;
            C62O c62oA0j = AbstractC36438HSt.A0j();
            C41681s6 c41681s6AgU = this.A03.AgU();
            Context context = c41681s6AgU.A0C;
            EnumC41571rt enumC41571rt = this.A00;
            C41611rx c41611rx = C41601rw.A02;
            if (enumC41571rt == null) {
                throw AnonymousClass001.A0O();
            }
            AbstractC36436HSr.A0x(context, c62oA0j, enumC41571rt, c41611rx);
            AbstractC36440HSv.A0t(c62oA0j, this.A01, EnumC40026Iyq.A0c, c41681s6AgU);
            AbstractC36438HSt.A1K(c41797Jnk, c62oA0j, "sub_navigation_bar_create_background_drawable", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A02, "sub_navigation_bar_create_background_drawable");
            throw th;
        }
    }
}
