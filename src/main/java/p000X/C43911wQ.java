package p000X;

import android.content.Context;
import android.graphics.Typeface;
import android.widget.TextView;

/* renamed from: X.1wQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C43911wQ {
    @Deprecated
    public static Typeface A00(Context context, Typeface typeface, Integer num, Integer num2) {
        Integer num3 = C0RG.A01;
        if (num == num3) {
            return typeface;
        }
        if (num2 != C0RG.A0Y) {
            return A01(context, num2);
        }
        if (typeface != null && typeface.isBold()) {
            num3 = C0RG.A0N;
        }
        return A01(context, num3);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Typeface A01(Context context, Integer num) {
        String strA00;
        Typeface typefaceCreate;
        String str;
        int iIntValue = num.intValue();
        if (iIntValue != 0) {
            strA00 = "sans-serif";
            if (iIntValue != 1) {
                if (iIntValue != 2) {
                    typefaceCreate = iIntValue != 3 ? null : Typeface.create("sans-serif", 1);
                } else {
                    if (!C82643sS.A01) {
                        synchronized (C82643sS.class) {
                            if (!C82643sS.A01) {
                                try {
                                    C82643sS.A00 = Typeface.create(AbstractC22351AkC.A00(14), 0);
                                } catch (Exception e) {
                                    C18960nH.A07(C82643sS.class, "Unable to load roboto medium", e);
                                }
                                if (C82643sS.A00 == null) {
                                    try {
                                        C82643sS.A00 = Typeface.createFromAsset(context.getAssets(), "fonts/Roboto-Medium.ttf");
                                    } catch (RuntimeException unused) {
                                    }
                                }
                                if (C82643sS.A00 == null) {
                                    C82643sS.A00 = Typeface.create("sans-serif", 0);
                                }
                                C82643sS.A01 = true;
                            }
                        }
                    }
                    typefaceCreate = C82643sS.A00;
                }
            }
            if (typefaceCreate == null) {
                switch (iIntValue) {
                    case 1:
                        str = "REGULAR";
                        break;
                    case 2:
                        str = "MEDIUM";
                        break;
                    case 3:
                        str = "BOLD";
                        break;
                    case 4:
                        str = "UNSET";
                        break;
                    default:
                        str = "LIGHT";
                        break;
                }
                C18960nH.A0D(C43911wQ.class, "Unable to create roboto typeface: %s", str);
            }
            return typefaceCreate;
        }
        strA00 = AbstractC36434HSp.A00(24);
        typefaceCreate = Typeface.create(strA00, 0);
        if (typefaceCreate == null) {
        }
        return typefaceCreate;
    }

    @Deprecated
    public static void A02(Typeface typeface, TextView textView, Integer num, Integer num2) {
        Typeface typefaceA00 = A00(textView.getContext(), typeface, num, num2);
        if (typefaceA00 != typeface) {
            textView.setTypeface(typefaceA00);
        }
    }
}
