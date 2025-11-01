package p000X;

/* loaded from: classes11.dex */
public final class TtD implements Runnable {
    public static final String __redex_internal_original_name = "PostCompletableListener$1";
    public final /* synthetic */ C58785Tcd A00;

    public TtD(C58785Tcd c58785Tcd) {
        this.A00 = c58785Tcd;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.A00.onSuccess();
    }
}
