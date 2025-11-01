package p000X;

/* renamed from: X.Tur, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59661Tur implements Runnable {
    public static final String __redex_internal_original_name = "HomeDrawerFragmentBase$invalidateDrawerContents$1";
    public final /* synthetic */ C1CI A00;
    public final /* synthetic */ AbstractC140106h3 A01;

    public RunnableC59661Tur(C1CI c1ci, AbstractC140106h3 abstractC140106h3) {
        this.A01 = abstractC140106h3;
        this.A00 = c1ci;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AbstractC140106h3 abstractC140106h3 = this.A01;
        if (abstractC140106h3.A0H && abstractC140106h3.A1j()) {
            C1CI c1ci = this.A00;
            Runnable runnable = abstractC140106h3.A0D;
            if (runnable != null) {
                c1ci.A05(runnable);
                Runnable runnable2 = abstractC140106h3.A0D;
                if (runnable2 != null) {
                    c1ci.A04(runnable2);
                    return;
                }
            }
            C24750yX.A0O("refreshFoldersUpdateContentRunnable");
            throw C0RU.createAndThrow();
        }
    }
}
