package com.facebook.resources.compat;

import android.content.res.Resources;
import p000X.AbstractC18130li;
import p000X.AnonymousClass001;
import p000X.C24750yX;

/* loaded from: classes.dex */
public final class RedexResourcesCompat {
    public static final String getResourceTypeName(Resources resources, int i) throws Resources.NotFoundException {
        int length;
        C24750yX.A0G(resources, 0);
        String resourceTypeName = resources.getResourceTypeName(i);
        if (resourceTypeName == null || (length = resourceTypeName.length()) == 0) {
            C24750yX.A0F(resourceTypeName);
        } else {
            int i2 = 0;
            for (int i3 = length - 1; -1 < i3; i3--) {
                char cCharAt = resourceTypeName.charAt(i3);
                if (!Character.isDigit(cCharAt) && cCharAt != '.') {
                    break;
                }
                i2++;
            }
            if (i2 != 0) {
                return C24750yX.A05(resourceTypeName, 0, length - i2);
            }
        }
        return resourceTypeName;
    }

    public static final int getIdentifier(Resources resources, String str, String str2, String str3) {
        if (resources == null) {
            throw AnonymousClass001.A0R("Resources null");
        }
        if (str == null || str.length() == 0) {
            return 0;
        }
        if (str.charAt(0) == '^') {
            return resources.getIdentifier(str, str2, str3);
        }
        int iA04 = AbstractC18130li.A04(str, ':', 0);
        if (iA04 > -1) {
            str3 = C24750yX.A05(str, 0, iA04);
        }
        int iA042 = AbstractC18130li.A04(str, '/', 0);
        if (iA042 > -1) {
            str2 = C24750yX.A05(str, iA04 > 0 ? iA04 + 1 : 0, iA042);
        }
        if (iA04 > -1 || iA042 > -1) {
            str = AnonymousClass001.A0W(Math.max(iA04, iA042), str);
            C24750yX.A0C(str);
        }
        int identifier = resources.getIdentifier(str, str2, str3);
        if (identifier == 0) {
            identifier = 0;
            if (str2 != null) {
                int length = str2.length() + 1;
                StringBuilder sbA0l = AnonymousClass001.A0l(length + 1);
                sbA0l.append(str2);
                sbA0l.append(".");
                int i = 2;
                do {
                    sbA0l.setLength(length);
                    sbA0l.append(i);
                    int identifier2 = resources.getIdentifier(str, C24750yX.A03(sbA0l), str3);
                    if (identifier2 != 0) {
                        return identifier2;
                    }
                    i++;
                } while (i < 7);
            }
        }
        return identifier;
    }
}
