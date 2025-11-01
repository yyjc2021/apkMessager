package p000X;

import android.graphics.drawable.Drawable;

/* renamed from: X.5Lf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC111625Lf {
    public static final int A00(int i, int i2) {
        if (i2 == 255) {
            return i;
        }
        if (i2 == 0) {
            return i & 16777215;
        }
        return (i & 16777215) | ((((i >>> 24) * (i2 + (i2 >> 7))) >> 8) << 24);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A01(Drawable.Callback callback, Drawable drawable, InterfaceC44418KwM interfaceC44418KwM) {
        InterfaceC162117iD interfaceC162117iD;
        if (drawable != 0) {
            drawable.setCallback(callback);
            if (!(drawable instanceof InterfaceC162117iD) || (interfaceC162117iD = (InterfaceC162117iD) drawable) == null) {
                return;
            }
            interfaceC162117iD.D5k(interfaceC44418KwM);
        }
    }

    public static final void A02(Drawable drawable, Drawable drawable2) {
        if (drawable == null || drawable == drawable2) {
            return;
        }
        drawable.setBounds(drawable2.getBounds());
        drawable.setChangingConfigurations(drawable2.getChangingConfigurations());
        drawable.setLevel(drawable2.getLevel());
        drawable.setVisible(drawable2.isVisible(), false);
        drawable.setState(drawable2.getState());
    }
}
