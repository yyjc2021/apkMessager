package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.io.IOException;
import p000X.AbstractC57752iI;
import p000X.AbstractC72713Vx;
import p000X.AbstractC90784Lo;
import p000X.AnonymousClass447;
import p000X.C18O;
import p000X.C38381lL;
import p000X.C38421lP;
import p000X.C38491lW;
import p000X.C38791m0;
import p000X.C38801m1;
import p000X.C4MK;
import p000X.C54711RJr;
import p000X.C92504Ul;
import p000X.EnumC38761lx;
import p000X.EnumC38811m2;
import p000X.EnumC38901mB;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;
import redex.C$StoreFenceHelper;

@JacksonStdImpl
/* loaded from: classes10.dex */
public class EnumSerializer extends StdScalarSerializer implements InterfaceC55745Rnp {
    public static final long serialVersionUID = 1;
    public Boolean _serializeAsIndex;
    public C54711RJr _values;
    public C54711RJr _valuesByEnumNaming;
    public C54711RJr _valuesByToString;

    public static EnumSerializer A00(C38801m1 c38801m1, C38791m0 c38791m0, C38421lP c38421lP, Class cls) {
        C38381lL c38381lL = c38421lP.A07;
        C54711RJr c54711RJrA00 = C54711RJr.A00(c38791m0, c38381lL);
        C92504Ul.A00(c38791m0.A02().A0k(c38381lL), c38791m0.A07());
        AbstractC72713Vx abstractC72713VxA02 = c38791m0.A02();
        boolean zA00 = c38791m0._datatypeFeatures.A00(EnumC38761lx.WRITE_ENUMS_TO_LOWERCASE);
        Class cls2 = c38381lL.A05;
        Enum[] enumArrA01 = C54711RJr.A01(cls2);
        int length = enumArrA01.length;
        String[] strArr = new String[length];
        if (abstractC72713VxA02 != null) {
            abstractC72713VxA02.A0t(c38381lL, enumArrA01, strArr);
        }
        AnonymousClass447[] anonymousClass447Arr = new AnonymousClass447[length];
        for (int i = 0; i < length; i++) {
            String lowerCase = strArr[i];
            if (lowerCase == null && (lowerCase = enumArrA01[i].toString()) == null) {
                lowerCase = "";
            }
            if (zA00) {
                lowerCase = lowerCase.toLowerCase();
            }
            anonymousClass447Arr[i] = new C38491lW(lowerCase);
        }
        C54711RJr c54711RJr = new C54711RJr();
        c54711RJr._enumClass = cls2;
        c54711RJr._values = (Enum[]) cls2.getEnumConstants();
        c54711RJr._textual = anonymousClass447Arr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        Boolean boolA01 = A01(c38801m1, null, cls, true);
        EnumSerializer enumSerializer = new EnumSerializer(c54711RJrA00._enumClass);
        enumSerializer._values = c54711RJrA00;
        enumSerializer._serializeAsIndex = boolA01;
        enumSerializer._valuesByEnumNaming = null;
        enumSerializer._valuesByToString = c54711RJr;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return enumSerializer;
    }

    public static Boolean A01(C38801m1 c38801m1, Boolean bool, Class cls, boolean z) {
        EnumC38811m2 enumC38811m2 = c38801m1._shape;
        if (enumC38811m2 == null || enumC38811m2 == EnumC38811m2.ANY || enumC38811m2 == EnumC38811m2.SCALAR) {
            return bool;
        }
        if (enumC38811m2 == EnumC38811m2.STRING || enumC38811m2 == EnumC38811m2.NATURAL) {
            return Boolean.FALSE;
        }
        if (enumC38811m2.A00() || enumC38811m2 == EnumC38811m2.ARRAY) {
            return Boolean.TRUE;
        }
        throw C18O.A0T("Unsupported serialization shape (%s) for Enum %s, not supported as %s annotation", new Object[]{enumC38811m2, cls.getName(), z ? "class" : "property"});
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws IOException {
        Enum r5 = (Enum) obj;
        C54711RJr c54711RJr = this._valuesByEnumNaming;
        if (c54711RJr == null) {
            Boolean bool = this._serializeAsIndex;
            if (bool != null ? bool.booleanValue() : abstractC90784Lo._config.A0I(EnumC38901mB.WRITE_ENUMS_USING_INDEX)) {
                c4mk.A0q(r5.ordinal());
                return;
            }
            c54711RJr = abstractC90784Lo._config.A0I(EnumC38901mB.WRITE_ENUMS_USING_TO_STRING) ? this._valuesByToString : this._values;
        }
        c4mk.A0z(c54711RJr._textual[r5.ordinal()]);
    }

    @Override // p000X.InterfaceC55745Rnp
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) {
        C38801m1 c38801m1A02 = StdSerializer.A02(interfaceC56093Rvi, abstractC90784Lo, this._handledType);
        if (c38801m1A02 != null) {
            Class cls = this._handledType;
            Boolean bool = this._serializeAsIndex;
            Boolean boolA01 = A01(c38801m1A02, bool, cls, false);
            if (!AbstractC57752iI.A00(boolA01, bool)) {
                C54711RJr c54711RJr = this._values;
                C54711RJr c54711RJr2 = this._valuesByEnumNaming;
                C54711RJr c54711RJr3 = this._valuesByToString;
                EnumSerializer enumSerializer = new EnumSerializer(c54711RJr._enumClass);
                enumSerializer._values = c54711RJr;
                enumSerializer._serializeAsIndex = boolA01;
                enumSerializer._valuesByEnumNaming = c54711RJr2;
                enumSerializer._valuesByToString = c54711RJr3;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return enumSerializer;
            }
        }
        return this;
    }
}
