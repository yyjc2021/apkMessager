package p000X;

import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* renamed from: X.Tch, reason: case insensitive filesystem */
/* loaded from: classes11.dex */
public abstract class AbstractC58789Tch implements InterfaceC60211UDq {
    public static final int A01;
    public String A00;

    static {
        Integer integer = Integer.getInteger("arrow.vector.max_allocation_bytes", Integer.MAX_VALUE);
        Preconditions.checkNotNull(integer);
        A01 = integer.intValue();
    }

    @Override // p000X.InterfaceC60211UDq
    public void clear() {
        C56476S9o c56476S9o = (C56476S9o) this;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(0);
        c56476S9o.A06 = byteBufferAllocate;
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        byteBufferAllocate.order(byteOrder);
        c56476S9o.A05.clear();
        c56476S9o.A01 = 0;
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(0);
        c56476S9o.A07 = byteBufferAllocate2;
        byteBufferAllocate2.order(byteOrder);
        c56476S9o.A02 = 0;
    }

    @Override // p000X.InterfaceC60211UDq, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        clear();
    }

    public String toString() {
        return AbstractC10760Rg.A0x(super.toString(), "[name = ", this.A00, ", ...]");
    }
}
