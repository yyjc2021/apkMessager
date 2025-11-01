package p000X;

import com.facebook.user.model.Name;
import com.facebook.user.model.User;
import dalvik.annotation.optimization.NeverInline;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* renamed from: X.7ay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC157967ay {
    @NeverInline
    public static final EnumC39796Iv3 A00(String str) {
        C24750yX.A0G(str, 0);
        if (str.length() != 0) {
            char cCodePointAt = (char) str.codePointAt(0);
            if (cCodePointAt == '/') {
                return EnumC39796Iv3.A05;
            }
            if (cCodePointAt == '@') {
                return EnumC39796Iv3.A02;
            }
        }
        return EnumC39796Iv3.A03;
    }

    public static final boolean A01(User user, String str, Locale locale, boolean z) {
        C24750yX.A0G(str, 0);
        Name name = user.A0a;
        String str2 = name.firstName;
        String str3 = name.lastName;
        String strA00 = name.A00();
        C24750yX.A0C(strA00);
        if (A02(AbstractC93734aB.A1B(locale, strA00), str, z) || (str2 != null && A02(AbstractC93734aB.A1B(locale, str2), str, z))) {
            return true;
        }
        if (str3 != null) {
            return A02(AbstractC93734aB.A1B(locale, str3), str, z);
        }
        return false;
    }

    public static final boolean A02(String str, String str2, boolean z) {
        List listA07 = AbstractC29281Ij.A07(str, ' ');
        C24750yX.A0C(listA07);
        List listA072 = AbstractC29281Ij.A07(str2, ' ');
        C24750yX.A0C(listA072);
        if (!z) {
            Iterator it = listA07.iterator();
            while (it.hasNext()) {
                String strA0h = AnonymousClass001.A0h(it);
                C24750yX.A0G(strA0h, 0);
                if (strA0h.startsWith(str2)) {
                    return true;
                }
            }
        } else if (listA07.size() == listA072.size() && C24750yX.areEqual(AbstractC12100Xa.A0x(listA07), AbstractC12100Xa.A0x(listA072))) {
            return true;
        }
        return false;
    }
}
