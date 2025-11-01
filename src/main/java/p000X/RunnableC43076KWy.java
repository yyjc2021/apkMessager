package p000X;

import android.view.animation.Interpolator;
import androidx.lifecycle.Lifecycle;

/* renamed from: X.KWy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public final class RunnableC43076KWy implements Runnable {
    public static final String __redex_internal_original_name = "DefaultSelfieCaptureOverlayFragment$setHintMessageDefault$1";
    public final /* synthetic */ EnumC39886IwV A00;
    public final /* synthetic */ C39024Iew A01;
    public final /* synthetic */ Integer A02;

    public RunnableC43076KWy(EnumC39886IwV enumC39886IwV, C39024Iew c39024Iew, Integer num) {
        this.A01 = c39024Iew;
        this.A00 = enumC39886IwV;
        this.A02 = num;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C39024Iew c39024Iew = this.A01;
        if (c39024Iew.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
            Interpolator interpolator = C39024Iew.A0N;
            if (c39024Iew.A0E) {
                C39024Iew.A03(this.A00, c39024Iew, this.A02);
            }
        }
    }
}
