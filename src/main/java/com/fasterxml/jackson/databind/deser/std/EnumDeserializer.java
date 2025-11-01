package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.util.ArrayList;
import java.util.Optional;
import p000X.AbstractC10760Rg;
import p000X.AbstractC57752iI;
import p000X.AbstractC78133k5;
import p000X.AnonymousClass001;
import p000X.AnonymousClass588;
import p000X.C0RG;
import p000X.C0RU;
import p000X.C4MV;
import p000X.C4R4;
import p000X.C4XO;
import p000X.C4XS;
import p000X.EnumC38731lu;
import p000X.EnumC38841m5;
import p000X.EnumC38931mE;
import p000X.EnumC39391nP;
import p000X.EnumC39421nW;
import p000X.InterfaceC56093Rvi;
import p000X.InterfaceC882849j;
import redex.C$StoreFenceHelper;

@JacksonStdImpl
/* loaded from: classes3.dex */
public class EnumDeserializer extends StdScalarDeserializer implements InterfaceC882849j {
    public static final long serialVersionUID = 1;
    public Boolean _caseInsensitive;
    public Enum _enumDefaultValue;
    public Object[] _enumsByIndex;
    public boolean _isFromIntValue;
    public C4XO _lookupByEnumNaming;
    public C4XO _lookupByName;
    public volatile C4XO _lookupByToString;
    public Boolean _useDefaultValueForUnknownEnum;
    public Boolean _useNullForUnknownEnum;

    private boolean A00(C4MV c4mv) {
        if (this._enumDefaultValue == null) {
            return false;
        }
        Boolean bool = this._useDefaultValueForUnknownEnum;
        return bool != null ? bool.booleanValue() : c4mv.A0r(EnumC38931mE.A0K);
    }

