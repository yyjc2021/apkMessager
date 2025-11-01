package p000X;

import java.lang.annotation.Annotation;
import java.util.List;

/* renamed from: X.2WV */
/* loaded from: classes2.dex */
public abstract class C2WV {
    public static final C2WW A00(String str, Enum[] enumArr) {
        C24750yX.A0G(enumArr, 1);
        return new C2WW(str, enumArr);
    }

    public static final C2WW A01(String str, Enum[] enumArr, String[] strArr, Annotation[][] annotationArr) {
        C24750yX.A0G(enumArr, 1);
        int length = enumArr.length;
        C55433Rhn c55433Rhn = new C55433Rhn(str, length);
        int i = 0;
        int i2 = 0;
        while (i < length) {
            Enum r1 = enumArr[i];
            int i3 = i2 + 1;
            String strName = (String) AbstractC061004r.A04(strArr, i2);
            if (strName == null) {
                strName = r1.name();
            }
            c55433Rhn.A02(strName, false);
            Annotation[] annotationArr2 = (Annotation[]) AbstractC061004r.A04(annotationArr, i2);
            if (annotationArr2 != null) {
                for (Annotation annotation : annotationArr2) {
                    C24750yX.A0G(annotation, 0);
                    List[] listArr = c55433Rhn.A09;
                    int i4 = ((C2WO) c55433Rhn).A00;
                    List listA0u = listArr[i4];
                    if (listA0u == null) {
                        listA0u = AnonymousClass001.A0u(1);
                        listArr[i4] = listA0u;
                    }
                    listA0u.add(annotation);
                }
            }
            i++;
            i2 = i3;
        }
        C2WW c2ww = new C2WW(str, enumArr);
        c2ww.A00 = c55433Rhn;
        return c2ww;
    }
}
