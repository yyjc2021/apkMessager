package p000X;

/* loaded from: classes9.dex */
public final class O7W implements Runnable {
    public static final String __redex_internal_original_name = "BrowserLiteIntentServiceHelperSelector$2";
    public final /* synthetic */ C48336MzW A00;

    public O7W(C48336MzW c48336MzW) {
        this.A00 = c48336MzW;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1BN.A0B();
        if (N4N.A01(this.A00.A00)) {
            C0CT.A01(1L, "warmupFactoryProvider", -2061077503);
            try {
                C49101NgX.A00();
            } catch (Exception unused) {
            }
            C0CT.A00(1L, 1166377600);
        }
    }
}
