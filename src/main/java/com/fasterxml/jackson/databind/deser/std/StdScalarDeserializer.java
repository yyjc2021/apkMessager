package com.fasterxml.jackson.databind.deser.std;

import com.fasterxml.jackson.databind.deser.std.FromStringDeserializer;
import p000X.AbstractC78133k5;
import p000X.AbstractC83623uT;
import p000X.C38921mD;
import p000X.C4MV;
import p000X.EnumC39421nW;
import p000X.EnumC83733ug;

/* loaded from: classes3.dex */
public abstract class StdScalarDeserializer extends StdDeserializer {
    public static final long serialVersionUID = 1;

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC83733ug A0M() {
        return EnumC83733ug.CONSTANT;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Object A0Q(AbstractC78133k5 abstractC78133k5, C4MV c4mv, AbstractC83623uT abstractC83623uT) {
        int iA14;
        return ((this instanceof NumberDeserializers$NumberDeserializer) && ((iA14 = abstractC78133k5.A14()) == 6 || iA14 == 7 || iA14 == 8)) ? A0P(abstractC78133k5, c4mv) : abstractC83623uT.A08(abstractC78133k5, c4mv);
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return this instanceof NumberDeserializers$PrimitiveOrWrapperDeserializer ? ((NumberDeserializers$PrimitiveOrWrapperDeserializer) this)._logicalType : ((this instanceof NumberDeserializers$NumberDeserializer) || (this instanceof NumberDeserializers$BigIntegerDeserializer)) ? EnumC39421nW.Integer : ((this instanceof FromStringDeserializer.StringBuilderDeserializer) || (this instanceof FromStringDeserializer.StringBufferDeserializer)) ? EnumC39421nW.Textual : this instanceof EnumDeserializer ? EnumC39421nW.Enum : EnumC39421nW.OtherScalar;
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public Boolean A0W(C38921mD c38921mD) {
        return Boolean.FALSE;
    }
}
