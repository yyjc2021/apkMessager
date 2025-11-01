package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import java.math.BigDecimal;
import java.math.BigInteger;
import p000X.AbstractC90784Lo;
import p000X.C0RU;
import p000X.C38801m1;
import p000X.C4MK;
import p000X.C79333mP;
import p000X.EnumC38481lV;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;

@JacksonStdImpl
/* loaded from: classes2.dex */
public class NumberSerializer extends StdScalarSerializer implements InterfaceC55745Rnp {
    public static final NumberSerializer A00 = new NumberSerializer(Number.class);
    public final boolean _isInt;

    public final class BigDecimalAsStringSerializer extends ToStringSerializerBase {
        public static final BigDecimalAsStringSerializer A00 = new BigDecimalAsStringSerializer();

        public BigDecimalAsStringSerializer() {
            super(BigDecimal.class, false);
        }

        @Override // com.fasterxml.jackson.databind.ser.std.ToStringSerializerBase, com.fasterxml.jackson.databind.JsonSerializer
        public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws C79333mP {
            String string;
            if (c4mk.A0d(EnumC38481lV.WRITE_BIGDECIMAL_AS_PLAIN)) {
                BigDecimal bigDecimal = (BigDecimal) obj;
                int iScale = bigDecimal.scale();
                if (iScale < -9999 || iScale > 9999) {
                    abstractC90784Lo.A0a(String.format("Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]", Integer.valueOf(bigDecimal.scale()), 9999, 9999));
                    throw C0RU.createAndThrow();
                }
                string = bigDecimal.toPlainString();
            } else {
                string = obj.toString();
            }
            c4mk.A1A(string);
        }
    }

    public NumberSerializer(Class cls) {
        super(cls);
        this._isInt = cls == BigInteger.class;
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        Number number = (Number) obj;
        if (number instanceof BigDecimal) {
            c4mk.A1B((BigDecimal) number);
            return;
        }
        if (number instanceof BigInteger) {
            c4mk.A1C((BigInteger) number);
            return;
        }
        if (number instanceof Long) {
            c4mk.A0u(number.longValue());
            return;
        }
        if (number instanceof Double) {
            c4mk.A0o(number.doubleValue());
            return;
        }
        if (number instanceof Float) {
            c4mk.A0p(number.floatValue());
        } else if ((number instanceof Integer) || (number instanceof Byte) || (number instanceof Short)) {
            c4mk.A0q(number.intValue());
        } else {
            c4mk.A17(number.toString());
        }
    }

    @Override // p000X.InterfaceC55745Rnp
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) {
        C38801m1 c38801m1A02 = StdSerializer.A02(interfaceC56093Rvi, abstractC90784Lo, this._handledType);
        return (c38801m1A02 == null || c38801m1A02._shape.ordinal() != 8) ? this : this._handledType == BigDecimal.class ? BigDecimalAsStringSerializer.A00 : ToStringSerializer.A00;
    }
}
