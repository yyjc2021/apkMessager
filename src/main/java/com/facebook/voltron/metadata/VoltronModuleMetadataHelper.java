package com.facebook.voltron.metadata;

import p000X.AbstractC18130li;
import p000X.AnonymousClass001;
import p000X.C18960nH;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class VoltronModuleMetadataHelper {
    public static final int getBase62ClassName(String str) {
        int i;
        int i2 = 0;
        C24750yX.A0G(str, 0);
        int length = str.length();
        for (int iA05 = AbstractC18130li.A05(str, '.', length - 1) + 1; iA05 < length; iA05++) {
            i2 *= 62;
            char cCharAt = str.charAt(iA05);
            if (C24750yX.A00(cCharAt, 48) >= 0 && C24750yX.A00(cCharAt, 57) <= 0) {
                i = cCharAt - '0';
            } else if (C24750yX.A00(cCharAt, 65) >= 0 && C24750yX.A00(cCharAt, 90) <= 0) {
                i = (cCharAt - 'A') + 10;
            } else if (C24750yX.A00(cCharAt, 97) >= 0 && C24750yX.A00(cCharAt, 122) <= 0) {
                i = (cCharAt - 'a') + 10 + 26;
            }
            i2 += i;
        }
        return i2;
    }

    public static final int getModuleRangeIndexForRedexClassName(String str, int[] iArr) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(iArr, 1);
        return getModuleRangeIndexForRedexClassName(getBase62ClassName(str), iArr, 0, (iArr.length / 2) - 1);
    }

    public static final String getPackageNameForClass(String str) {
        C24750yX.A0G(str, 0);
        int length = str.length();
        if (length == 0) {
            throw AnonymousClass001.A0L("Class name is empty");
        }
        if (str.startsWith("X.")) {
            return "X";
        }
        if (!Character.isLowerCase(str.codePointAt(0))) {
            return "";
        }
        int i = length - 1;
        int iA04 = AbstractC18130li.A04(str, '.', 0);
        while (iA04 > 0 && iA04 < i) {
            if (!Character.isLowerCase(str.codePointAt(iA04 + 1))) {
                String strSubstring = str.substring(0, iA04);
                C24750yX.A0C(strSubstring);
                return strSubstring;
            }
            iA04 = AbstractC18130li.A04(str, '.', iA04 + 1);
        }
        return "";
    }

    public static final String getShortNameForClass(String str, String str2) {
        C24750yX.A0G(str, 0);
        C24750yX.A0G(str2, 1);
        int length = str2.length();
        if (length == 0) {
            return str;
        }
        String strSubstring = str.substring(length + 1);
        C24750yX.A0C(strSubstring);
        return strSubstring;
    }

    public static final int getModuleRangeIndexForRedexClassName(int i, int[] iArr, int i2, int i3) {
        int i4;
        if (i2 > i3) {
            return -1;
        }
        int i5 = (i2 + i3) / 2;
        int i6 = i5 * 2;
        int i7 = i6 + 1;
        int i8 = iArr[i6];
        if (i8 != -1 && (i4 = iArr[i7]) != -1) {
            if (i > i4) {
                return getModuleRangeIndexForRedexClassName(i, iArr, i5 + 1, i3);
            }
            if (i < i8) {
                return getModuleRangeIndexForRedexClassName(i, iArr, i2, i5 - 1);
            }
            return i5;
        }
        C18960nH.A0F("VoltronModuleMetadataHelper", "Invalid range in module range index");
        return -1;
    }
}
