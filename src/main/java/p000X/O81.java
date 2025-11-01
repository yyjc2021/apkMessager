package p000X;

/* loaded from: classes9.dex */
public final class O81 implements Runnable {
    public static final String __redex_internal_original_name = "BaseFbLocationManager$scheduleTimeout$1";
    public final /* synthetic */ NPn A00;

    public O81(NPn nPn) {
        this.A00 = nPn;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NPn nPn = this.A00;
        synchronized (nPn) {
            nPn.A0A();
            MGF mgf = MGF.TIMEOUT;
            NPn.A03(nPn, "TIMEOUT");
            nPn.A05.execute(new OBF(new MM9(mgf), nPn));
        }
    }
}
