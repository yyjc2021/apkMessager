package p000X;

import com.facebook.common.stringformat.StringFormatUtil;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONException;

/* loaded from: classes9.dex */
public final class MXV {
    public String A00;
    public String A01;
    public String A02;
    public String A03;

    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String A00() {
        String strLocaleSafe;
        String str;
        Object obj;
        String strA01;
        String str2 = this.A03;
        String str3 = this.A00;
        String str4 = this.A01;
        String str5 = this.A02;
        ArrayList arrayListA1E = AbstractC16250gj.A1E(true, str3);
        if (str4 != null) {
            arrayListA1E.add(str4);
        }
        if (str5 != null) {
            arrayListA1E.add(str5);
        }
        if (AbstractC47557MkN.A00.contains(str2)) {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append(StringFormatUtil.formatStrLocaleSafe("%s(", str2));
            Iterator it = arrayListA1E.iterator();
            int i = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    AbstractC16250gj.A1L();
                    throw C0RU.createAndThrow();
                }
                if (next instanceof String) {
                    A5Q a5q = A5Q.A00;
                    String strA0Y = (String) next;
                    C24750yX.A0G(strA0Y, 0);
                    try {
                        strA0Y = AbstractC18140lj.A0Y(A5Q.A00(a5q, C18N.A18(strA0Y)).toString(), "\\\\", "\\");
                        strA01 = strA0Y;
                    } catch (JSONException unused) {
                        strA01 = A5Q.A01(strA0Y, false);
                    }
                    str = "'%s'";
                    obj = strA01;
                } else if (next instanceof Integer) {
                    str = "%d";
                    obj = next;
                } else if (next instanceof Boolean) {
                    str = "%b";
                    obj = next;
                } else {
                    strLocaleSafe = null;
                    if (strLocaleSafe == null) {
                        sbA0k.append(strLocaleSafe);
                        if (i < ECF.A06(arrayListA1E)) {
                            AnonymousClass001.A1G(sbA0k);
                        }
                        i = i2;
                    }
                }
                strLocaleSafe = StringFormatUtil.formatStrLocaleSafe(str, obj);
                if (strLocaleSafe == null) {
                }
            }
            return AnonymousClass001.A0e(");", sbA0k);
        }
        return null;
    }
}
