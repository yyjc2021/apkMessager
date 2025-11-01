package p000X;

/* loaded from: classes5.dex */
public final class AUU implements Runnable {
    public static final String __redex_internal_original_name = "FbGrootPlayer$reloadAfterError$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C167327sI A01;
    public final /* synthetic */ C6J9 A02;

    public AUU(C167327sI c167327sI, C6J9 c6j9, int i) {
        this.A01 = c167327sI;
        this.A02 = c6j9;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C167327sI c167327sI = this.A01;
        C167327sI.A0J(c167327sI.A04, c167327sI, this.A02, ((C105724xx) c167327sI.A0x.get()).A00);
        c167327sI.Cub(EnumC105054wK.A24, this.A00);
        if (c167327sI.A1U.get()) {
            c167327sI.ChJ(EnumC105054wK.A28);
        }
        c167327sI.A1y.set(AnonymousClass892.A05);
    }
}
