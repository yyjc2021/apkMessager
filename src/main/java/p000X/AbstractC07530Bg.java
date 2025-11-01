package p000X;

import android.widget.TextView;

/* renamed from: X.0Bg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC07530Bg {
    public static final InterfaceC90634Ku A00(TextView textView) {
        return A01(textView);
    }

    public static final InterfaceC90634Ku A01(TextView textView) {
        int textDirection = textView.getTextDirection();
        if (textDirection != 1) {
            if (textDirection == 2) {
                return AbstractC43861wL.A00;
            }
            if (textDirection == 3) {
                return AbstractC43861wL.A04;
            }
            if (textDirection == 4) {
                return AbstractC43861wL.A05;
            }
            if (textDirection == 5) {
                return AbstractC43861wL.A03;
            }
        } else if (textView.getLayoutDirection() == 1) {
            return AbstractC43861wL.A02;
        }
        return AbstractC43861wL.A01;
    }
}
