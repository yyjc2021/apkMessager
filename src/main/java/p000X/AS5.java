package p000X;

/* loaded from: classes5.dex */
public final class AS5 implements Runnable {
    public static final String __redex_internal_original_name = "CoplayPlayerSharedStateImpl$maybeUpdateNonJoinerState$1";
    public final /* synthetic */ C8QA A00;
    public final /* synthetic */ boolean A01;

    public AS5(C8QA c8qa, boolean z) {
        this.A00 = c8qa;
        this.A01 = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.A07(this.A01 ? C0RG.A0C : C0RG.A00);
    }
}
