package p000X;

/* renamed from: X.H9s, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC35972H9s implements Runnable {
    public static final String __redex_internal_original_name = "FxMsgrFetaUserInfoHelper$clearFetaUserInfoFromDisk$1";
    public final /* synthetic */ C36264HLp A00;

    public RunnableC35972H9s(C36264HLp c36264HLp) {
        this.A00 = c36264HLp;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C36264HLp c36264HLp = this.A00;
        C273418w.A0G(c36264HLp.A05);
        C48c c48cEdit = C18P.A0W().edit();
        c48cEdit.Cph(ED2.A00());
        c48cEdit.Cph(ED2.A01());
        c48cEdit.commit();
        ECH.A18(c36264HLp.A02).submit(new RunnableC35973H9t(c36264HLp));
    }
}
