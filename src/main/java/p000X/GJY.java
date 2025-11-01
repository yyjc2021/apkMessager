package p000X;

import android.content.Context;
import android.text.SpannableString;
import android.text.style.StyleSpan;

/* loaded from: classes7.dex */
public final class GJY {
    public static final String A00(Context context, EnumC32498FMq enumC32498FMq) {
        int i;
        int iOrdinal = enumC32498FMq.ordinal();
        if (iOrdinal == 10) {
            i = 2132023790;
        } else if (iOrdinal == 11) {
            i = 2132023788;
        } else {
            if (iOrdinal != 12 && iOrdinal != 8) {
                return null;
            }
            i = 2132023785;
        }
        return context.getString(i);
    }

    public final CharSequence A01(Context context, EnumC32498FMq enumC32498FMq, String str, String str2) {
        int i;
        CharSequence string;
        int i2;
        Object[] objArr;
        int iOrdinal = enumC32498FMq.ordinal();
        if (iOrdinal == 10) {
            i = 2132023789;
        } else {
            if (iOrdinal != 11) {
                if (iOrdinal != 12 && iOrdinal != 8) {
                    return null;
                }
                if (str == null) {
                    string = new SpannableString("");
                } else {
                    if (str2 == null || str2.length() == 0) {
                        i2 = 2132023783;
                        objArr = new Object[]{str};
                    } else {
                        i2 = 2132023782;
                        objArr = new Object[]{str2, str};
                    }
                    SpannableString spannableString = new SpannableString(context.getString(i2, objArr));
                    int iA08 = AbstractC18130li.A08(C24750yX.A03(spannableString), str, 0, false);
                    spannableString.setSpan(new StyleSpan(1), iA08, str.length() + iA08, 33);
                    string = spannableString;
                }
                return string;
            }
            i = 2132023786;
        }
        string = context.getString(i);
        return string;
    }
}
