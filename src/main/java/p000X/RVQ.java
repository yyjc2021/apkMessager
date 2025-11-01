package p000X;

import java.io.File;

/* loaded from: classes10.dex */
public final class RVQ implements Runnable {
    public static final String __redex_internal_original_name = "ARFrameLiteRenderer$takeSnapshot$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ int A01;
    public final /* synthetic */ InterfaceC55916RsK A02;
    public final /* synthetic */ RBR A03;
    public final /* synthetic */ File A04;

    public RVQ(InterfaceC55916RsK interfaceC55916RsK, RBR rbr, File file, int i, int i2) {
        this.A04 = file;
        this.A01 = i;
        this.A00 = i2;
        this.A03 = rbr;
        this.A02 = interfaceC55916RsK;
    }

    @Override // java.lang.Runnable
    public final void run() {
        File file = this.A04;
        int i = this.A01;
        int i2 = this.A00;
        Integer numValueOf = Integer.valueOf(i);
        Integer numValueOf2 = Integer.valueOf(i2);
        RBR rbr = this.A03;
        R6F r6f = new R6F(rbr.A0D, file, numValueOf2, 0, numValueOf, 5);
        rbr.A0A.AyT().A65(r6f, 0);
        r6f.A01(new R6U(r6f, this.A02, rbr, file));
    }
}
