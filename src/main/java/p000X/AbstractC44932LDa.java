package p000X;

import android.os.Build;
import android.view.Window;

/* renamed from: X.LDa, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC44932LDa {
    public static final void A00(Window window, Integer num) {
        int iIntValue = num.intValue();
        int i = 32;
        if (iIntValue != 2) {
            i = 48;
            if (iIntValue != 3 && Build.VERSION.SDK_INT <= 29) {
                i = 16;
            }
        }
        window.setSoftInputMode(i);
    }
}
