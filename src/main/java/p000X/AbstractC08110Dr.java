package p000X;

import java.util.Set;

/* renamed from: X.0Dr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC08110Dr {
    public static final boolean A00(String str) {
        for (C08130Du c08130Du : C0Ds.A00) {
            String str2 = c08130Du.A00;
            if (str.startsWith(str2)) {
                String strSubstring = str.substring(str2.length());
                C24750yX.A0C(strSubstring);
                if (((Set) c08130Du.A01.invoke()).contains(strSubstring)) {
                    return true;
                }
            }
        }
        return false;
    }
}
