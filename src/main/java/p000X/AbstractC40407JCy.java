package p000X;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;

/* renamed from: X.JCy, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40407JCy {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void A00(Drawable drawable, float f) {
        drawable.setLevel(C09670Ly.A01(f * 10000.0f));
        boolean zA1Z = AbstractC36437HSs.A1Z(drawable.getLevel(), 9990);
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (zA1Z) {
                animatable.start();
            } else {
                animatable.stop();
            }
        }
    }
}
