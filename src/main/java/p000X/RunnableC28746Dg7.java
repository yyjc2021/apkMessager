package p000X;

/* renamed from: X.Dg7, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class RunnableC28746Dg7 implements Runnable {
    public static final String __redex_internal_original_name = "SavedRepliesCreationComponentBinder$deleteExistingSavedReply$callback$1$onFailure$1";
    public final /* synthetic */ C27854DAh A00;
    public final /* synthetic */ Throwable A01;

    public RunnableC28746Dg7(C27854DAh c27854DAh, Throwable th) {
        this.A00 = c27854DAh;
        this.A01 = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C27854DAh c27854DAh = this.A00;
        C27854DAh.A01(c27854DAh);
        C27854DAh.A04(c27854DAh, this.A01);
    }
}
