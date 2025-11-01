package com.fasterxml.jackson.databind.ser.std;

import com.fasterxml.jackson.databind.JsonSerializer;
import com.fasterxml.jackson.databind.annotation.JacksonStdImpl;
import p000X.AbstractC111145Jc;
import p000X.AbstractC90784Lo;
import p000X.C38801m1;
import p000X.C4MK;
import p000X.EnumC38811m2;
import p000X.InterfaceC55745Rnp;
import p000X.InterfaceC56093Rvi;
import redex.C$StoreFenceHelper;

@JacksonStdImpl
/* loaded from: classes2.dex */
public final class BooleanSerializer extends StdScalarSerializer implements InterfaceC55745Rnp {
    public static final long serialVersionUID = 1;
    public final boolean _forPrimitive;

    public final class AsNumber extends StdScalarSerializer implements InterfaceC55745Rnp {
        public static final long serialVersionUID = 1;
        public boolean _forPrimitive;

        @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.JsonSerializer
        public final void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) {
            c4mk.A1D(Boolean.TRUE.equals(obj));
        }

        @Override // com.fasterxml.jackson.databind.JsonSerializer
        public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
            c4mk.A0q(!Boolean.FALSE.equals(obj) ? 1 : 0);
        }

        @Override // p000X.InterfaceC55745Rnp
        public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) {
            C38801m1 c38801m1A02 = StdSerializer.A02(interfaceC56093Rvi, abstractC90784Lo, Boolean.class);
            return (c38801m1A02 == null || c38801m1A02._shape.A00()) ? this : new BooleanSerializer(this._forPrimitive);
        }
    }

    public BooleanSerializer(boolean z) {
        super(z ? Boolean.TYPE : Boolean.class);
        this._forPrimitive = z;
    }

    @Override // com.fasterxml.jackson.databind.ser.std.StdScalarSerializer, com.fasterxml.jackson.databind.JsonSerializer
    public final void A0C(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, AbstractC111145Jc abstractC111145Jc, Object obj) {
        c4mk.A1D(Boolean.TRUE.equals(obj));
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) {
        c4mk.A1D(Boolean.TRUE.equals(obj));
    }

    @Override // p000X.InterfaceC55745Rnp
    public JsonSerializer AJt(InterfaceC56093Rvi interfaceC56093Rvi, AbstractC90784Lo abstractC90784Lo) {
        C38801m1 c38801m1A02 = StdSerializer.A02(interfaceC56093Rvi, abstractC90784Lo, this._handledType);
        if (c38801m1A02 != null) {
            EnumC38811m2 enumC38811m2 = c38801m1A02._shape;
            if (enumC38811m2.A00()) {
                boolean z = this._forPrimitive;
                AsNumber asNumber = new AsNumber(z ? Boolean.TYPE : Boolean.class);
                asNumber._forPrimitive = z;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                return asNumber;
            }
            if (enumC38811m2 == EnumC38811m2.STRING) {
                return new ToStringSerializer(this._handledType, false);
            }
        }
        return this;
    }
}
