package p000X;

/* renamed from: X.ATo, reason: case insensitive filesystem */
/* loaded from: classes5.dex */
public final class RunnableC21616ATo implements Runnable {
    public static final String __redex_internal_original_name = "ModeratorControlsStateSyncTopicManager$onNewState$1";
    public final /* synthetic */ C8MN A00;
    public final /* synthetic */ Boolean A01;
    public final /* synthetic */ String A02;

    public RunnableC21616ATo(C8MN c8mn, Boolean bool, String str) {
        this.A02 = str;
        this.A01 = bool;
        this.A00 = c8mn;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C80023nd c80023ndA0u;
        String str = this.A02;
        C80113nm c80113nmA02 = AbstractC79973nY.A02(str);
        if (this.A01.booleanValue() || (c80023ndA0u = AbstractC165607oQ.A0u(c80113nmA02)) == null || !C8JG.A00(c80023ndA0u).A00()) {
            return;
        }
        ((C8GT) C273418w.A0D(this.A00.A0B)).A04(str, C0RG.A0j);
    }
}
