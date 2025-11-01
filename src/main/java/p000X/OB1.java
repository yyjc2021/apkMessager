package p000X;

/* loaded from: classes9.dex */
public final class OB1 implements Runnable {
    public static final String __redex_internal_original_name = "ConnectionControllerImpl$5";
    public final /* synthetic */ TeX A00;
    public final /* synthetic */ C4LW A01;

    public OB1(TeX teX, C4LW c4lw) {
        this.A00 = teX;
        this.A01 = c4lw;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A01.onSuccess(null);
    }
}
