package p000X;

import android.content.Context;
import android.graphics.Paint;
import com.facebook.mig.scheme.interfaces.MigColorScheme;

/* renamed from: X.3qf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public abstract class AbstractC81663qf {
    public static final C2O6 A00 = new C2O6(855638016, 0);

    public static final void A00(Context context, Paint paint, MigColorScheme migColorScheme) {
        C24750yX.A0G(paint, 0);
        C24750yX.A0G(migColorScheme, 2);
        paint.setShadowLayer(C0CS.A00(context, 2.0f), C0CS.A00(context, 0.0f), C0CS.A00(context, 1.0f), migColorScheme.CsG(A00));
    }
}
