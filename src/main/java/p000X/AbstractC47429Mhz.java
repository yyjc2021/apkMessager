package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: X.Mhz, reason: case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC47429Mhz {
    public static String A00(String str, Object... objArr) {
        int length;
        int i = 0;
        int i2 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length) {
                break;
            }
            Object objA0e = objArr[i2];
            if (objA0e == null) {
                objA0e = StrictModeDI.empty;
            } else {
                try {
                    objA0e = objA0e.toString();
                } catch (Exception e) {
                    String strA0Y = AnonymousClass001.A0Y(objA0e);
                    String hexString = Integer.toHexString(System.identityHashCode(objA0e));
                    StringBuilder sbA0k = AbstractC44813L6s.A0k(C18O.A04(strA0Y) + 1, C18O.A04(hexString));
                    sbA0k.append(strA0Y);
                    sbA0k.append('@');
                    String strA0e = AnonymousClass001.A0e(hexString, sbA0k);
                    Logger logger = Logger.getLogger("com.google.common.base.Strings");
                    Level level = Level.WARNING;
                    int length2 = strA0e.length();
                    logger.logp(level, "com.google.common.base.Strings", "lenientToString", AbstractC44812L6r.A10(length2, "Exception during lenientFormat for ", strA0e), (Throwable) e);
                    String strA0Y2 = AnonymousClass001.A0Y(e);
                    StringBuilder sbA0k2 = AbstractC44813L6s.A0k(length2 + 9, C18O.A04(strA0Y2));
                    sbA0k2.append("<");
                    sbA0k2.append(strA0e);
                    sbA0k2.append(" threw ");
                    sbA0k2.append(strA0Y2);
                    objA0e = AnonymousClass001.A0e(">", sbA0k2);
                }
            }
            objArr[i2] = objA0e;
            i2++;
        }
        int length3 = str.length();
        StringBuilder sbA0k3 = AbstractC44813L6s.A0k(length3, length * 16);
        int i3 = 0;
        while (i < length) {
            int iIndexOf = str.indexOf("%s", i3);
            if (iIndexOf == -1) {
                break;
            }
            sbA0k3.append((CharSequence) str, i3, iIndexOf);
            sbA0k3.append(objArr[i]);
            i3 = iIndexOf + 2;
            i++;
        }
        sbA0k3.append((CharSequence) str, i3, length3);
        if (i < length) {
            int iA04 = AbstractC44814L6t.A04(" [", sbA0k3, objArr, i);
            while (iA04 < length) {
                iA04 = AbstractC44814L6t.A04(", ", sbA0k3, objArr, iA04);
            }
            sbA0k3.append(']');
        }
        return sbA0k3.toString();
    }
}
