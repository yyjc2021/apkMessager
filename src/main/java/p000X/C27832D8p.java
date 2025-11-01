package p000X;

import android.view.View;
import com.facebook.orca.R;
import dalvik.annotation.optimization.NeverInline;
import java.util.HashMap;

/* renamed from: X.D8p, reason: case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C27832D8p {
    public P45 A00;
    public final HashMap A01 = AnonymousClass001.A0w();

    @NeverInline
    public C27832D8p() {
    }

    public static final Integer A00(View view) {
        HTZ htz;
        Object tag = view.getTag(R.id._name_removed__res_0x7f0b007d);
        if (!(tag instanceof HTZ) || (htz = (HTZ) tag) == null) {
            return null;
        }
        return Integer.valueOf(htz.A04);
    }

    public static final void A01(View view, C27832D8p c27832D8p) {
        CUw cUw;
        Integer numA00 = A00(view);
        if (numA00 == null || (cUw = (CUw) c27832D8p.A01.get(numA00)) == null || cUw.A05) {
            return;
        }
        view.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserverOnPreDrawListenerC27933DFg(view, cUw, 1));
    }

    public final void A02(View view) {
        CUw cUw;
        Integer numA00 = A00(view);
        if (numA00 == null || (cUw = (CUw) this.A01.get(numA00)) == null) {
            return;
        }
        cUw.A02 = view.getTranslationX();
        cUw.A03 = view.getTranslationY();
        cUw.A01 = view.getScaleX();
        cUw.A00 = view.getRotation();
    }
}
