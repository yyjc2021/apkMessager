package p000X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0OB */
/* loaded from: classes.dex */
public abstract class C0OB {
    public static final Map A00 = new LinkedHashMap();

    public static final int A00(String str) {
        C18510mM c18510mM;
        C18610mX c18610mXA09;
        String str2;
        String str3 = str;
        C10610Qo c10610QoA00 = C03L.A00(str, AbstractC08200Ec.A00);
        if (c10610QoA00 != null && (c18510mM = c10610QoA00.A02) != null && (c18610mXA09 = c18510mM.A09(1)) != null && (str2 = c18610mXA09.A00) != null) {
            str3 = str2;
        } else if (str == null) {
            return -3;
        }
        int iA00 = AbstractC066707j.A00(str3);
        if (iA00 >= 0) {
            return (AbstractC08210Ed.A00(str).ordinal() * 93) + iA00;
        }
        return -3;
    }

    public static final String A01(int i) {
        Map map = A00;
        Integer numValueOf = Integer.valueOf(i);
        Object objA0Z = map.get(numValueOf);
        if (objA0Z == null) {
            if (i < 0) {
                throw new ArrayIndexOutOfBoundsException(AbstractC10760Rg.A0i("Index ", " is out of bounds", i));
            }
            objA0Z = AbstractC10760Rg.A0Z(AbstractC066707j.getModuleName(i % 93), C02E.values()[i / 93].postfix);
            map.put(numValueOf, objA0Z);
        }
        return (String) objA0Z;
    }

    public static final boolean A02(int i) {
        if (i >= 0 && i < C02C.A06.A00().A00) {
            return true;
        }
        String strA0V = AbstractC10760Rg.A0V("Invalid split index detected: ", i);
        C24750yX.A0G(strA0V, 1);
        C18960nH.A0G("AppModuleSplitIndexUtil", strA0V);
        return false;
    }
}
