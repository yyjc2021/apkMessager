package p000X;

/* renamed from: X.OAl */
/* loaded from: classes9.dex */
public final class RunnableC50047OAl implements Runnable {
    public static final String __redex_internal_original_name = "DebugOverlayController$1";
    public final /* synthetic */ N01 A00;
    public final /* synthetic */ String A01;

    public RunnableC50047OAl(N01 n01, String str) {
        this.A00 = n01;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.A00.A00.setText(this.A01);
    }
}
