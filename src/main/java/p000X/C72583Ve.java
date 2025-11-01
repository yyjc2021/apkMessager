package p000X;

import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* renamed from: X.3Ve, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C72583Ve implements Closeable, C4JE {
    public int A00;
    public long A01;
    public ByteBuffer A02;

    private final void A00(C4JE c4je, int i) {
        if (!(c4je instanceof C72583Ve)) {
            throw AnonymousClass001.A0L("Cannot copy two incompatible MemoryChunks");
        }
        if (isClosed()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        C72583Ve c72583Ve = (C72583Ve) c4je;
        if (c72583Ve.isClosed()) {
            throw AnonymousClass001.A0P("Check failed.");
        }
        if (getByteBuffer() == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        AbstractC54242bO.A00(0, c72583Ve.A00, 0, i, this.A00);
        ByteBuffer byteBuffer = getByteBuffer();
        C24750yX.A0F(byteBuffer);
        byteBuffer.position(0);
        ByteBuffer byteBuffer2 = c72583Ve.getByteBuffer();
        if (byteBuffer2 == null) {
            throw AnonymousClass001.A0P("Required value was null.");
        }
        byteBuffer2.position(0);
        byte[] bArr = new byte[i];
        ByteBuffer byteBuffer3 = getByteBuffer();
        C24750yX.A0F(byteBuffer3);
        byteBuffer3.get(bArr, 0, i);
        byteBuffer2.put(bArr, 0, i);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, p000X.C4JE
    public synchronized void close() {
        this.A02 = null;
    }

    @Override // p000X.C4JE
    public void copy(int i, C4JE c4je, int i2, int i3) {
        C24750yX.A0G(c4je, 1);
        long uniqueId = c4je.getUniqueId();
        long j = this.A01;
        if (uniqueId == j) {
            Log.w("BufferMemoryChunk", AbstractC10760Rg.A12("Copying from BufferMemoryChunk ", Long.toHexString(j), " to BufferMemoryChunk ", Long.toHexString(uniqueId), " which are the same "));
            throw AnonymousClass001.A0L("Failed requirement.");
        }
        if (uniqueId < j) {
            synchronized (c4je) {
                synchronized (this) {
                    A00(c4je, i3);
                }
            }
        } else {
            synchronized (this) {
                synchronized (c4je) {
                    A00(c4je, i3);
                }
            }
        }
    }

    @Override // p000X.C4JE
    public synchronized ByteBuffer getByteBuffer() {
        return this.A02;
    }

    @Override // p000X.C4JE
    public long getNativePtr() {
        throw AnonymousClass001.A0q("Cannot get the pointer of a BufferMemoryChunk");
    }

    @Override // p000X.C4JE
    public int getSize() {
        return this.A00;
    }

    @Override // p000X.C4JE
    public long getUniqueId() {
        return this.A01;
    }

    @Override // p000X.C4JE
    public synchronized boolean isClosed() {
        return AnonymousClass001.A1T(getByteBuffer());
    }

    @Override // p000X.C4JE
    public synchronized byte read(int i) {
        ByteBuffer byteBuffer;
        if (isClosed()) {
            throw C18N.A0k();
        }
        if (i >= 0 && i < this.A00) {
            if (getByteBuffer() == null) {
                throw AnonymousClass001.A0O();
            }
            byteBuffer = getByteBuffer();
            C24750yX.A0F(byteBuffer);
        }
        throw AnonymousClass001.A0L("Failed requirement.");
        return byteBuffer.get(i);
    }

    @Override // p000X.C4JE
    public synchronized int write(int i, byte[] bArr, int i2, int i3) {
        int iMin;
        if (isClosed()) {
            throw C18N.A0k();
        }
        if (getByteBuffer() == null) {
            throw AnonymousClass001.A0O();
        }
        int i4 = this.A00;
        iMin = Math.min(Math.max(0, i4 - i), i3);
        AbstractC54242bO.A00(i, bArr.length, i2, iMin, i4);
        ByteBuffer byteBuffer = getByteBuffer();
        C24750yX.A0F(byteBuffer);
        byteBuffer.position(i);
        ByteBuffer byteBuffer2 = getByteBuffer();
        C24750yX.A0F(byteBuffer2);
        byteBuffer2.put(bArr, i2, iMin);
        return iMin;
    }

    @Override // p000X.C4JE
    public synchronized int read(int i, byte[] bArr, int i2, int i3) {
        int iMin;
        if (!isClosed()) {
            if (getByteBuffer() != null) {
                int i4 = this.A00;
                iMin = Math.min(Math.max(0, i4 - i), i3);
                AbstractC54242bO.A00(i, bArr.length, i2, iMin, i4);
                ByteBuffer byteBuffer = getByteBuffer();
                C24750yX.A0F(byteBuffer);
                byteBuffer.position(i);
                ByteBuffer byteBuffer2 = getByteBuffer();
                C24750yX.A0F(byteBuffer2);
                byteBuffer2.get(bArr, i2, iMin);
            } else {
                throw AnonymousClass001.A0O();
            }
        } else {
            throw C18N.A0k();
        }
        return iMin;
    }
}
