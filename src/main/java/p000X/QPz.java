package p000X;

import com.facebook.traffic.monitor.impl.SimpleTrafficTransportMonitor;
import java.nio.ByteBuffer;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes10.dex */
public final class QPz {
    public int A00;
    public Object A01;
    public ConcurrentLinkedDeque A02;
    public AtomicBoolean A03;
    public AtomicBoolean A04;
    public AtomicInteger A05;

    private final ByteBuffer A00(int i) throws C52140Pco {
        ByteBuffer byteBuffer;
        if (this.A04.get()) {
            throw new C52140Pco("ByteBufferCache has been disposed");
        }
        while (true) {
            AtomicInteger atomicInteger = this.A05;
            int i2 = atomicInteger.get();
            if (i2 == this.A00) {
                if (!this.A03.get()) {
                    return null;
                }
            } else if (atomicInteger.compareAndSet(i2, i2 + 1)) {
                break;
            }
        }
        do {
            byteBuffer = (ByteBuffer) this.A02.poll();
            if (byteBuffer == null) {
                return ByteBuffer.allocateDirect((i * 1500) / SimpleTrafficTransportMonitor.INSTANCE_KEY_CACHE_SIZE);
            }
        } while (byteBuffer.capacity() < i);
        byteBuffer.clear();
        return byteBuffer;
    }

    public final ByteBuffer A01(ByteBuffer byteBuffer) throws C52140Pco {
        int iRemaining = byteBuffer.remaining();
        ByteBuffer byteBufferA00 = A00(iRemaining);
        if (byteBufferA00 == null) {
            do {
                byteBufferA00 = A00(iRemaining);
                if (byteBufferA00 == null) {
                    Object obj = this.A01;
                    synchronized (obj) {
                        while (this.A05.get() == this.A00 && !this.A03.get() && !this.A04.get()) {
                            obj.wait();
                        }
                    }
                }
            } while (!this.A04.get());
            throw new C52140Pco("ByteBufferCache has been disposed");
        }
        byteBufferA00.put(byteBuffer);
        byteBufferA00.flip();
        return byteBufferA00;
    }

    public final void A02(ByteBuffer byteBuffer) {
        AtomicInteger atomicInteger;
        int i;
        do {
            atomicInteger = this.A05;
            i = atomicInteger.get();
            if (i == 0) {
                return;
            }
        } while (!atomicInteger.compareAndSet(i, i - 1));
        this.A02.add(byteBuffer);
        if (i == this.A00) {
            Object obj = this.A01;
            synchronized (obj) {
                obj.notify();
            }
        }
    }
}
