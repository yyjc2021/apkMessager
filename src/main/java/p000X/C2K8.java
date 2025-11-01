package p000X;

import android.graphics.drawable.Drawable;
import android.view.View;

/* renamed from: X.2K8, reason: invalid class name */
/* loaded from: classes2.dex */
public abstract class C2K8 {
    public static final void A00(Drawable drawable, View view, int i) {
        C24750yX.A0G(view, 0);
        C24750yX.A0G(drawable, 1);
        if (((i & 32) == 32 || (i & 1) == 1) && drawable.isStateful()) {
            drawable.setState(view.getDrawableState());
        }
    }

    public static final void A01(C0AF c0af, C0AF c0af2, int i) {
        C24750yX.A0G(c0af, 1);
        if (c0af2 == null || AbstractC07690Bw.A00(c0af2, i) == null) {
            c0af.A07(i);
        } else {
            c0af2.A07(i);
        }
    }
}
