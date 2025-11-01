package p000X;

/* loaded from: classes8.dex */
public final class KUU implements Runnable {
    public static final String __redex_internal_original_name = "EncryptedLocationShareMapFragment$render$2";
    public final /* synthetic */ JZ9 A00;
    public final /* synthetic */ C37786HxS A01;

    public KUU(JZ9 jz9, C37786HxS c37786HxS) {
        this.A01 = c37786HxS;
        this.A00 = jz9;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C37786HxS c37786HxS = this.A01;
        C42523KAv c42523KAv = c37786HxS.A07;
        if (c42523KAv != null) {
            c42523KAv.Cpr(this.A00);
        }
        KAX kax = c37786HxS.A08;
        if (kax != null) {
            kax.Cpr(this.A00);
        }
        KAW kaw = c37786HxS.A09;
        if (kaw != null) {
            kaw.Cpr(this.A00);
        }
    }
}
