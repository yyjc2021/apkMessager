package p000X;

import android.content.Context;

/* loaded from: classes8.dex */
public final class KZ9 implements Runnable {
    public static final String __redex_internal_original_name = "FBIconImpl$get$lambda$14$$inlined$tracePoint$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ K4Z A01;
    public final /* synthetic */ InterfaceC44425KwT A02;
    public final /* synthetic */ C41797Jnk A03;
    public final /* synthetic */ C03G A04;
    public final /* synthetic */ C03G A05;

    public KZ9(Context context, K4Z k4z, InterfaceC44425KwT interfaceC44425KwT, C41797Jnk c41797Jnk, C03G c03g, C03G c03g2) {
        this.A03 = c41797Jnk;
        this.A05 = c03g;
        this.A01 = k4z;
        this.A00 = context;
        this.A04 = c03g2;
        this.A02 = interfaceC44425KwT;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A03;
            AbstractC36438HSt.A1M(c41797Jnk, "fbicon_create_state_list_string");
            C03G c03g = this.A05;
            K4Z k4z = this.A01;
            Context context = this.A00;
            C03G c03g2 = this.A04;
            String str = (String) c03g2.element;
            EnumC40081Izv enumC40081Izv = EnumC40081Izv.OUTLINE;
            InterfaceC44425KwT interfaceC44425KwT = this.A02;
            AbstractC36438HSt.A1K(c41797Jnk, new C37139HjA(k4z.A06(context, interfaceC44425KwT, enumC40081Izv, str), k4z.A06(context, interfaceC44425KwT, EnumC40081Izv.FILLED, (String) c03g2.element)), "fbicon_create_state_list_string", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A03, "fbicon_create_state_list_string");
            throw th;
        }
    }
}
