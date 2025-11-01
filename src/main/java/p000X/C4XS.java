package p000X;

import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import redex.C$StoreFenceHelper;

/* renamed from: X.4XS, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C4XS implements Serializable {
    public static final long serialVersionUID = 1;
    public final Enum _defaultValue;
    public final Class _enumClass;
    public final Enum[] _enums;
    public final HashMap _enumsById;
    public final boolean _isFromIntValue;
    public final boolean _isIgnoreCase;

    public C4XS(Class cls, Enum r2, HashMap map, Enum[] enumArr, boolean z, boolean z2) {
        this._enumClass = cls;
        this._enums = enumArr;
        this._enumsById = map;
        this._defaultValue = r2;
        this._isIgnoreCase = z;
        this._isFromIntValue = z2;
    }

    public static C4XS A00(C38921mD c38921mD, C38381lL c38381lL) {
        AbstractC72713Vx abstractC72713VxA02 = c38921mD.A02();
        boolean zA09 = c38921mD.A09(EnumC38841m5.A01);
        Class cls = c38381lL.A05;
        Enum[] enumArrA02 = A02(cls);
        int length = enumArrA02.length;
        String[] strArr = new String[length];
        String[][] strArr2 = new String[length][];
        if (abstractC72713VxA02 != null) {
            abstractC72713VxA02.A0t(c38381lL, enumArrA02, strArr);
            abstractC72713VxA02.A0u(c38381lL, enumArrA02, strArr2);
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        while (true) {
            length--;
            if (length < 0) {
                break;
            }
            Enum r4 = enumArrA02[length];
            String string = strArr[length];
            if (string == null) {
                string = r4.toString();
            }
            mapA0w.put(string, r4);
            String[] strArr3 = strArr2[length];
            if (strArr3 != null) {
                for (String str : strArr3) {
                    mapA0w.putIfAbsent(str, r4);
                }
            }
        }
        return new C4XS(cls, abstractC72713VxA02 != null ? abstractC72713VxA02.A0Y(c38381lL, enumArrA02) : null, mapA0w, enumArrA02, zA09, false);
    }

    @Deprecated
    public static C4XS A01(C38921mD c38921mD, Class cls) {
        AbstractC72713Vx abstractC72713VxA02 = c38921mD.A02();
        boolean zA09 = c38921mD.A09(EnumC38841m5.A01);
        Enum[] enumArrA02 = A02(cls);
        HashMap mapA0w = AnonymousClass001.A0w();
        int length = enumArrA02.length;
        String[][] strArr = new String[length][];
        if (abstractC72713VxA02 != null) {
            abstractC72713VxA02.A0v(cls, enumArrA02, strArr);
        }
        while (true) {
            length--;
            if (length < 0) {
                break;
            }
            Enum r4 = enumArrA02[length];
            mapA0w.put(r4.toString(), r4);
            String[] strArr2 = strArr[length];
            if (strArr2 != null) {
                for (String str : strArr2) {
                    mapA0w.putIfAbsent(str, r4);
                }
            }
        }
        return new C4XS(cls, abstractC72713VxA02 != null ? abstractC72713VxA02.A0Z(cls) : null, mapA0w, enumArrA02, zA09, false);
    }

    public static Enum[] A02(Class cls) {
        Enum[] enumArr = (Enum[]) cls.getEnumConstants();
        if (enumArr != null) {
            return enumArr;
        }
        throw AbstractC10760Rg.A04("No enum constants for class ", cls.getName());
    }

    public C4XO A03() {
        int i;
        HashMap map = this._enumsById;
        if (map.isEmpty()) {
            return C4XO.A00;
        }
        int size = map.size();
        if (size <= 5) {
            i = 8;
        } else {
            i = 16;
            if (size > 12) {
                i = 32;
                while (i < size + (size >> 2)) {
                    i += i;
                }
            }
        }
        int i2 = i - 1;
        int i3 = (i >> 1) + i;
        Object[] objArrCopyOf = new Object[i3 * 2];
        Iterator itA10 = AnonymousClass001.A10(map);
        int i4 = 0;
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            String strA0j = AnonymousClass001.A0j(entryA13);
            if (strA0j != null) {
                int iHashCode = strA0j.hashCode() & i2;
                int i5 = iHashCode + iHashCode;
                if (objArrCopyOf[i5] != null) {
                    i5 = ((iHashCode >> 1) + i) << 1;
                    if (objArrCopyOf[i5] != null) {
                        i5 = (i3 << 1) + i4;
                        i4 += 2;
                        if (i5 >= objArrCopyOf.length) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, objArrCopyOf.length + 4);
                        }
                    }
                }
                objArrCopyOf[i5] = strA0j;
                objArrCopyOf[i5 + 1] = entryA13.getValue();
            }
        }
        C4XO c4xo = new C4XO();
        c4xo._hashMask = i2;
        c4xo._spillCount = i4;
        c4xo._hashArea = objArrCopyOf;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c4xo;
    }

    public Enum A04(String str) {
        Enum r1 = (Enum) this._enumsById.get(str);
        if (r1 != null || !this._isIgnoreCase) {
            return r1;
        }
        Iterator itA10 = AnonymousClass001.A10(this._enumsById);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            if (str.equalsIgnoreCase(AnonymousClass001.A0j(entryA13))) {
                return (Enum) entryA13.getValue();
            }
        }
        return null;
    }
}
