package com.fasterxml.jackson.databind.ser.std;

import java.io.IOException;
import java.nio.ByteBuffer;
import p000X.AbstractC90784Lo;
import p000X.C38291lC;
import p000X.C4MK;
import p000X.Pd8;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public class ByteBufferSerializer extends StdScalarSerializer {
    public ByteBufferSerializer() {
        super(ByteBuffer.class);
    }

    @Override // com.fasterxml.jackson.databind.JsonSerializer
    public /* bridge */ /* synthetic */ void A0D(C4MK c4mk, AbstractC90784Lo abstractC90784Lo, Object obj) throws IOException {
        ByteBuffer byteBuffer = (ByteBuffer) obj;
        if (byteBuffer.hasArray()) {
            int iPosition = byteBuffer.position();
            c4mk.A0w(C38291lC.A01, byteBuffer.array(), byteBuffer.arrayOffset() + iPosition, byteBuffer.limit() - iPosition);
            return;
        }
        ByteBuffer byteBufferAsReadOnlyBuffer = byteBuffer.asReadOnlyBuffer();
        Pd8 pd8 = new Pd8();
        pd8.A00 = byteBufferAsReadOnlyBuffer;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        c4mk.A10(pd8, byteBufferAsReadOnlyBuffer.remaining());
        pd8.close();
    }
}
