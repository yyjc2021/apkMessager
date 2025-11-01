package p000X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.widget.TextView;
import com.facebook.orca.R$style.C01942;

/* loaded from: classes8.dex */
public abstract class JG5 {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A00(TextView textView, SX9 sx9) {
        int i;
        boolean zA0Q = C24750yX.A0Q(0, textView, sx9);
        int i2 = sx9.typographyType;
        int i3 = sx9.textColorType;
        Context context = textView.getContext();
        C95914eP.A04();
        if (i2 == 23) {
            i = C01942._name_removed__res_0x7f1f013b;
        } else if (i2 == 24) {
            i = C01942._name_removed__res_0x7f1f013a;
        } else if (i2 != 27) {
            if (i2 == 38) {
                i = C01942._name_removed__res_0x7f1f013f;
            } else if (i2 != 45) {
                switch (i2) {
                    case 0:
                        i = C01942._name_removed__res_0x7f1f0139;
                        break;
                    case 1:
                        break;
                    case 2:
                        break;
                    case 3:
                        i = C01942._name_removed__res_0x7f1f0140;
                        break;
                    case 4:
                        i = C01942._name_removed__res_0x7f1f011f;
                        break;
                    case 5:
                        i = C01942._name_removed__res_0x7f1f013c;
                        break;
                    case 6:
                        i = C01942._name_removed__res_0x7f1f013d;
                        break;
                    case 7:
                        i = C01942._name_removed__res_0x7f1f013e;
                        break;
                    default:
                        switch (i2) {
                            case 9:
                            case 11:
                            case 13:
                            case 14:
                            case 17:
                            case 19:
                                break;
                            case 10:
                            case 15:
                                break;
                            case 12:
                            case 20:
                                break;
                            case 16:
                                break;
                            case 18:
                                break;
                            default:
                                throw AbstractC10760Rg.A03("Invalid typography type: ", i2);
                        }
                }
            } else {
                i = C01942._name_removed__res_0x7f1f0120;
            }
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i, AbstractC43441vY.A0m);
        textView.setTypeface(Typeface.create(typedArrayObtainStyledAttributes.getString(4), typedArrayObtainStyledAttributes.getInt(zA0Q ? 1 : 0, 0)));
        int i4 = typedArrayObtainStyledAttributes.getInt(5, -1);
        if (i4 != -1) {
            textView.setTypeface(Typeface.create(textView.getTypeface(), i4, false));
        }
        textView.setTextSize(0, typedArrayObtainStyledAttributes.getDimension(0, 0.0f));
        textView.setTextColor(C95914eP.A04().A01(i3));
        textView.setLinkTextColor(C95914eP.A04().A01(5));
        textView.setLineSpacing(typedArrayObtainStyledAttributes.getDimensionPixelSize(2, 0), typedArrayObtainStyledAttributes.getFloat(3, 1.0f));
        typedArrayObtainStyledAttributes.recycle();
    }
}
