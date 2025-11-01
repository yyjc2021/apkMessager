package p000X;

/* renamed from: X.Tvn */
/* loaded from: classes11.dex */
public final class RunnableC59701Tvn implements Runnable {
    public static final String __redex_internal_original_name = "StashUtilizationListener$onInsert$1";
    public final /* synthetic */ TBD A00;
    public final /* synthetic */ C59173Tjb A01;
    public final /* synthetic */ String A02;

    public RunnableC59701Tvn(TBD tbd, C59173Tjb c59173Tjb, String str) {
        this.A00 = tbd;
        this.A02 = str;
        this.A01 = c59173Tjb;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TBD tbd = this.A00;
        String str = this.A02;
        long itemSizeBytes = tbd.A00.getItemSizeBytes(str);
        if (itemSizeBytes > 0) {
            this.A01.Bz6(str, C0RG.A0N, String.valueOf(itemSizeBytes));
        }
    }
}
