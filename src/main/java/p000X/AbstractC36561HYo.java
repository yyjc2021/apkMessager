package p000X;

import android.R;
import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.facebook.orca.R$color.C01872;
import com.facebook.orca.R$drawable.C01903;
import redex.C$StoreFenceHelper;

/* renamed from: X.HYo */
/* loaded from: classes8.dex */
public abstract class AbstractC36561HYo {
    public static final int[] A00 = new int[0];
    public static final int[] A01 = {-16842910};
    public static final int[] A02 = {R.attr.state_pressed};

    public static final Drawable A00(Resources resources, int i, int i2) {
        C24750yX.A0G(resources, 0);
        C36562HYp c36562HYp = new C36562HYp(i, 0);
        C36562HYp c36562HYp2 = new C36562HYp(i2, 0);
        return A04(resources, null, c36562HYp, c36562HYp, c36562HYp, c36562HYp, c36562HYp2, c36562HYp2, c36562HYp2, c36562HYp2, true, false);
    }

    public static final Drawable A01(Resources resources, Drawable drawable, int i, boolean z) {
        C42596KDq c42596KDq = new C42596KDq();
        c42596KDq.A00 = drawable;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        C36562HYp c36562HYp = new C36562HYp(i, 0);
        Drawable drawableA03 = A03(resources, null, c42596KDq, c42596KDq, c42596KDq, c42596KDq, c36562HYp, c36562HYp, c36562HYp, c36562HYp, R.attr.state_selected, true, false, false, z);
        Drawable drawable2 = c42596KDq.A00;
        if (drawable2 != null) {
            A06(drawableA03, drawable2.getAlpha());
        }
        return drawableA03;
    }

    public static final Drawable A02(Resources resources, C45801zo c45801zo, InterfaceC44630Kzo interfaceC44630Kzo) {
        Drawable drawableA01 = AbstractC125515vV.A01(interfaceC44630Kzo.Akc(resources, c45801zo));
        if (drawableA01 instanceof BitmapDrawable) {
            ((BitmapDrawable) drawableA01).setGravity(17);
        } else if (drawableA01 instanceof C2FW) {
            ((AnonymousClass486) drawableA01).A05();
            return drawableA01;
        }
        return drawableA01;
    }

    public static final Drawable A03(Resources resources, C45801zo c45801zo, InterfaceC44630Kzo interfaceC44630Kzo, InterfaceC44630Kzo interfaceC44630Kzo2, InterfaceC44630Kzo interfaceC44630Kzo3, InterfaceC44630Kzo interfaceC44630Kzo4, InterfaceC44630Kzo interfaceC44630Kzo5, InterfaceC44630Kzo interfaceC44630Kzo6, InterfaceC44630Kzo interfaceC44630Kzo7, InterfaceC44630Kzo interfaceC44630Kzo8, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        LayerDrawable layerDrawable;
        LayerDrawable layerDrawable2;
        Drawable[] drawableArr;
        Drawable[] drawableArr2;
        Drawable drawableAkc = interfaceC44630Kzo.Akc(resources, c45801zo);
        Drawable drawableAkc2 = interfaceC44630Kzo2.Akc(resources, c45801zo);
        Drawable drawableAkc3 = interfaceC44630Kzo3.Akc(resources, c45801zo);
        Drawable drawableAkc4 = interfaceC44630Kzo4.Akc(resources, c45801zo);
        Drawable drawableA02 = A02(resources, c45801zo, interfaceC44630Kzo5);
        Drawable drawableA022 = A02(resources, c45801zo, interfaceC44630Kzo6);
        Drawable drawableA023 = A02(resources, c45801zo, interfaceC44630Kzo7);
        Drawable drawableA024 = A02(resources, c45801zo, interfaceC44630Kzo8);
        LayerDrawable layerDrawableA0F = AbstractC22358AkJ.A0F(drawableAkc, drawableA02);
        if (drawableAkc2 == null || drawableA022 == null) {
            layerDrawable = layerDrawableA0F;
        } else {
            if (z) {
                Drawable drawable = resources.getDrawable(C01903.rtc_gray_circle_transparent, null);
                if (drawable == null) {
                    throw AnonymousClass001.A0O();
                }
                drawableArr2 = new Drawable[]{drawableAkc2, drawableA022, drawable};
            } else {
                drawableArr2 = new Drawable[]{drawableAkc2, drawableA022};
            }
            layerDrawable = new LayerDrawable(drawableArr2);
        }
        LayerDrawable layerDrawableA0F2 = AbstractC22358AkJ.A0F(drawableAkc3, drawableA023);
        if (drawableAkc4 == null || drawableA024 == null) {
            layerDrawable2 = layerDrawable;
        } else {
            if (z) {
                Drawable drawable2 = resources.getDrawable(C01903.rtc_gray_circle_transparent, null);
                if (drawable2 == null) {
                    throw AnonymousClass001.A0O();
                }
                drawableArr = new Drawable[]{drawableAkc4, drawableA024, drawable2};
            } else {
                drawableArr = new Drawable[]{drawableAkc4, drawableA024};
            }
            layerDrawable2 = new LayerDrawable(drawableArr);
        }
        C36498HVr c36498HVr = new C36498HVr();
        int i2 = C01872._name_removed__res_0x7f180003;
        if (z4) {
            i2 = C01872._name_removed__res_0x7f18000c;
        }
        int color = resources.getColor(i2, null);
        int color2 = resources.getColor(C01872._name_removed__res_0x7f180072, null);
        c36498HVr.A00(layerDrawable2, new int[]{i, R.attr.state_pressed}, color, 1);
        c36498HVr.addState(new int[]{i}, layerDrawableA0F2);
        c36498HVr.A00(layerDrawable, A02, color, 1);
        if (z2) {
            c36498HVr.A00(layerDrawableA0F, A01, color2, 1);
        }
        c36498HVr.A00(layerDrawableA0F, A00, color, 1);
        return z3 ? new C37092HiP(resources, c36498HVr) : c36498HVr;
    }

