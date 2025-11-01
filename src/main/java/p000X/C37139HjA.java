package p000X;

import android.R;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.StateSet;

/* renamed from: X.HjA */
/* loaded from: classes8.dex */
public final class C37139HjA extends StateListDrawable {
    public static final int[] A00;
    public static final int[] A01;
    public static final int[] A02;
    public static final int[] A03;

    static {
        int[] iArrA1Z = AbstractC36435HSq.A1Z();
        // fill-array-data instruction
        iArrA1Z[0] = 16842911;
        iArrA1Z[1] = 16842912;
        A00 = iArrA1Z;
        A03 = new int[]{R.attr.state_selected};
        A02 = new int[]{R.attr.state_pressed};
        A01 = new int[]{R.attr.state_enabled};
    }

    public C37139HjA(Drawable drawable, Drawable drawable2) {
        if (drawable == null || drawable2 == null) {
            throw C18O.A0S("Given null ", drawable == null ? "outline" : "filled", " drawable");
        }
        addState(A00, drawable2);
        addState(A03, drawable2);
        addState(A02, drawable2);
        addState(A01, drawable);
        addState(StateSet.NOTHING, drawable);
        setBounds(0, 0, Math.max(drawable2.getIntrinsicWidth(), drawable.getIntrinsicWidth()), Math.max(drawable2.getIntrinsicHeight(), drawable.getIntrinsicHeight()));
    }
}
