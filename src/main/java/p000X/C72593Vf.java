package p000X;

import android.os.SharedMemory;
import android.util.Log;
import java.io.Closeable;
import java.nio.ByteBuffer;
import redex.C$StoreFenceHelper;

/* renamed from: X.3Vf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C72593Vf implements Closeable, C4JE {
    public SharedMemory A01 = null;
    public ByteBuffer A02 = null;
    public long A00 = System.identityHashCode(this);

    public C72593Vf() {
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
    }

    public static int A00(C72593Vf c72593Vf, byte[] bArr, int i, int i2, int i3) {
        C0CO.A02(bArr);
        C0CO.A02(c72593Vf.A02);
        int iMin = Math.min(Math.max(0, c72593Vf.getSize() - i), i2);
        AbstractC54242bO.A00(i, bArr.length, i3, iMin, c72593Vf.getSize());
        c72593Vf.A02.position(i);
        return iMin;
    }

    private void A01(C4JE c4je, int i) {
        if (!(c4je instanceof C72593Vf)) {
            throw AnonymousClass001.A0L("Cannot copy two incompatible MemoryChunks");
        }
        C0CO.A04(!isClosed());
        C0CO.A04(!c4je.isClosed());
        C0CO.A02(this.A02);
        C0CO.A02(c4je.getByteBuffer());
        AbstractC54242bO.A00(0, c4je.getSize(), 0, i, getSize());
        this.A02.position(0);
        c4je.getByteBuffer().position(0);
        byte[] bArr = new byte[i];
        this.A02.get(bArr, 0, i);
        c4je.getByteBuffer().put(bArr, 0, i);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, p000X.C4JE
    public synchronized void close() {
        if (!isClosed()) {
            SharedMemory sharedMemory = this.A01;
            if (sharedMemory != null) {
                sharedMemory.close();
            }
            ByteBuffer byteBuffer = this.A02;
            if (byteBuffer != null) {
                SharedMemory.unmap(byteBuffer);
            }
            this.A02 = null;
            this.A01 = null;
        }
    }

    @Override // p000X.C4JE
    public void copy(int i, C4JE c4je, int i2, int i3) {
        C0CO.A02(c4je);
        long uniqueId = c4je.getUniqueId();
        long j = this.A00;
        if (uniqueId == j) {
            Log.w("AshmemMemoryChunk", AbstractC10760Rg.A12("Copying from AshmemMemoryChunk ", Long.toHexString(j), " to AshmemMemoryChunk ", Long.toHexString(uniqueId), " which are the same "));
            C0CO.A01(C18N.A0g());
            throw C0RU.createAndThrow();
        }
        if (uniqueId < j) {
            synchronized (c4je) {
                synchronized (this) {
                    A01(c4je, i3);
                }
            }
        } else {
            synchronized (this) {
                synchronized (c4je) {
                    A01(c4je, i3);
                }
            }
        }
    }

    @Override // p000X.C4JE
    public ByteBuffer getByteBuffer() {
        return this.A02;
    }

    @Override // p000X.C4JE
    public long getNativePtr() {
        throw AnonymousClass001.A0q("Cannot get the pointer of an  AshmemMemoryChunk");
    }

    @Override // p000X.C4JE
    public int getSize() {
        C0CO.A02(this.A01);
        return this.A01.getSize();
    }

    @Override // p000X.C4JE
    public long getUniqueId() {
        return this.A00;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000a  */
    @Override // p000X.C4JE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized boolean isClosed() {
        boolean z;
        if (this.A02 != null) {
            z = this.A01 == null;
        }
        return z;
    }

    @Override // p000X.C4JE
    public synchronized byte read(int i) {
        C0CO.A04(!isClosed());
        C18N.A1T(C18O.A1S(i));
        C18N.A1T(i < getSize());
        C0CO.A02(this.A02);
        return this.A02.get(i);
    }

    @Override // p000X.C4JE
    public synchronized int write(int i, byte[] bArr, int i2, int i3) {
        int iA00;
        iA00 = A00(this, bArr, i, i3, i2);
        this.A02.put(bArr, i2, iA00);
        return iA00;
    }

    @Override // p000X.C4JE
    public synchronized int read(int i, byte[] bArr, int i2, int i3) {
        int iA00;
        iA00 = A00(this, bArr, i, i3, i2);
        this.A02.get(bArr, i2, iA00);
        return iA00;
    }
}
