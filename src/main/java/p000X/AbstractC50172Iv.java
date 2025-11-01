package p000X;

import android.R;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.util.StateSet;
import com.facebook.mig.scheme.interfaces.MigColorScheme;
import java.util.Arrays;
import kotlin.Deprecated;

/* renamed from: X.2Iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public abstract class AbstractC50172Iv {
    public static final int[] A00;
    public static final int[] A01;
    public static final int[] A02;
    public static final int[][] A03;
    public static final Rect A04;
    public static final RectF A05;
    public static final U9Q A06;

    static {
        int[] iArr = {R.attr.state_enabled};
        A01 = iArr;
        A00 = new int[]{-16842910};
        int[] iArr2 = StateSet.WILD_CARD;
        C24750yX.A0D(iArr2);
        A02 = iArr2;
        A03 = new int[][]{iArr};
        A06 = EnumC41021qm.A0C;
        A04 = new Rect(0, 0, 0, 0);
        A05 = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    }

    @Deprecated(message = "Use createEnabledClearBackground(colorScheme, cornerRadiusPx).")
    public static final Drawable A00(int i) {
        return A03(0.0f, 0, i);
    }

    public static final Drawable A01(U9Q u9q, MigColorScheme migColorScheme, float f) {
        C24750yX.A0G(migColorScheme, 0);
        C24750yX.A0G(u9q, 2);
        return A03(f, migColorScheme.CsG(u9q), migColorScheme.CsG(EnumC41021qm.A0C));
    }

    public static final Drawable A02(MigColorScheme migColorScheme, float f) {
        C24750yX.A0G(migColorScheme, 0);
        return A03(f, 0, migColorScheme.CsG(A06));
    }

    @Deprecated(message = "Use createEnabledBackground(colorScheme, cornerRadiusPx, normalColor).")
    public static final RippleDrawable A03(float f, int i, int i2) {
        return AbstractC50182Iw.A00(A05(f, i), A05(f, -1), i2);
    }

    @Deprecated(message = "Use createEnabledBackground(colorScheme, cornerRadiusPx, normalColor, disabledColor).")
    public static final RippleDrawable A04(float f, int i, int i2, int i3) {
        C133596Pk c133596Pk = new C133596Pk();
        ShapeDrawable shapeDrawableA05 = A05(f, i);
        c133596Pk.A01(shapeDrawableA05, Integer.valueOf(i3), A00);
        int[] iArr = A01;
        Integer numValueOf = Integer.valueOf(i);
        c133596Pk.A01(shapeDrawableA05, numValueOf, iArr);
        c133596Pk.A01(shapeDrawableA05, numValueOf, A02);
        return AbstractC50182Iw.A00(c133596Pk, A05(f, -1), i2);
    }

    public static final ShapeDrawable A05(float f, int i) {
        float[] fArr = new float[8];
        Arrays.fill(fArr, f);
        return A06(fArr, i);
    }

    public static final ShapeDrawable A06(float[] fArr, int i) {
        C24750yX.A0G(fArr, 1);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(fArr, A05, null));
        shapeDrawable.setPadding(A04);
        shapeDrawable.mutate();
        shapeDrawable.setColorFilter(i, PorterDuff.Mode.SRC_IN);
        return shapeDrawable;
    }
}
