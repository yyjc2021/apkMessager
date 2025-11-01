package p000X;

/* loaded from: classes9.dex */
public final class O74 implements Runnable {
    public static final String __redex_internal_original_name = "Reporter$reportSlowness$4";
    public final /* synthetic */ InterfaceC09250Jq A00;

    public O74(InterfaceC09250Jq interfaceC09250Jq) {
        this.A00 = interfaceC09250Jq;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.report();
    }
}
