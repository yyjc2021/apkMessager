package p000X;

import android.os.Build;
import android.view.View;

/* loaded from: classes11.dex */
public class S8z extends S90 {
    public static boolean A00 = true;

    @Override // p000X.AbstractC57338Slc
    public void A05(View view, int i) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT == 28) {
            super.A05(view, i);
        } else if (A00) {
            try {
                AbstractC57438SnI.A00(view, i);
            } catch (NoSuchMethodError unused) {
                A00 = false;
            }
        }
    }
}
