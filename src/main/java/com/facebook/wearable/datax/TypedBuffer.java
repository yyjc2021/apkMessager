package com.facebook.wearable.datax;

import dalvik.annotation.optimization.NeverInline;
import java.nio.ByteBuffer;
import p000X.AbstractC50862Ofx;
import p000X.AnonymousClass001;
import p000X.C24750yX;
import p000X.C40466JFl;

/* loaded from: classes8.dex */
public final class TypedBuffer {
    public static final C40466JFl Companion = new C40466JFl();
    public ByteBuffer bytes;
    public final int type;

    public TypedBuffer(int i, ByteBuffer byteBuffer) {
        C24750yX.A0G(byteBuffer, 2);
        this.type = i;
        if (!byteBuffer.isDirect()) {
            throw AnonymousClass001.A0P(AbstractC50862Ofx.A00(144));
        }
        this.bytes = byteBuffer;
    }

    @NeverInline
    public final int getSize() {
        ByteBuffer byteBuffer = this.bytes;
        if (byteBuffer != null) {
            return byteBuffer.limit();
        }
        return 0;
    }
}
