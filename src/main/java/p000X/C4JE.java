package p000X;

import java.nio.ByteBuffer;

/* renamed from: X.4JE, reason: invalid class name */
/* loaded from: classes3.dex */
public interface C4JE {
    void close();

    void copy(int i, C4JE c4je, int i2, int i3);

    ByteBuffer getByteBuffer();

    long getNativePtr();

    int getSize();

    long getUniqueId();

    boolean isClosed();

    byte read(int i);

    int read(int i, byte[] bArr, int i2, int i3);

    int write(int i, byte[] bArr, int i2, int i3);
}
