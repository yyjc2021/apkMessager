package p000X;

/* renamed from: X.Dcx */
/* loaded from: classes6.dex */
public final class RunnableC28569Dcx implements Runnable {
    public static final String __redex_internal_original_name = "SingleDebouncer$runnable$1";
    public final /* synthetic */ C27541Cwy A00;

    public RunnableC28569Dcx(C27541Cwy c27541Cwy) {
        this.A00 = c27541Cwy;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C27541Cwy c27541Cwy = this.A00;
        c27541Cwy.A03.invoke(c27541Cwy.A02.get());
    }
}
