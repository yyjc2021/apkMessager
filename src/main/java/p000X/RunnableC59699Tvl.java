package p000X;

/* renamed from: X.Tvl, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public final class RunnableC59699Tvl implements Runnable {
    public static final String __redex_internal_original_name = "AnrTimer$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ long A01;
    public final /* synthetic */ boolean A02;

    public RunnableC59699Tvl(long j, int i, boolean z) {
        this.A00 = i;
        this.A01 = j;
        this.A02 = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        C157897ao c157897ao = C157897ao.A09;
        int i = this.A00;
        long j = this.A01;
        boolean z = this.A02;
        if (c157897ao.A05) {
            return;
        }
        synchronized (c157897ao) {
            c157897ao.A03 = Thread.currentThread();
            C157157Yo[] c157157YoArr = new C157157Yo[10];
            c157897ao.A07 = c157157YoArr;
            int i2 = 0;
            do {
                c157157YoArr[i2] = new C157157Yo();
                i2++;
            } while (i2 < 10);
            c157897ao.A05 = true;
            if (i > 0) {
                c157897ao.A08 = new C7Rg[i];
                c157897ao.A02 = j;
                c157897ao.A01 = i - 1;
                c157897ao.A04 = z;
            }
        }
    }
}
