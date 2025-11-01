package p000X;

import android.animation.TimeAnimator;

/* loaded from: classes6.dex */
public final class DBH implements TimeAnimator.TimeListener {
    public final /* synthetic */ C45441zC A00;

    public DBH(C45441zC c45441zC) {
        this.A00 = c45441zC;
    }

    @Override // android.animation.TimeAnimator.TimeListener
    public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
        float f = j;
        float f2 = (f % 1000.0f) / 1000.0f;
        float f3 = 16.0f * ((f % 500.0f) / 500.0f);
        float f4 = (f3 + 352.0f) % 360.0f;
        if (f2 >= 0.5d) {
            f4 = (8.0f - f3) % 360.0f;
        }
        AbstractC22354AkF.A1M(this.A00, f4);
    }
}
