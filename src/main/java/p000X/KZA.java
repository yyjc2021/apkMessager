package p000X;

import android.content.Context;

/* loaded from: classes8.dex */
public final class KZA implements Runnable {
    public static final String __redex_internal_original_name = "FBIconImpl$get$lambda$21$$inlined$tracePoint$1";
    public final /* synthetic */ Context A00;
    public final /* synthetic */ K4Z A01;
    public final /* synthetic */ InterfaceC44424KwS A02;
    public final /* synthetic */ InterfaceC44425KwT A03;
    public final /* synthetic */ C41797Jnk A04;
    public final /* synthetic */ C03G A05;

    public KZA(Context context, K4Z k4z, InterfaceC44424KwS interfaceC44424KwS, InterfaceC44425KwT interfaceC44425KwT, C41797Jnk c41797Jnk, C03G c03g) {
        this.A04 = c41797Jnk;
        this.A05 = c03g;
        this.A01 = k4z;
        this.A00 = context;
        this.A02 = interfaceC44424KwS;
        this.A03 = interfaceC44425KwT;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            C41797Jnk c41797Jnk = this.A04;
            AbstractC36438HSt.A1M(c41797Jnk, "fbicon_create_state_list");
            C03G c03g = this.A05;
            K4Z k4z = this.A01;
            Context context = this.A00;
            InterfaceC44424KwS interfaceC44424KwS = this.A02;
            EnumC40081Izv enumC40081Izv = EnumC40081Izv.OUTLINE;
            InterfaceC44425KwT interfaceC44425KwT = this.A03;
            AbstractC36438HSt.A1K(c41797Jnk, new C37139HjA(k4z.A05(context, interfaceC44424KwS, interfaceC44425KwT, enumC40081Izv), k4z.A05(context, interfaceC44424KwS, interfaceC44425KwT, EnumC40081Izv.FILLED)), "fbicon_create_state_list", c03g);
        } catch (Throwable th) {
            AbstractC36438HSt.A1L(this.A04, "fbicon_create_state_list");
            throw th;
        }
    }
}