    /* JADX WARN: Code restructure failed: missing block: B:221:0x013e, code lost:
    
        if (r1 != 1) goto L222;
     */
    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) throws NumberFormatException, C4R4 {
        char cCharAt;
        Object obj;
        EnumC38731lu enumC38731luA0N;
        Class clsA0Y;
        String str;
        Object objA00;
        Class clsA0Y2;
        if (!abstractC78133k5.A1b(EnumC39391nP.A0C)) {
            if (!abstractC78133k5.A1b(EnumC39391nP.A0B)) {
                if (abstractC78133k5.A1X()) {
                    clsA0Y2 = this._valueClass;
                } else {
                    if (abstractC78133k5.A1b(EnumC39391nP.A05)) {
                        return A0s(abstractC78133k5, c4mv);
                    }
                    clsA0Y2 = A0Y();
                }
                c4mv.A0Y(abstractC78133k5, clsA0Y2);
            } else if (!this._isFromIntValue) {
                int iA1f = abstractC78133k5.A1f();
                EnumC38731lu enumC38731luA0O = c4mv.A0O(EnumC39421nW.Enum, A0Y(), C0RG.A0C);
                if (enumC38731luA0O != EnumC38731lu.Fail) {
                    int iOrdinal = enumC38731luA0O.ordinal();
                    if (iOrdinal != 2) {
                        if (iOrdinal != 3) {
                            if (iA1f >= 0) {
                                Object[] objArr = this._enumsByIndex;
                                if (iA1f < objArr.length) {
                                    return objArr[iA1f];
                                }
                            }
                            if (!A00(c4mv)) {
                                Boolean bool = this._useNullForUnknownEnum;
                                if (!(bool != null ? bool.booleanValue() : c4mv.A0r(EnumC38931mE.A0J))) {
                                    c4mv.A0k(A0Y(), Integer.valueOf(iA1f), "index value outside legal index range [0..%s]", AnonymousClass001.A1Z(this._enumsByIndex.length - 1));
                                }
                            }
                        }
                        return this._enumDefaultValue;
                    }
                    return null;
                }
                if (c4mv.A0r(EnumC38931mE.A0C)) {
                    c4mv.A0k(A0Y(), Integer.valueOf(iA1f), "not allowed to deserialize Enum value out of number: disable DeserializationConfig.DeserializationFeature.FAIL_ON_NUMBERS_FOR_ENUMS to allow", new Object[0]);
                } else {
                    A11(c4mv, enumC38731luA0O, A0Y(), Integer.valueOf(iA1f), AbstractC10760Rg.A0i("Integer value (", ")", iA1f));
                }
            }
            throw C0RU.createAndThrow();
        }
        String strA24 = abstractC78133k5.A24();
        C4XO c4xoA03 = this._lookupByEnumNaming;
        if (c4xoA03 == null) {
            if (c4mv.A0r(EnumC38931mE.A0I)) {
                c4xoA03 = this._lookupByToString;
                if (c4xoA03 == null) {
                    synchronized (this) {
                        c4xoA03 = this._lookupByToString;
                        if (c4xoA03 == null) {
                            c4xoA03 = C4XS.A01(c4mv._config, A0Y()).A03();
                            this._lookupByToString = c4xoA03;
                        }
                    }
                }
            } else {
                c4xoA03 = this._lookupByName;
            }
        }
        Object objA002 = c4xoA03.A00(strA24);
        if (objA002 != null) {
            return objA002;
        }
        String strTrim = strA24.trim();
        if (strTrim != strA24 && (objA00 = c4xoA03.A00(strTrim)) != null) {
            return objA00;
        }
        String strTrim2 = strTrim.trim();
        if (strTrim2.isEmpty()) {
            if (!A00(c4mv)) {
                Boolean bool2 = this._useNullForUnknownEnum;
                if (!(bool2 != null ? bool2.booleanValue() : c4mv.A0r(EnumC38931mE.A0J))) {
                    boolean zIsEmpty = strTrim.isEmpty();
                    EnumC39421nW enumC39421nWA0V = A0V();
                    Class clsA0Y3 = A0Y();
                    if (zIsEmpty) {
                        enumC38731luA0N = c4mv.A0O(enumC39421nWA0V, clsA0Y3, C0RG.A1O);
                        clsA0Y = A0Y();
                        str = "empty String (\"\")";
                    } else {
                        enumC38731luA0N = c4mv.A0N(EnumC38731lu.Fail, enumC39421nWA0V, clsA0Y3);
                        clsA0Y = A0Y();
                        str = "blank String (all whitespace)";
                    }
                    A11(c4mv, enumC38731luA0N, clsA0Y, strTrim, str);
                    int iOrdinal2 = enumC38731luA0N.ordinal();
                    if (iOrdinal2 != 3) {
                    }
                }
                return null;
            }
            return this._enumDefaultValue;
        }
        if (Boolean.TRUE.equals(this._caseInsensitive)) {
            Object[] objArr2 = c4xoA03._hashArea;
            int length = objArr2.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    obj = null;
                    break;
                }
                Object obj2 = objArr2[i];
                if (obj2 != null && ((String) obj2).equalsIgnoreCase(strTrim2)) {
                    obj = objArr2[i + 1];
                    break;
                }
                i += 2;
            }
            if (obj != null) {
                return obj;
            }
        }
        if (!c4mv.A0r(EnumC38931mE.A0C) && !this._isFromIntValue && (cCharAt = strTrim2.charAt(0)) >= '0' && cCharAt <= '9' && (cCharAt != '0' || strTrim2.length() <= 1)) {
            try {
                int i2 = Integer.parseInt(strTrim2);
                if (!c4mv._config.A09(EnumC38841m5.A04)) {
                    c4mv.A0m(A0Y(), strTrim2, "value looks like quoted Enum index, but `MapperFeature.ALLOW_COERCION_OF_SCALARS` prevents use", new Object[0]);
                    throw C0RU.createAndThrow();
                }
                if (i2 >= 0) {
                    Object[] objArr3 = this._enumsByIndex;
                    if (i2 < objArr3.length) {
                        return objArr3[i2];
                    }
                }
            } catch (NumberFormatException unused) {
            }
        }
        if (!A00(c4mv)) {
            Boolean bool3 = this._useNullForUnknownEnum;
            if (!(bool3 != null ? bool3.booleanValue() : c4mv.A0r(EnumC38931mE.A0J))) {
                Class clsA0Y4 = A0Y();
                Object[] objArr4 = c4xoA03._hashArea;
                int length2 = objArr4.length;
                ArrayList arrayListA0u = AnonymousClass001.A0u(length2 >> 2);
                for (int i3 = 0; i3 < length2; i3 += 2) {
                    Object obj3 = objArr4[i3];
                    if (obj3 != null) {
                        arrayListA0u.add(obj3);
                    }
                }
                c4mv.A0m(clsA0Y4, strTrim2, "not one of the values accepted for Enum class: %s", arrayListA0u);
                throw C0RU.createAndThrow();
            }
            return null;
        }
        return this._enumDefaultValue;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0U(C4MV c4mv) {
        return this._enumDefaultValue;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public boolean A0X() {
        return true;
    }

    @Override // p000X.InterfaceC882849j
    public JsonDeserializer AJs(InterfaceC56093Rvi interfaceC56093Rvi, C4MV c4mv) {
        Object objOrElse = Optional.ofNullable(A0m(AnonymousClass588.A00, interfaceC56093Rvi, c4mv, A0Y())).orElse(this._caseInsensitive);
        Boolean bool = (Boolean) Optional.ofNullable(A0m(AnonymousClass588.A03, interfaceC56093Rvi, c4mv, A0Y())).orElse(this._useDefaultValueForUnknownEnum);
        Boolean bool2 = (Boolean) Optional.ofNullable(A0m(AnonymousClass588.A02, interfaceC56093Rvi, c4mv, A0Y())).orElse(this._useNullForUnknownEnum);
        if (AbstractC57752iI.A00(this._caseInsensitive, objOrElse) && AbstractC57752iI.A00(this._useDefaultValueForUnknownEnum, bool) && AbstractC57752iI.A00(this._useNullForUnknownEnum, bool2)) {
            return this;
        }
        EnumDeserializer enumDeserializer = new EnumDeserializer(this);
        enumDeserializer._lookupByName = this._lookupByName;
        enumDeserializer._enumsByIndex = this._enumsByIndex;
        enumDeserializer._enumDefaultValue = this._enumDefaultValue;
        enumDeserializer._caseInsensitive = Boolean.valueOf(Boolean.TRUE.equals(objOrElse));
        enumDeserializer._isFromIntValue = this._isFromIntValue;
        enumDeserializer._useDefaultValueForUnknownEnum = bool;
        enumDeserializer._useNullForUnknownEnum = bool2;
        enumDeserializer._lookupByEnumNaming = this._lookupByEnumNaming;
        enumDeserializer._lookupByToString = this._lookupByToString;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return enumDeserializer;
    }
}
