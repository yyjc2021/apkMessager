package p000X;

import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import redex.C$StoreFenceHelper;

/* renamed from: X.Jo7, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41814Jo7 {
    public static final Drawable A00(Resources resources, int i) {
        try {
            return resources.getDrawable(i);
        } catch (Resources.NotFoundException e) {
            AbstractC17300kB.A08("KImageOptions", AbstractC10760Rg.A0V("Drawable not found in Resources ", i), e);
            return null;
        }
    }

    public static final AbstractC40272J7r A01(Resources resources, Drawable drawable, Integer num, int i) throws Resources.NotFoundException {
        int iIntValue;
        if (drawable != null) {
            return A02(drawable);
        }
        if (i != 0) {
            TypedValue typedValueA0g = AbstractC36435HSq.A0g();
            resources.getValue(i, typedValueA0g, true);
            int i2 = typedValueA0g.type;
            if (i2 < 28 || i2 > 31) {
                return A02(A00(resources, i));
            }
            iIntValue = typedValueA0g.data;
        } else {
            if (num == null) {
                return null;
            }
            iIntValue = num.intValue();
        }
        C37950I1u c37950I1u = new C37950I1u();
        c37950I1u.A00 = iIntValue;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37950I1u;
    }

    public static final AbstractC40272J7r A02(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (!(drawable instanceof ColorDrawable)) {
            return new C37952I1w(drawable, false);
        }
        int color = ((ColorDrawable) drawable).getColor();
        C37950I1u c37950I1u = new C37950I1u();
        c37950I1u.A00 = color;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c37950I1u;
    }
}
