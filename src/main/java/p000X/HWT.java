package p000X;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;

/* loaded from: classes8.dex */
public abstract class HWT {
    public static final Drawable A00 = AbstractC22352AkD.A06(0);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.HU0] */
    /* JADX WARN: Type inference failed for: r1v4, types: [X.5Pv] */
    public static Drawable A00(Resources resources, Drawable drawable, C127185yz c127185yz) {
        C64X c64x;
        if (drawable instanceof BitmapDrawable) {
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            c64x = new C112675Pv(resources, bitmapDrawable.getBitmap(), bitmapDrawable.getPaint(), false);
        } else if (drawable instanceof NinePatchDrawable) {
            C24750yX.A0G(drawable, 1);
            c64x = new C37862Hz8(drawable);
        } else {
            if (!(drawable instanceof ColorDrawable)) {
                AbstractC17300kB.A0B("WrappingUtils", "Don't know how to round that drawable: %s", drawable);
                return drawable;
            }
            c64x = new C64X(((ColorDrawable) drawable).getColor());
        }
        A04(c64x, c127185yz);
        return c64x;
    }

    public static Drawable A01(Resources resources, Drawable drawable, C127185yz c127185yz) {
        try {
            if (C2B6.A04()) {
                C2B6.A03("WrappingUtils#maybeApplyLeafRounding");
            }
            if (drawable != null && c127185yz != null && c127185yz.A04 == C0RG.A01) {
                if (drawable instanceof C111655Li) {
                    InterfaceC111635Lg interfaceC111635Lg = (C111655Li) drawable;
                    while (true) {
                        Object objAkZ = interfaceC111635Lg.AkZ();
                        if (objAkZ == interfaceC111635Lg || !(objAkZ instanceof InterfaceC111635Lg)) {
                            break;
                        }
                        interfaceC111635Lg = (InterfaceC111635Lg) objAkZ;
                    }
                    interfaceC111635Lg.CyY(A00(resources, interfaceC111635Lg.CyY(A00), c127185yz));
                } else {
                    drawable = A00(resources, drawable, c127185yz);
                }
            }
            if (C2B6.A04()) {
                C2B6.A02();
            }
            return drawable;
        } catch (Throwable th) {
            C2B6.A01();
            throw th;
        }
    }

    public static Drawable A02(Drawable drawable, InterfaceC84623wX interfaceC84623wX) {
        if (C2B6.A00().Bc3()) {
            C2B6.A03("WrappingUtils#maybeWrapWithScaleType");
        }
        if (drawable == null || interfaceC84623wX == null) {
            if (C2B6.A00().Bc3()) {
                C2B6.A02();
            }
            return drawable;
        }
        C111675Lk c111675Lk = new C111675Lk(drawable, interfaceC84623wX);
        if (C2B6.A00().Bc3()) {
            C2B6.A02();
        }
        return c111675Lk;
    }

    public static Drawable A03(Drawable drawable, C127185yz c127185yz) {
        try {
            if (C2B6.A04()) {
                C2B6.A03("WrappingUtils#maybeWrapWithRoundedOverlayColor");
            }
            if (drawable == null || c127185yz == null || c127185yz.A04 != C0RG.A00) {
                if (C2B6.A04()) {
                    C2B6.A02();
                }
                return drawable;
            }
            HVG hvg = new HVG(drawable);
            A04(hvg, c127185yz);
            hvg.A00 = c127185yz.A03;
            hvg.invalidateSelf();
            if (C2B6.A04()) {
                C2B6.A02();
            }
            return hvg;
        } catch (Throwable th) {
            C2B6.A01();
            throw th;
        }
    }

    public static void A04(InterfaceC44597KzH interfaceC44597KzH, C127185yz c127185yz) {
        interfaceC44597KzH.CxJ(c127185yz.A05);
        interfaceC44597KzH.D3o(c127185yz.A07);
        interfaceC44597KzH.Cwh(c127185yz.A02, c127185yz.A00);
        interfaceC44597KzH.D2T(c127185yz.A01);
        interfaceC44597KzH.D4G(c127185yz.A06);
        interfaceC44597KzH.D44();
    }
}
