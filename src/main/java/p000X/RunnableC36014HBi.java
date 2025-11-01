package p000X;

/* renamed from: X.HBi, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36014HBi implements Runnable {
    public static final String __redex_internal_original_name = "ArchivedChatsBadgeController$badgeCountUpdaterCallback$1$onCompletion$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C124135su A01;

    public RunnableC36014HBi(C124135su c124135su, int i) {
        this.A01 = c124135su;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.A01.A05(new C42271tO(this.A00, "RED_WITH_TEXT"));
    }
}
