package p000X;

/* renamed from: X.HDg, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36064HDg implements Runnable {
    public static final String __redex_internal_original_name = "FxMsgrFetaUserInfoHelper$saveFetaUserInfo$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ C36264HLp A02;

    public RunnableC36064HDg(C36264HLp c36264HLp, int i, long j) {
        this.A02 = c36264HLp;
        this.A00 = i;
        this.A01 = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C273418w.A0G(this.A02.A05);
        int i = this.A00;
        long j = this.A01;
        C48c c48cEdit = C18P.A0W().edit();
        c48cEdit.Ck8(ED2.A00(), i);
        c48cEdit.CkB(ED2.A01(), j);
        c48cEdit.commit();
    }
}
