package p000X;

import android.view.View;
import redex.C$StoreFenceHelper;

/* renamed from: X.Mef, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47232Mef {
    public static final C27334Css A00(View.OnClickListener onClickListener, CharSequence charSequence) {
        C24750yX.A0G(charSequence, 0);
        C27334Css c27334Css = new C27334Css();
        c27334Css.A04 = charSequence;
        c27334Css.A01 = onClickListener;
        c27334Css.A05 = true;
        c27334Css.A02 = null;
        c27334Css.A03 = null;
        c27334Css.A00 = Integer.MIN_VALUE;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c27334Css;
    }
}
