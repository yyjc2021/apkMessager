package p000X;

/* renamed from: X.Tv0 */
/* loaded from: classes11.dex */
public final class RunnableC59670Tv0 implements Runnable {
    public static final String __redex_internal_original_name = "PapayaJobService$2$4";
    public final /* synthetic */ C59122Tia A00;
    public final /* synthetic */ String A01;

    public RunnableC59670Tv0(C59122Tia c59122Tia, String str) {
        this.A00 = c59122Tia;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.A00.onLog(this.A01);
    }
}
