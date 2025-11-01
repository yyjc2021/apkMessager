package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.ser.std.NumberSerializer;
import java.math.BigDecimal;
import p000X.AbstractC90784Lo;
import p000X.C38801m1;
import p000X.EnumC39101mb;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;

/* loaded from: classes2.dex */
public abstract class NumberSerializers$Base extends StdScalarSerializer implements InterfaceC55745Rnp {
    public final boolean _isInt;
    public final EnumC39101mb _numberType;
    public final String _schemaType;

    public NumberSerializers$Base(EnumC39101mb enumC39101mb, Class cls, String str) {
        super(cls);
        this._numberType = enumC39101mb;
        this._schemaType = str;
        this._isInt = enumC39101mb == EnumC39101mb.INT || enumC39101mb == EnumC39101mb.LONG || enumC39101mb == EnumC39101mb.BIG_INTEGER;
    }

    @Override // p000X.InterfaceC55745Rnp
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) {
        C38801m1 c38801m1A02 = StdSerializer.A02(interfaceC56093Rvi, abstractC90784Lo, this._handledType);
        return (c38801m1A02 == null || c38801m1A02._shape.ordinal() != 8) ? this : this._handledType == BigDecimal.class ? NumberSerializer.BigDecimalAsStringSerializer.A00 : ToStringSerializer.A00;
    }
}
