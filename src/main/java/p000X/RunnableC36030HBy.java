package p000X;

/* renamed from: X.HBy, reason: case insensitive filesystem */
/* loaded from: classes7.dex */
public final class RunnableC36030HBy implements Runnable {
    public static final String __redex_internal_original_name = "DailyTimeLimitManager$startScreenTimeCountdown$runnable$1";
    public final /* synthetic */ int A00;
    public final /* synthetic */ C95174cw A01;

    public RunnableC36030HBy(C95174cw c95174cw, int i) {
        this.A01 = c95174cw;
        this.A00 = i;
    }

    @Override // java.lang.Runnable
    public void run() {
        C95174cw c95174cw = this.A01;
        int i = c95174cw.A00 + 10;
        c95174cw.A00 = i;
        int i2 = this.A00;
        if (i >= i2) {
            C95174cw.A00(c95174cw);
            c95174cw.A01.removeCallbacksAndMessages(null);
            c95174cw.A07 = false;
        } else {
            int i3 = i2 - i;
            if (i3 <= 600) {
                C95174cw.A02(c95174cw, i3);
            }
            c95174cw.A01.postDelayed(this, 10000L);
        }
    }
}
