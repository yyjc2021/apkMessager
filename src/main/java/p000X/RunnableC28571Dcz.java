package p000X;

/* renamed from: X.Dcz, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28571Dcz implements Runnable {
    public static final String __redex_internal_original_name = "SelectAvatarImageFragment$showCancelDialog$1";
    public final /* synthetic */ B5Y A00;

    public RunnableC28571Dcz(B5Y b5y) {
        this.A00 = b5y;
    }

    @Override // java.lang.Runnable
    public final void run() {
        B5Y b5y = this.A00;
        if (C18N.A1X(C34781ei.A03(AbstractC22357AkI.A0P(b5y.A08), b5y.A0D.getValue()), 72341650292088222L)) {
            DialogInterfaceC37358Hog dialogInterfaceC37358HogA0L = b5y.A00;
            if (dialogInterfaceC37358HogA0L == null) {
                C23061AwO c23061AwOA0V = AbstractC22355AkG.A0V(b5y, AbstractC22358AkJ.A0l());
                c23061AwOA0V.A0P(b5y.getString(2132023713));
                c23061AwOA0V.A0J(b5y.getString(2132023712));
                DDF.A01(c23061AwOA0V, b5y.getString(2132023711), b5y, 1);
                DDF.A00(c23061AwOA0V, b5y.getString(2132023710), b5y, 2);
                dialogInterfaceC37358HogA0L = c23061AwOA0V.A0L();
                b5y.A00 = dialogInterfaceC37358HogA0L;
            }
            dialogInterfaceC37358HogA0L.show();
        }
    }
}