    public static final Drawable A04(Resources resources, C45801zo c45801zo, InterfaceC44630Kzo interfaceC44630Kzo, InterfaceC44630Kzo interfaceC44630Kzo2, InterfaceC44630Kzo interfaceC44630Kzo3, InterfaceC44630Kzo interfaceC44630Kzo4, InterfaceC44630Kzo interfaceC44630Kzo5, InterfaceC44630Kzo interfaceC44630Kzo6, InterfaceC44630Kzo interfaceC44630Kzo7, InterfaceC44630Kzo interfaceC44630Kzo8, boolean z, boolean z2) {
        return A03(resources, c45801zo, interfaceC44630Kzo, interfaceC44630Kzo2, interfaceC44630Kzo3, interfaceC44630Kzo4, interfaceC44630Kzo5, interfaceC44630Kzo6, interfaceC44630Kzo7, interfaceC44630Kzo8, R.attr.state_selected, z, false, z2, false);
    }

    public static final Drawable A05(Resources resources, InterfaceC44630Kzo interfaceC44630Kzo, InterfaceC44630Kzo interfaceC44630Kzo2, InterfaceC44630Kzo interfaceC44630Kzo3, InterfaceC44630Kzo interfaceC44630Kzo4, InterfaceC44630Kzo interfaceC44630Kzo5, InterfaceC44630Kzo interfaceC44630Kzo6, InterfaceC44630Kzo interfaceC44630Kzo7, InterfaceC44630Kzo interfaceC44630Kzo8) {
        return A03(resources, null, interfaceC44630Kzo, interfaceC44630Kzo2, interfaceC44630Kzo3, interfaceC44630Kzo4, interfaceC44630Kzo5, interfaceC44630Kzo6, interfaceC44630Kzo7, interfaceC44630Kzo8, R.attr.state_selected, false, false, true, false);
    }

    public static final void A06(Drawable drawable, int i) {
        if (drawable instanceof C36498HVr) {
            drawable = drawable.getCurrent();
        }
        C24750yX.A0F(drawable);
        if (drawable instanceof LayerDrawable) {
            LayerDrawable layerDrawable = (LayerDrawable) drawable;
            if (layerDrawable.getNumberOfLayers() > 0) {
                layerDrawable.getDrawable(0).setAlpha(i);
            }
        }
    }
}
