package p000X;

import java.io.Serializable;
import redex.C$StoreFenceHelper;

/* renamed from: X.RJr, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C54711RJr implements Serializable {
    public static final long serialVersionUID = 1;
    public Class _enumClass;
    public AnonymousClass447[] _textual;
    public Enum[] _values;

    public static C54711RJr A00(AbstractC63372to abstractC63372to, C38381lL c38381lL) {
        AbstractC72713Vx abstractC72713VxA02 = abstractC63372to.A02();
        boolean zA00 = ((C48W) abstractC63372to)._datatypeFeatures.A00(EnumC38761lx.WRITE_ENUMS_TO_LOWERCASE);
        Class cls = c38381lL.A05;
        Enum[] enumArrA01 = A01(cls);
        int length = enumArrA01.length;
        String[] strArr = new String[length];
        abstractC72713VxA02.A0t(c38381lL, enumArrA01, strArr);
        AnonymousClass447[] anonymousClass447Arr = new AnonymousClass447[length];
        for (int i = 0; i < length; i++) {
            Enum r0 = enumArrA01[i];
            String lowerCase = strArr[i];
            if (lowerCase == null) {
                lowerCase = r0.name();
            }
            if (zA00) {
                lowerCase = lowerCase.toLowerCase();
            }
            anonymousClass447Arr[r0.ordinal()] = new C38491lW(lowerCase);
        }
        C54711RJr c54711RJr = new C54711RJr();
        c54711RJr._enumClass = cls;
        c54711RJr._values = (Enum[]) cls.getEnumConstants();
        c54711RJr._textual = anonymousClass447Arr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c54711RJr;
    }

    public static Enum[] A01(Class cls) {
        Class superclass = cls;
        C39001mO[] c39001mOArr = C38991mN.A01;
        if (cls.getSuperclass() != Enum.class) {
            superclass = cls.getSuperclass();
        }
        Enum[] enumArr = (Enum[]) superclass.getEnumConstants();
        if (enumArr != null) {
            return enumArr;
        }
        throw AbstractC10760Rg.A04(AbstractC76793hO.A00(323), cls.getName());
    }
}
