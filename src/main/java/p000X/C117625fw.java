package p000X;

import com.facebook.user.model.Name;
import com.google.common.collect.ImmutableList;
import java.util.Iterator;
import java.util.Locale;

/* renamed from: X.5fw */
/* loaded from: classes4.dex */
public final class C117625fw {
    static {
        String language = Locale.JAPANESE.getLanguage();
        C24750yX.A0C(language);
        Locale locale = Locale.ROOT;
        C24750yX.A0C(language.toLowerCase(locale));
        String language2 = Locale.KOREAN.getLanguage();
        C24750yX.A0C(language2);
        C24750yX.A0C(language2.toLowerCase(locale));
        String language3 = Locale.CHINESE.getLanguage();
        C24750yX.A0C(language3);
        C24750yX.A0C(language3.toLowerCase(locale));
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x0068 A[PHI: r8
      0x0068: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v2 java.lang.String) binds: [B:37:0x0001, B:39:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Name A00(C58462jc c58462jc, String str) {
        String str2 = null;
        if (c58462jc != null) {
            str = c58462jc.A0k();
            ImmutableList immutableListA0c = c58462jc.A0c(106437344, C58462jc.class, -2086410281);
            C24750yX.A0K(immutableListA0c, "null cannot be cast to non-null type kotlin.collections.List<com.facebook.graphql.querybuilder.common.CommonGraphQL2Interfaces.DefaultNamePartFields>");
            if (immutableListA0c.isEmpty()) {
                if (str != null) {
                    return new Name(str);
                }
            } else if (str != null) {
                Iterator<E> it = immutableListA0c.iterator();
                String str3 = null;
                while (it.hasNext()) {
                    HT4 ht4A0V = AbstractC93734aB.A0V(it);
                    int intValue = ht4A0V.getIntValue(-1019779949);
                    int intValue2 = ht4A0V.getIntValue(-1106363674);
                    Enum enumA0h = ht4A0V.A0h(ELF.UNSET_OR_UNRECOGNIZED_ENUM_VALUE, 3433459);
                    if (enumA0h != null) {
                        int iOffsetByCodePoints = str.offsetByCodePoints(0, intValue);
                        String strA05 = C24750yX.A05(str, iOffsetByCodePoints, str.offsetByCodePoints(iOffsetByCodePoints, intValue2));
                        if (enumA0h == ELF.FIRST) {
                            str2 = strA05;
                        } else if (enumA0h == ELF.LAST) {
                            str3 = strA05;
                        }
                    }
                }
                return new Name(str2, str3, str);
            }
        }
        return null;
    }
}
