package p000X;

/* renamed from: X.APr, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21515APr implements Runnable {
    public static final String __redex_internal_original_name = "DrawerContentPagerPresenter$activeDrawerSharedStateListener$1$onDrawerPluginChanged$1";
    public final /* synthetic */ C176218Ko A00;

    public RunnableC21515APr(C176218Ko c176218Ko) {
        this.A00 = c176218Ko;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C176218Ko c176218Ko = this.A00;
        C0M4 c0m4 = c176218Ko.A02.A00;
        if (!((C8QY) c0m4.get()).A02() || c176218Ko.A00) {
            return;
        }
        ((C8QY) c0m4.get()).A01(new AGA(c176218Ko));
        c176218Ko.A00 = true;
    }
}
