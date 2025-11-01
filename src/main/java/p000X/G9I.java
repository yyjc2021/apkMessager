package p000X;

/* loaded from: classes7.dex */
public final class G9I {
    public final /* synthetic */ C32732FaH A00;
    public final /* synthetic */ FwS A01;

    public G9I(C32732FaH c32732FaH, FwS fwS) {
        this.A00 = c32732FaH;
        this.A01 = fwS;
    }

    public void A00(Throwable th) {
        th.getMessage();
        GQH gqh = (GQH) C273418w.A0D(this.A00.A02);
        String message = th.getMessage();
        C62112rg c62112rgA0A = C18O.A0A(GQH.A00(gqh), C18M.A00(1795));
        if (c62112rgA0A.isSampled()) {
            c62112rgA0A.A7f("error_message", message);
            GQH.A01(c62112rgA0A, gqh);
        }
    }
}
