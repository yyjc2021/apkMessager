package p000X;

import com.facebook.graphql.enums.stringdefs.GraphQLStringDefUtil;
import java.util.regex.Pattern;

/* renamed from: X.Mg8 */
/* loaded from: classes9.dex */
public abstract class AbstractC47320Mg8 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static boolean A00(C58462jc c58462jc, String str) {
        String strA0u = c58462jc.A0u(GraphQLStringDefUtil.A00(), AbstractC93724aA.A00(115));
        AnonymousClass066.A00(strA0u);
        switch (strA0u.hashCode()) {
            case -1891138157:
                if (strA0u.equals("MIN_LENGTH")) {
                    int iA06 = AbstractC22358AkJ.A06(str);
                    String strA0r = c58462jc.A0r();
                    AnonymousClass066.A00(strA0r);
                    if (iA06 >= Integer.parseInt(strA0r)) {
                        return true;
                    }
                }
                return false;
            case -68170175:
                if (strA0u.equals("MAX_LENGTH")) {
                    int iA062 = AbstractC22358AkJ.A06(str);
                    String strA0r2 = c58462jc.A0r();
                    AnonymousClass066.A00(strA0r2);
                    if (iA062 <= Integer.parseInt(strA0r2)) {
                        return true;
                    }
                }
                return false;
            case 77854759:
                if (strA0u.equals("REGEX")) {
                    return Pattern.matches(c58462jc.A0r(), str);
                }
                return false;
            case 1392619590:
                if (strA0u.equals("EXACT_LENGTH")) {
                    int iA063 = AbstractC22358AkJ.A06(str);
                    String strA0r3 = c58462jc.A0r();
                    AnonymousClass066.A00(strA0r3);
                    if (iA063 == Integer.parseInt(strA0r3)) {
                        return true;
                    }
                }
                return false;
            default:
                return false;
        }
    }
}
