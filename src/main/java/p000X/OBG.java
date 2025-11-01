package p000X;

/* loaded from: classes9.dex */
public final class OBG implements Runnable {
    public static final String __redex_internal_original_name = "BaseFbLocationManager$runLocationCallback$1";
    public final /* synthetic */ C48673NGf A00;
    public final /* synthetic */ NPn A01;

    public OBG(C48673NGf c48673NGf, NPn nPn) {
        this.A01 = nPn;
        this.A00 = c48673NGf;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OWR owr;
        NPn nPn = this.A01;
        if (!nPn.A0F.get() || (owr = nPn.A01) == null) {
            return;
        }
        owr.CDB(this.A00);
    }
}
