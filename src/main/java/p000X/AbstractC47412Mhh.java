package p000X;

import android.text.TextUtils;

/* renamed from: X.Mhh */
/* loaded from: classes9.dex */
public abstract class AbstractC47412Mhh {
    public static final boolean A00(String str) {
        int length;
        MIC micA01;
        if (str == null || (length = str.length()) == 0 || MIC.A06 == (micA01 = MIC.A00.A01(str)) || !TextUtils.isDigitsOnly(str) || length < micA01.minCardLength || length > micA01.maxCardLength) {
            return false;
        }
        int iA03 = 0;
        for (int i = 0; i < length; i++) {
            iA03 += AbstractC44815L6u.A03(length, i, str);
        }
        return iA03 % 10 == 0;
    }
}
