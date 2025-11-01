package com.fasterxml.jackson.databind.ser.std;

import java.io.IOException;
import p000X.AbstractC90784Lo;
import p000X.C38791m0;
import p000X.C4MK;
import p000X.C54711RJr;
import p000X.EnumC38901mB;

/* loaded from: classes3.dex */
public class StdKeySerializers$EnumKeySerializer extends StdSerializer {
    public C54711RJr _values;
    public C54711RJr _valuesByEnumNaming;

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws IOException {
        String strValueOf;
        EnumC38901mB enumC38901mB = EnumC38901mB.WRITE_ENUMS_USING_TO_STRING;
        C38791m0 c38791m0 = abstractC90784Lo._config;
        if (!c38791m0.A0I(enumC38901mB)) {
            Enum r5 = (Enum) obj;
            C54711RJr c54711RJr = this._valuesByEnumNaming;
            if (c54711RJr == null) {
                if (c38791m0.A0I(EnumC38901mB.WRITE_ENUM_KEYS_USING_INDEX)) {
                    strValueOf = String.valueOf(r5.ordinal());
                } else {
                    c54711RJr = this._values;
                }
            }
            c4mk.A0y(c54711RJr._textual[r5.ordinal()]);
            return;
        }
        strValueOf = obj.toString();
        c4mk.A16(strValueOf);
    }
}
