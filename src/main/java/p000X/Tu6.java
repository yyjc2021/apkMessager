package p000X;

import android.animation.ValueAnimator;

/* loaded from: classes11.dex */
public final class Tu6 implements Runnable {
    public static final String __redex_internal_original_name = "HeartsDecorationView$deferredDetachRunnable$1";
    public final /* synthetic */ C56359S3c A00;

    public Tu6(C56359S3c c56359S3c) {
        this.A00 = c56359S3c;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C56359S3c c56359S3c = this.A00;
        c56359S3c.A07 = true;
        c56359S3c.A03 = null;
        for (C57222Sj8 c57222Sj8 : c56359S3c.A06) {
            c57222Sj8.A09.cancel();
            ValueAnimator valueAnimator = c57222Sj8.A08;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            c57222Sj8.A0D = null;
        }
        c56359S3c.A01.removeCallbacksAndMessages(null);
    }
}
