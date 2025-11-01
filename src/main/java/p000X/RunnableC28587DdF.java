package p000X;

/* renamed from: X.DdF */
/* loaded from: classes6.dex */
public final class RunnableC28587DdF implements Runnable {
    public static final String __redex_internal_original_name = "StandaloneEventCreationFragment$tryCloseFragment$1";
    public final /* synthetic */ C25663C0v A00;

    public RunnableC28587DdF(C25663C0v c25663C0v) {
        this.A00 = c25663C0v;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C25663C0v c25663C0v = this.A00;
        int i = B4N.A09;
        InterfaceC875145m interfaceC875145m = c25663C0v.A01;
        if (interfaceC875145m != null) {
            if (!interfaceC875145m.Baj()) {
                return;
            }
            InterfaceC875145m interfaceC875145m2 = c25663C0v.A01;
            if (interfaceC875145m2 != null) {
                interfaceC875145m2.Coh(C25663C0v.__redex_internal_original_name);
                return;
            }
        }
        C24750yX.A0O("contentViewManager");
        throw C0RU.createAndThrow();
    }
}
