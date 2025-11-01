package p000X;

/* loaded from: classes5.dex */
public final class ASQ implements Runnable {
    public static final String __redex_internal_original_name = "OrcaRsysCallUtils$unsubscribeFromStateSyncTopic$1";
    public final /* synthetic */ C8NR A00;
    public final /* synthetic */ String A01;

    public ASQ(C8NR c8nr, String str) {
        this.A00 = c8nr;
        this.A01 = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C8NR.A03(this.A00, this.A01);
    }
}
