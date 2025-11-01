package p000X;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import dalvik.annotation.optimization.NeverInline;

/* renamed from: X.5Pw */
/* loaded from: classes4.dex */
public final class C112685Pw {
    public static final C112685Pw A00 = new C112685Pw();

    public static final Drawable A00(Resources resources, Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return new C112675Pv(resources, ((BitmapDrawable) drawable).getBitmap(), null, false);
        }
        return drawable instanceof NinePatchDrawable ? new C37862Hz8(drawable) : drawable instanceof ColorDrawable ? new C64X(((ColorDrawable) drawable).getColor()) : new HVG(drawable);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NeverInline
    public static final void A01(Drawable drawable, JZA jza) {
        InterfaceC44597KzH interfaceC44597KzH = (InterfaceC44597KzH) drawable;
        interfaceC44597KzH.Cwh(jza.A02, jza.A01);
        interfaceC44597KzH.D2T(jza.A00);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void A02(Drawable drawable, JZA jza, C53V c53v) {
        if (c53v.A02) {
            ((InterfaceC44597KzH) drawable).CxJ(true);
            if (jza != null) {
                A01(drawable, jza);
                return;
            }
            return;
        }
        if (jza != null) {
            A01(drawable, jza);
        }
        float[] fArr = c53v.A04;
        InterfaceC44597KzH interfaceC44597KzH = (InterfaceC44597KzH) drawable;
        if (fArr != null) {
            interfaceC44597KzH.D3o(fArr);
        } else {
            interfaceC44597KzH.D3p(c53v.A00);
        }
    }

    public final Drawable A03(Resources resources, Drawable drawable, JZA jza, C53V c53v) {
        Drawable drawableA00;
        if (jza != null && jza.A01 > 0.0f) {
            drawableA00 = A00(resources, drawable);
            if (c53v == null) {
                A01(drawableA00, jza);
                return drawableA00;
            }
        } else {
            if (c53v == null) {
                return drawable;
            }
            drawableA00 = A00(resources, drawable);
            jza = null;
        }
        A02(drawableA00, jza, c53v);
        return drawableA00;
    }
}
