package p000X;

/* loaded from: classes9.dex */
public final class OBF implements Runnable {
    public static final String __redex_internal_original_name = "BaseFbLocationManager$runErrorCallback$1";
    public final /* synthetic */ MM9 A00;
    public final /* synthetic */ NPn A01;

    public OBF(MM9 mm9, NPn nPn) {
        this.A01 = nPn;
        this.A00 = mm9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        NPn nPn = this.A01;
        if (nPn.A0F.getAndSet(false)) {
            OWR owr = nPn.A01;
            if (owr != null) {
                owr.C3G(this.A00);
            }
            nPn.A02 = null;
            nPn.A01 = null;
            nPn.A04 = null;
            nPn.A03 = null;
            nPn.A00 = nPn.A07.now();
            C59512ms c59512ms = nPn.A09;
            if (c59512ms != null) {
                c59512ms.A02(nPn);
            }
        }
    }
}
