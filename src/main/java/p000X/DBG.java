package p000X;

import android.animation.TimeAnimator;

/* loaded from: classes6.dex */
public final class DBG implements TimeAnimator.TimeListener {
    public final /* synthetic */ C45441zC A00;

    public DBG(C45441zC c45441zC) {
        this.A00 = c45441zC;
    }

    @Override // android.animation.TimeAnimator.TimeListener
    public final void onTimeUpdate(TimeAnimator timeAnimator, long j, long j2) {
        float f = (j % 500) / 500;
        AbstractC22354AkF.A1M(this.A00, (((double) ((float) ((j % 1000) / 1000))) >= 0.5d ? 8.0f - (f * 16.0f) : (f * 16.0f) + 352.0f) % 360.0f);
    }
}
