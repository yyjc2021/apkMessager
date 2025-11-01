package p000X;

/* loaded from: classes7.dex */
public final class ED1 implements Runnable {
    public static final String __redex_internal_original_name = "FxFbFetaUserInfoHelper$clearFetaUserInfoFromDisk$1";
    public final /* synthetic */ ED0 A00;

    public ED1(ED0 ed0) {
        this.A00 = ed0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ED0 ed0 = this.A00;
        C273418w.A0G(ed0.A05);
        C48c c48cEdit = C18P.A0W().edit();
        c48cEdit.Cph(ED2.A00());
        c48cEdit.Cph(ED2.A01());
        c48cEdit.commit();
        ECH.A18(ed0.A02).submit(new RunnableC30206ECz(ed0));
    }
}
