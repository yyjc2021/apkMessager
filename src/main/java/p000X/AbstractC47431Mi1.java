package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;

/* renamed from: X.Mi1, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47431Mi1 {
    public static String A00(String str, Object... objArr) {
        int length;
        String strA00;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length) {
                break;
            }
            Object obj = objArr[i2];
            if (obj == null) {
                strA00 = StrictModeDI.empty;
            } else {
                try {
                    strA00 = obj.toString();
                } catch (Exception e) {
                    strA00 = L6v.A00(obj, e);
                }
            }
            objArr[i2] = strA00;
            i2++;
        }
        int length2 = str.length();
        StringBuilder sbA0k = AbstractC44813L6s.A0k(length2, length * 16);
        int i3 = 0;
        while (i < length) {
            int iIndexOf = str.indexOf("%s", i3);
            if (iIndexOf == -1) {
                break;
            }
            sbA0k.append((CharSequence) str, i3, iIndexOf);
            sbA0k.append(objArr[i]);
            i3 = iIndexOf + 2;
            i++;
        }
        sbA0k.append((CharSequence) str, i3, length2);
        if (i < length) {
            int iA04 = AbstractC44814L6t.A04(" [", sbA0k, objArr, i);
            while (iA04 < length) {
                iA04 = AbstractC44814L6t.A04(", ", sbA0k, objArr, iA04);
            }
            sbA0k.append(']');
        }
        return sbA0k.toString();
    }
}
