package com.fasterxml.jackson.databind.deser.std;

import java.io.IOException;
import java.nio.ByteBuffer;
import p000X.AbstractC78133k5;
import p000X.C38291lC;
import p000X.C4MV;
import p000X.EnumC39421nW;
import p000X.PdE;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class ByteBufferDeserializer extends StdScalarDeserializer {
    public static final long serialVersionUID = 1;

    public ByteBufferDeserializer() {
        super(ByteBuffer.class);
    }

    public static void A00(AbstractC78133k5 abstractC78133k5) {
        ByteBuffer.wrap(abstractC78133k5.A29(C38291lC.A01));
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object A0P(AbstractC78133k5 abstractC78133k5, C4MV c4mv) {
        return ByteBuffer.wrap(abstractC78133k5.A29(C38291lC.A01));
    }

    @Override // com.fasterxml.jackson.databind.JsonDeserializer
    public /* bridge */ /* synthetic */ Object A0R(AbstractC78133k5 abstractC78133k5, C4MV c4mv, Object obj) throws IOException {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        PdE pdE = new PdE();
        pdE.A00 = byteBuffer;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        abstractC78133k5.A1z(c4mv._config._base._defaultBase64, pdE);
        pdE.close();
        return byteBuffer;
    }

    @Override // com.fasterxml.jackson.databind.deser.std.StdScalarDeserializer, com.fasterxml.jackson.databind.JsonDeserializer
    public EnumC39421nW A0V() {
        return EnumC39421nW.Binary;
    }
}
