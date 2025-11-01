package p000X;

/* renamed from: X.HAn, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC35993HAn implements Runnable {
    public static final String __redex_internal_original_name = "MessagingTabbedSearchFragment$ensureNullStateLoaderStarted$1";
    public final /* synthetic */ C30229EEa A00;

    public RunnableC35993HAn(C30229EEa c30229EEa) {
        this.A00 = c30229EEa;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int iA08;
        C30229EEa c30229EEa = this.A00;
        if (c30229EEa.getContext() != null) {
            C180958fI c180958fI = (C180958fI) AbstractC272018e.A05(101073);
            if (c30229EEa.A05 != null) {
                C33903Fxs c33903FxsA1a = c30229EEa.A1a();
                C30229EEa.A02(c30229EEa);
                int i = C18N.A1X(C1CO.A03(), 72343814953576652L) ? 10 : 8;
                if (c30229EEa.A1I) {
                    iA08 = 0;
                } else {
                    C30229EEa.A02(c30229EEa);
                    iA08 = C18N.A08(C1CO.A03(), 72624864728516317L);
                }
                Integer numValueOf = Integer.valueOf(c30229EEa.A18.A0u() ? 3 : 0);
                boolean zA02 = c180958fI.A02();
                FN5 fn5 = FN5.A0Q;
                C30229EEa.A02(c30229EEa);
                C34222GDf c34222GDf = new C34222GDf(fn5, null, numValueOf, i, iA08, C18N.A1X(C1CO.A03(), 72343814953642189L), zA02);
                int iA1X = c30229EEa.A1X();
                C30415EMd c30415EMd = c33903FxsA1a.A00;
                c30415EMd.A00 = iA1X;
                c30415EMd.A0E(c34222GDf);
            }
        }
    }
}
