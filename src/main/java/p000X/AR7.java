package p000X;

/* loaded from: classes5.dex */
public final /* synthetic */ class AR7 implements Runnable {
    public static final String __redex_internal_original_name = "SidecarWindowBackend$WindowLayoutChangeCallbackWrapper$$ExternalSyntheticLambda0";
    public final /* synthetic */ C1920993o A00;
    public final /* synthetic */ C207519t4 A01;

    public /* synthetic */ AR7(C1920993o c1920993o, C207519t4 c207519t4) {
        this.A01 = c207519t4;
        this.A00 = c1920993o;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C207519t4 c207519t4 = this.A01;
        c207519t4.A02.accept(this.A00);
    }
}
