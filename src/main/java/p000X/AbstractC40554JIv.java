package p000X;

import android.os.Build;
import android.view.ViewGroup;

/* renamed from: X.JIv, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40554JIv {
    public static boolean A00 = true;

    public static final void A00(ViewGroup viewGroup, boolean z) {
        C24750yX.A0G(viewGroup, 0);
        if (Build.VERSION.SDK_INT >= 29) {
            viewGroup.suppressLayout(z);
            return;
        }
        if (A00) {
            try {
                viewGroup.suppressLayout(z);
            } catch (NoSuchMethodError e) {
                AbstractC19000nL.A04("ViewGroupUtils", "Hidden suppressLayout method not available", e);
                A00 = false;
            }
        }
    }
}
