package p000X;

/* loaded from: classes5.dex */
public final class ATT implements Runnable {
    public static final String __redex_internal_original_name = "FrontFlashController$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ InterfaceC22085AfS A01;
    public final /* synthetic */ C8FP A02;

    public ATT(InterfaceC22085AfS interfaceC22085AfS, C8FP c8fp, int i) {
        this.A02 = c8fp;
        this.A01 = interfaceC22085AfS;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C8FP.A00(this.A01, this.A02, this.A00);
    }
}
