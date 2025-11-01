package p000X;

import com.google.common.base.Preconditions;
import dalvik.annotation.optimization.NeverInline;
import java.io.OutputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* renamed from: X.42R, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C42R extends OutputStream {
    public final ArrayList A00;
    public final boolean A01;

    @NeverInline
    public C42R(int i) {
        ArrayList arrayList = new ArrayList();
        this.A00 = arrayList;
        this.A01 = true;
        arrayList.add(ByteBuffer.allocateDirect(i));
    }

    private ByteBuffer A00() {
        boolean z = !this.A01;
        if (z) {
            ArrayList arrayList = this.A00;
            if (((Buffer) arrayList.get(arrayList.size() - 1)).remaining() == 0) {
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(1024);
                arrayList.add(byteBufferAllocateDirect);
                return byteBufferAllocateDirect;
            }
            z = false;
        }
        Preconditions.checkState(z);
        throw C0RU.createAndThrow();
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        ByteBuffer byteBufferA00 = (ByteBuffer) this.A00.get(r1.size() - 1);
        if (byteBufferA00.remaining() == 0) {
            byteBufferA00 = A00();
        }
        byteBufferA00.put((byte) i);
    }

    public C42R() {
        ArrayList arrayList = new ArrayList();
        this.A00 = arrayList;
        this.A01 = false;
        arrayList.add(ByteBuffer.allocateDirect(1024));
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        while (i2 > 0) {
            ByteBuffer byteBufferA00 = (ByteBuffer) this.A00.get(r1.size() - 1);
            if (byteBufferA00.remaining() == 0) {
                byteBufferA00 = A00();
            }
            int iMin = Math.min(byteBufferA00.remaining(), i2);
            byteBufferA00.put(bArr, i, iMin);
            i += iMin;
            i2 -= iMin;
        }
    }
}
