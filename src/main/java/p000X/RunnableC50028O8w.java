package p000X;

/* renamed from: X.O8w, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public final class RunnableC50028O8w implements Runnable {
    public static final String __redex_internal_original_name = "ScreencastController$updateProgressRunnable$1";
    public final /* synthetic */ NOJ A00;

    public RunnableC50028O8w(NOJ noj) {
        this.A00 = noj;
    }

    @Override // java.lang.Runnable
    public void run() {
        NOJ noj = this.A00;
        C47846MpH c47846MpH = noj.A03;
        if (c47846MpH != null) {
            Long l = noj.A07;
            float fNow = 0.0f;
            if (l != null) {
                long jLongValue = l.longValue();
                Long l2 = noj.A06;
                if (l2 != null) {
                    long jLongValue2 = l2.longValue();
                    if (jLongValue != 0 && jLongValue2 != 0) {
                        fNow = (noj.A0C.now() - jLongValue) / jLongValue2;
                        if (fNow > 1.0f) {
                            fNow = 1.0f;
                        }
                    }
                }
            }
            c47846MpH.A00.A03(Float.valueOf(fNow));
        }
        noj.A0A.postDelayed(this, 10L);
    }
}
