package p000X;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.facebook.common.callercontext.CallerContext;
import com.facebook.orca.R$dimen.C01882;
import com.facebook.orca.R$drawable.C01903;
import com.facebook.orca.R$style.C01942;
import kotlin.Deprecated;

@Deprecated(message = "Please use FDSUnitFooter instead.")
/* renamed from: X.JCu, reason: case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC40403JCu {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final AbstractC88894Cm A00(J0H j0h, EnumC39738Iu7 enumC39738Iu7, C41681s6 c41681s6, int i, int i2) throws Resources.NotFoundException {
        float f;
        C53E c53e;
        if (enumC39738Iu7 != EnumC39738Iu7.A03) {
            if (i != 0) {
                Context context = c41681s6.A0C;
                if (i != 1) {
                    Drawable drawable = context.getDrawable(C01903.fb_ic_chevron_down_16);
                    if (drawable == null) {
                        throw AnonymousClass001.A0P("Required value was null.");
                    }
                    j0h = C37910I0c.A00(drawable);
                    f = 4.0f;
                    if ((!(j0h instanceof I0b) ? C0RG.A01 : C0RG.A00) != C0RG.A00) {
                        C2GG c2ggA05 = C2GF.A05(c41681s6);
                        Context context2 = c41681s6.A0C;
                        C24750yX.A0C(context2.getResources());
                        c2ggA05.A2T(((C37910I0c) j0h).A00.A00);
                        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(C01942._name_removed__res_0x7f1f0406, AbstractC41167JdH.A00);
                        C24750yX.A0C(typedArrayObtainStyledAttributes);
                        int color = typedArrayObtainStyledAttributes.getColor(1, 0);
                        typedArrayObtainStyledAttributes.recycle();
                        c2ggA05.A2P(color);
                        c2ggA05.A2U(ImageView.ScaleType.FIT_CENTER);
                        c2ggA05.A0L();
                        c2ggA05.A1K(C01882._name_removed__res_0x7f19000e);
                        c2ggA05.A1A(C01882._name_removed__res_0x7f19000e);
                        c2ggA05.A0w(f);
                        c53e = c2ggA05;
                    } else {
                        C53E c53eA06 = C53C.A06(c41681s6);
                        AbstractC165617oR.A18(c53eA06, AbstractC165627oS.A0Q());
                        c53eA06.A2P(((I0b) j0h).A00.A00);
                        c53eA06.A2T(CallerContext.A0B("FigCardFooterComponentSpec"));
                        c53eA06.A0L();
                        c53eA06.A1K(C01882._name_removed__res_0x7f19000e);
                        c53eA06.A1A(C01882._name_removed__res_0x7f19000e);
                        c53e = c53eA06;
                    }
                    c53e.A0t(4.0f);
                    c53e.A16(C01903.fig_button_flat_background);
                    c53e.A1B(2);
                    return c53e;
                }
                Drawable drawable2 = context.getDrawable(C01903.fb_ic_chevron_right_16);
                if (drawable2 == null) {
                    throw AnonymousClass001.A0P("Required value was null.");
                }
                j0h = C37910I0c.A00(drawable2);
            } else if (i2 != 0) {
                if (j0h == null) {
                    if (enumC39738Iu7 == EnumC39738Iu7.A02) {
                        throw AnonymousClass001.A0L("Must supply actionImage if type - ACTION_TYPE_GLYPH");
                    }
                }
            }
            f = 0.0f;
            if ((!(j0h instanceof I0b) ? C0RG.A01 : C0RG.A00) != C0RG.A00) {
            }
            c53e.A0t(4.0f);
            c53e.A16(C01903.fig_button_flat_background);
            c53e.A1B(2);
            return c53e;
        }
        return null;
    }
}
