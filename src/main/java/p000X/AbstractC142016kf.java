package p000X;

import java.util.List;
import java.util.Locale;
import java.util.Map;

/* renamed from: X.6kf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC142016kf {
    public static final long A00(Map map, boolean z) {
        String strA0w;
        if (map == null) {
            return -1L;
        }
        List listA01 = A01("Content-Range", map, z);
        int i = 0;
        if (listA01 == null || listA01.isEmpty()) {
            List listA012 = A01("Content-Length", map, z);
            if (listA012 == null || listA012.isEmpty()) {
                return -1L;
            }
            strA0w = C18N.A0w(listA012, 0);
        } else {
            String str = (String) listA01.get(0);
            C24750yX.A0G(str, 0);
            String strSubstring = str.substring(AbstractC18130li.A05(str, '/', str.length() - 1) + 1);
            C24750yX.A0C(strSubstring);
            int length = strSubstring.length() - 1;
            boolean z2 = false;
            while (i <= length) {
                int i2 = length;
                if (!z2) {
                    i2 = i;
                }
                boolean z3 = C24750yX.A00(strSubstring.charAt(i2), 32) <= 0;
                if (z2) {
                    if (!z3) {
                        break;
                    }
                    length--;
                } else if (z3) {
                    i++;
                } else {
                    z2 = true;
                }
            }
            strA0w = strSubstring.subSequence(i, length + 1).toString();
        }
        return Long.parseLong(strA0w);
    }

    public static final List A01(String str, Map map, boolean z) {
        if (!map.containsKey(str)) {
            if (!z) {
                return null;
            }
            Locale locale = Locale.ROOT;
            String lowerCase = str.toLowerCase(locale);
            C24750yX.A0C(lowerCase);
            if (!map.containsKey(lowerCase)) {
                return null;
            }
            str = str.toLowerCase(locale);
            C24750yX.A0C(str);
        }
        return (List) map.get(str);
    }
}
