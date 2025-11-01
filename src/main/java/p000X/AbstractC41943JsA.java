package p000X;

import android.R;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.StateListDrawable;
import redex.C$StoreFenceHelper;

/* renamed from: X.JsA, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC41943JsA {
    public static final AnonymousClass277[] A00 = {AnonymousClass277.START, AnonymousClass277.TOP, AnonymousClass277.END, AnonymousClass277.BOTTOM};

    public static Drawable A00(Drawable drawable, int[] iArr, int i, int i2) {
        C37128Hiz c37128Hiz;
        if (iArr == null || (iArr[0] <= 0 && iArr[1] <= 0 && iArr[2] <= 0 && iArr[3] <= 0)) {
            c37128Hiz = null;
        } else {
            c37128Hiz = new C37128Hiz();
            Paint paintA0V = AbstractC36435HSq.A0V(5);
            c37128Hiz.A01 = paintA0V;
            c37128Hiz.A03 = new Path[]{AbstractC36435HSq.A0W(), AbstractC36435HSq.A0W(), AbstractC36435HSq.A0W(), AbstractC36435HSq.A0W()};
            paintA0V.setColor(i);
            c37128Hiz.A02 = iArr;
            c37128Hiz.A00 = i2;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        }
        if (drawable == null) {
            if (c37128Hiz != null) {
                return c37128Hiz;
            }
            return null;
        }
        if (c37128Hiz == null) {
            return drawable;
        }
        Drawable[] drawableArr = {drawable, c37128Hiz};
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        IXF ixf = new IXF();
        ((AbstractC37117Hio) ixf).A00 = layerDrawable;
        ixf.A00 = drawableArr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ixf;
    }

    public static Drawable A01(int[] iArr, int i, int i2, int i3) {
        IXG ixg;
        if (i != 0) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, AbstractC22352AkD.A06(i));
            ixg = new IXG();
            ((AbstractC37117Hio) ixg).A00 = stateListDrawable;
            ixg.A00 = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        } else {
            ixg = null;
        }
        return A00(ixg, iArr, i2, i3);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void A02(AbstractC88894Cm abstractC88894Cm, C41681s6 c41681s6, int[] iArr, int[] iArr2, int[] iArr3) {
        if (iArr2[0] == 0 && iArr2[1] == 0 && iArr2[2] == 0 && iArr2[3] == 0) {
            return;
        }
        C1287564u c1287564uA0K = AbstractC22356AkH.A0K(c41681s6, 0);
        int i = 0;
        boolean z = true;
        int i2 = -1;
        do {
            AnonymousClass277 anonymousClass277 = A00[i];
            int i3 = iArr2[i];
            if (i3 != Integer.MIN_VALUE) {
                int i4 = iArr[i];
                if (i2 == -1) {
                    i2 = i3;
                }
                if (z) {
                    z = i3 == i2;
                    c1287564uA0K.A08(anonymousClass277, i4);
                    c1287564uA0K.A0A(anonymousClass277, i3);
                }
            }
            i++;
        } while (i < 4);
        if (iArr3 != null && z) {
            c1287564uA0K.A06(0, iArr3[0]);
            c1287564uA0K.A06(1, iArr3[1]);
            c1287564uA0K.A06(3, iArr3[3]);
            c1287564uA0K.A06(2, iArr3[2]);
        }
        abstractC88894Cm.A1U(c1287564uA0K.A01());
    }
}
