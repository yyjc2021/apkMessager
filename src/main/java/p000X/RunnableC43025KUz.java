package p000X;

/* renamed from: X.KUz, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43025KUz implements Runnable {
    public static final String __redex_internal_original_name = "NTGroupAction$1";
    public final /* synthetic */ C38875Ibh A00;
    public final /* synthetic */ AbstractC41993JtO[] A01;

    public RunnableC43025KUz(C38875Ibh c38875Ibh, AbstractC41993JtO[] abstractC41993JtOArr) {
        this.A00 = c38875Ibh;
        this.A01 = abstractC41993JtOArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (AbstractC41993JtO abstractC41993JtO : this.A01) {
            abstractC41993JtO.A06();
        }
    }
}
