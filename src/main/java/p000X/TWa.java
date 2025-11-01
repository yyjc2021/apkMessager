package p000X;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import androidx.compose.runtime.MutableState;
import redex.C$StoreFenceHelper;

/* loaded from: classes11.dex */
public final class TWa implements Drawable.Callback {
    public final /* synthetic */ S6i A00;

    public TWa(S6i s6i) {
        this.A00 = s6i;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        S6i s6i = this.A00;
        MutableState mutableState = s6i.A01;
        mutableState.D60(Integer.valueOf(AnonymousClass001.A01(mutableState.getValue()) + 1));
        Drawable drawable2 = s6i.A00;
        C0K4 c0k4 = TK9.A00;
        long jA0Q = (drawable2.getIntrinsicWidth() < 0 || drawable2.getIntrinsicHeight() < 0) ? 9205357640488583168L : AbstractC56226RyZ.A0Q(drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
        MutableState mutableState2 = s6i.A02;
        TMv tMv = new TMv();
        tMv.A00 = jA0Q;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        mutableState2.D60(tMv);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        C24750yX.A0G(runnable, 1);
        ((Handler) TK9.A00.getValue()).postAtTime(runnable, j);
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        C24750yX.A0G(runnable, 1);
        ((Handler) TK9.A00.getValue()).removeCallbacks(runnable);
    }
}
