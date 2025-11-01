package p000X;

import com.facebook.secure.strictmodedi.StrictModeDI;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: X.Mhw */
/* loaded from: classes9.dex */
public abstract class AbstractC47426Mhw {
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
                    String strA0n = C18P.A0n("@", hexString, sbA0k);
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(strA0n), (Throwable) e);
                    String strA0Y2 = AnonymousClass001.A0Y(e);
                    StringBuilder sbA0l = AnonymousClass001.A0l(strA0n.length() + 8 + String.valueOf(strA0Y2).length() + 1);
                    sbA0l.append("<");
                    sbA0l.append(strA0n);
                    sbA0l.append(" threw ");
                    sbA0l.append(strA0Y2);
                    objA0e = AnonymousClass001.A0e(">", sbA0l);
                }
            }
            objArr[i2] = objA0e;
            i2++;
        }
        int length2 = str.length();
        StringBuilder sbA0k2 = AbstractC44813L6s.A0k(length2, length * 16);
        int i3 = 0;
        while (i < length) {
            int iIndexOf = str.indexOf("%s", i3);
            if (iIndexOf == -1) {
                break;
            }
            sbA0k2.append((CharSequence) str, i3, iIndexOf);
            sbA0k2.append(objArr[i]);
            i3 = iIndexOf + 2;
            i++;
        }
        sbA0k2.append((CharSequence) str, i3, length2);
        if (i < length) {
            int iA04 = AbstractC44814L6t.A04(" [", sbA0k2, objArr, i);
            while (iA04 < length) {
                iA04 = AbstractC44814L6t.A04(", ", sbA0k2, objArr, iA04);
            }
            sbA0k2.append(']');
        }
        return sbA0k2.toString();
    }
}
