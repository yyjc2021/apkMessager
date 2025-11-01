package p000X;

/* loaded from: classes9.dex */
public final class O80 implements Runnable {
    public static final String __redex_internal_original_name = "GooglePlayFbLocationManager$ClientCallback$2";
    public final /* synthetic */ O2E A00;

    public O80(O2E o2e) {
        this.A00 = o2e;
    }

    @Override // java.lang.Runnable
    public void run() {
        C46175Lsk c46175Lsk = this.A00.A00;
        synchronized (c46175Lsk) {
            if (c46175Lsk.A06) {
                C46175Lsk.A00(c46175Lsk, false);
                C18960nH.A0F("GooglePlayFbLocationManager", "Client disconnected unexpectedly");
                c46175Lsk.A0D(new MM9(MGF.UNKNOWN_ERROR));
            }
        }
    }
}
