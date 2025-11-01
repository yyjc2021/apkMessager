package p000X;

/* loaded from: classes10.dex */
public final class PMY extends AbstractC55016RXd {
    public int A00;
    public final Object A01;
    public final /* synthetic */ C55226Rcr A02;

    public PMY(C55226Rcr c55226Rcr, int i) {
        this.A02 = c55226Rcr;
        Object[] objArr = c55226Rcr.A04;
        objArr.getClass();
        this.A01 = objArr[i];
        this.A00 = i;
    }

    public static final void A00(PMY pmy) {
        int i = pmy.A00;
        if (i != -1) {
            C55226Rcr c55226Rcr = pmy.A02;
            if (i < c55226Rcr.size()) {
                Object obj = pmy.A01;
                int i2 = pmy.A00;
                Object[] objArr = c55226Rcr.A04;
                objArr.getClass();
                if (AbstractC53271Q9x.A00(obj, objArr[i2])) {
                    return;
                }
            }
        }
        pmy.A00 = C55226Rcr.A00(pmy.A02, pmy.A01);
    }
}
