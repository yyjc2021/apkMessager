package com.facebook.tigon;

import java.nio.ByteBuffer;

/* loaded from: classes9.dex */
public interface TigonBodyStream {
    void reportBodyLength(int i);

    void reportError(TigonError tigonError);

    int transferBytes(ByteBuffer byteBuffer, int i);

    int transferBytes(byte[] bArr, int i);

    void writeEOM();
}
