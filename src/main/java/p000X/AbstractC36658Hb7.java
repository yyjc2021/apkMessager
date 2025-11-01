package p000X;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.StateListDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.Hb7 */
/* loaded from: classes8.dex */
public abstract class AbstractC36658Hb7 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:175:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Drawable A01(C118825ig c118825ig, HTZ htz, HTZ htz2) throws C39712Ith {
        StateListDrawable stateListDrawable;
        String str;
        String str2;
        GradientDrawable.Orientation orientation;
        Drawable drawableA01;
        Drawable drawableA012;
        int i = htz.A05;
        if (i == 13318) {
            stateListDrawable = null;
            try {
                String strA0E = htz.A0E();
                if (strA0E != null) {
                    return AbstractC36657Hb6.A01(c118825ig, htz2, AbstractC22737Aql.A04(strA0E));
                }
            } catch (C39712Ith e) {
                e = e;
                str = "ColorDrawableUtils";
                str2 = "Error parsing color for ColorDrawable";
                AbstractC36971HgL.A00(c118825ig, str, str2, e);
                return stateListDrawable;
            }
        } else {
            if (i == 13322) {
                HTZ htzA08 = htz.A08();
                HTZ htzB0l = htz.B0l(36);
                if (htzA08 == null || htzB0l == null) {
                    AbstractC36971HgL.A02("GradientDrawableUtils", "Gradient drawable received with null begin or end color");
                    return null;
                }
                HTZ htzB0l2 = htz.B0l(38);
                String strA0F = htz.A0F();
                try {
                    if (strA0F != null) {
                        switch (strA0F.hashCode()) {
                            case -1451623918:
                                if (strA0F.equals("bottom_left_to_top_right")) {
                                    orientation = GradientDrawable.Orientation.BL_TR;
                                    break;
                                }
                                throw AbstractC22357AkI.A0g("can't parse orientation value: ", strA0F);
                            case -1118360059:
                                if (strA0F.equals("top_to_bottom")) {
                                    orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                                    break;
                                }
                                throw AbstractC22357AkI.A0g("can't parse orientation value: ", strA0F);
                            case 404498110:
                                if (strA0F.equals("top_left_to_bottom_right")) {
                                    orientation = GradientDrawable.Orientation.TL_BR;
                                    break;
                                }
                                throw AbstractC22357AkI.A0g("can't parse orientation value: ", strA0F);
                            case 1553519760:
                                if (strA0F.equals("left_to_right")) {
                                    orientation = GradientDrawable.Orientation.LEFT_RIGHT;
                                    break;
                                }
                                throw AbstractC22357AkI.A0g("can't parse orientation value: ", strA0F);
                            default:
                                throw AbstractC22357AkI.A0g("can't parse orientation value: ", strA0F);
                        }
                    }
                    orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                } catch (C39712Ith e2) {
                    AbstractC36971HgL.A00(c118825ig, "GradientDrawableUtils", "Error parsing orientation for GradientDrawable", e2);
                    orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                }
                int iA00 = AbstractC36660Hb9.A00(c118825ig, htzA08, 0);
                int iA002 = AbstractC36660Hb9.A00(c118825ig, htzB0l, 0);
                GradientDrawable gradientDrawable = new GradientDrawable(orientation, htzB0l2 != null ? new int[]{iA00, AbstractC36660Hb9.A00(c118825ig, htzB0l2, 0), iA002} : new int[]{iA00, iA002});
                try {
                    float[] fArr = new float[8];
                    AbstractC36583HZt.A01(fArr, AbstractC36540HXt.A00(htz2, 0.0f, 46), AbstractC36583HZt.A00(htz2.AwH(56), 15));
                    gradientDrawable.setCornerRadii(fArr);
                    return gradientDrawable;
                } catch (C39712Ith unused) {
                    AbstractC36971HgL.A02("GradientDrawableUtils", "Error parsing Corner radius for Box decoration");
                    return gradientDrawable;
                }
            }
            if (i == 13330) {
                HTZ htzA082 = htz.A08();
                if (htzA082 == null) {
                    AbstractC36971HgL.A02("RippleDrawableUtils", "Client received a RippleDrawable with null content");
                    drawableA01 = new ColorDrawable();
                } else {
                    drawableA01 = HY0.A00().A02.A01(c118825ig, htzA082, htz2);
                }
                float[] fArr2 = new float[8];
                Arrays.fill(fArr2, AbstractC36540HXt.A00(htz2, 0.0f, 46));
                return new RippleDrawable(ColorStateList.valueOf(Color.parseColor(htz.A0H())), drawableA01, new ShapeDrawable(new RoundRectShape(fArr2, null, null)));
            }
            if (i == 13332) {
                stateListDrawable = new StateListDrawable();
                Drawable[] drawableArr = new Drawable[6];
                List listAeZ = htz.AeZ(35);
                int i2 = 0;
                while (true) {
                    char c = 1;
                    if (i2 < listAeZ.size()) {
                        HTZ htz3 = (HTZ) listAeZ.get(i2);
                        HTZ htzB0l3 = htz3.B0l(35);
                        if (htzB0l3 == null) {
                            AbstractC36971HgL.A02("StateDrawableUtils", "Null Drawable model when creating children of a StateDrawable");
                            drawableA012 = new ColorDrawable();
                        } else {
                            drawableA012 = HY0.A00().A02.A01(c118825ig, htzB0l3, htz2);
                        }
                        String string = htz3.getString(36);
                        String str3 = string != null ? string : "";
                        switch (str3.hashCode()) {
                            case -691041417:
                                if (!str3.equals("focused")) {
                                    break;
                                } else {
                                    if (drawableArr[c] != null) {
                                        AbstractC36971HgL.A02("StateDrawableUtils", AbstractC10760Rg.A0Z("Duplicate state in StateDrawable: ", str3));
                                    }
                                    drawableArr[c] = drawableA012;
                                    break;
                                }
                            case -318264286:
                                if (!str3.equals("pressed")) {
                                    break;
                                } else {
                                    c = 3;
                                    if (drawableArr[c] != null) {
                                    }
                                    drawableArr[c] = drawableA012;
                                    break;
                                }
                            case 270940796:
                                if (!str3.equals("disabled")) {
                                    break;
                                } else {
                                    c = 4;
                                    if (drawableArr[c] != null) {
                                    }
                                    drawableArr[c] = drawableA012;
                                    break;
                                }
                            case 1191572123:
                                if (!str3.equals("selected")) {
                                    break;
                                } else {
                                    c = 2;
                                    if (drawableArr[c] != null) {
                                    }
                                    drawableArr[c] = drawableA012;
                                    break;
                                }
                            case 1544803905:
                                if (!str3.equals("default")) {
                                    break;
                                } else {
                                    c = 0;
                                    if (drawableArr[c] != null) {
                                    }
                                    drawableArr[c] = drawableA012;
                                    break;
                                }
                        }
                        i2++;
                    } else {
                        int i3 = 5;
                        do {
                            Drawable drawable = drawableArr[i3];
                            if (drawable != null) {
                                stateListDrawable.addState(AbstractC36902HfC.A00[i3], drawable);
                            }
                            i3--;
                        } while (i3 >= 0);
                    }
                }
            } else {
                if (i != 13340) {
                    return new ColorDrawable();
                }
                stateListDrawable = null;
                try {
                    HTZ htzA083 = htz.A08();
                    if (htzA083 != null) {
                        return AbstractC36657Hb6.A01(c118825ig, htz2, AbstractC36660Hb9.A00(c118825ig, htzA083, 0));
                    }
                } catch (C39712Ith e3) {
                    e = e3;
                    str = "ThemedColorDrawableUtils";
                    str2 = "Parse error for ThemedColorDrawable";
                    AbstractC36971HgL.A00(c118825ig, str, str2, e);
                    return stateListDrawable;
                }
            }
        }
        return stateListDrawable;
    }
}
