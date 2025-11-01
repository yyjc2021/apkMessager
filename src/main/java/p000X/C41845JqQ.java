package p000X;

import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;

/* renamed from: X.JqQ */
/* loaded from: classes8.dex */
public final class C41845JqQ {
    public static final Interpolator A01 = new PathInterpolator(0.3f, 0.1f, 0.0f, 1.0f);
    public final C273418w A00 = C273318u.A00(67906);

    public static final C62G A00(C41845JqQ c41845JqQ, float f) {
        C62G c62g = new C62G();
        C0M4 c0m4 = c41845JqQ.A00.A00;
        c62g.A03(AbstractC36435HSq.A06((MobileConfigUnsafeContext) C1CO.A09(c0m4), 37159683382903232L));
        c62g.A02(AbstractC36435HSq.A06((MobileConfigUnsafeContext) C1CO.A09(c0m4), 37159683382968769L));
        c62g.A02 = f;
        return c62g;
    }
}
