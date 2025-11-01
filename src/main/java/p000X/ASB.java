package p000X;

/* loaded from: classes5.dex */
public final class ASB implements Runnable {
    public static final String __redex_internal_original_name = "ScreenSharingLauncherImpl$registerReceiversAndListeners$receiverBuilder$1$stopScreenSharingRunnable$1";
    public final /* synthetic */ C8GT A00;
    public final /* synthetic */ String A01;

    public ASB(C8GT c8gt, String str) {
        this.A00 = c8gt;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8GT c8gt = this.A00;
        String str = this.A01;
        if (c8gt.A05(str)) {
            c8gt.A04(str, C0RG.A0u);
        }
    }
}
