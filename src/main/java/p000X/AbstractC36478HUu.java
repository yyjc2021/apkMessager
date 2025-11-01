package p000X;

import android.view.View;
import android.view.ViewGroup;

/* renamed from: X.HUu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC36478HUu {
    public static void A00(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(i, i2);
        } else {
            if (layoutParams.width == i && layoutParams.height == i2) {
                return;
            }
            layoutParams.width = i;
            layoutParams.height = i2;
        }
        view.setLayoutParams(layoutParams);
    }
}
