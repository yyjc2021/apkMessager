package p000X;

/* loaded from: classes10.dex */
public final class ROW implements Runnable {
    public static final String __redex_internal_original_name = "ConversionKt$toHeraCore$1";
    public final /* synthetic */ C55152RbI A00;

    public ROW(C55152RbI c55152RbI) {
        this.A00 = c55152RbI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A00.release();
    }
}
