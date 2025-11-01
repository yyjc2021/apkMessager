package p000X;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.os.Handler;
import android.util.Property;
import android.view.animation.Interpolator;

/* renamed from: X.QJg, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C53481QJg {
    public Context A00;
    public Handler A01;
    public R2L A02;
    public InterfaceC55915RsI A03;

    public static final void A00(C53481QJg c53481QJg) {
        c53481QJg.A02.A08();
        C39024Iew c39024Iew = c53481QJg.A03.B25().A00;
        Interpolator interpolator = C39024Iew.A0N;
        C37236Hl2 c37236Hl2 = c39024Iew.A0B;
        if (c37236Hl2 != null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(c37236Hl2, (Property<C37236Hl2, Float>) C37236Hl2.A0E, 0.0f, 1.0f);
            objectAnimatorOfFloat.setDuration(4000L);
            C0ID.A00(objectAnimatorOfFloat);
        }
        c53481QJg.A01.postDelayed(new RNH(c53481QJg), 4000L);
    }
}
