package p000X;

/* loaded from: classes7.dex */
public final class HD0 implements Runnable {
    public static final String __redex_internal_original_name = "BroadcastFlowIntentModelParser$notifyErrorOnUiThread$1";
    public final /* synthetic */ C33933FyM A00;
    public final /* synthetic */ String A01;

    public HD0(C33933FyM c33933FyM, String str) {
        this.A00 = c33933FyM;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C33933FyM c33933FyM = this.A00;
        c33933FyM.A00.A08.Cyn(this.A01);
    }
}
