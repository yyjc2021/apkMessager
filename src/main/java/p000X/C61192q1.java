package p000X;

import com.facebook.tigon.TigonXplatService;
import java.io.IOException;
import java.io.InputStream;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.2q1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C61192q1 extends InputStream {
    public Throwable A00;
    public int A01;
    public long A02;
    public final TigonXplatService A03;
    public final ArrayList A04;
    public final Condition A05;
    public final ReentrantLock A06;
    public volatile boolean A07;
    public volatile boolean A08;

    public C61192q1(TigonXplatService tigonXplatService) {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.A06 = reentrantLock;
        this.A05 = reentrantLock.newCondition();
        this.A04 = new ArrayList();
        this.A07 = false;
        this.A00 = null;
        this.A08 = false;
        this.A03 = tigonXplatService;
    }

    private void A00() {
        ArrayList arrayList = this.A04;
        boolean z = !arrayList.isEmpty();
        if (!z) {
            AnonymousClass066.A05(z);
            throw C0RU.createAndThrow();
        }
        if (((Buffer) arrayList.get(0)).hasRemaining()) {
            return;
        }
        this.A03.releaseBodyBuffer((ByteBuffer) arrayList.remove(0));
    }

    public void A01() {
        try {
            ReentrantLock reentrantLock = this.A06;
            reentrantLock.lock();
            this.A07 = true;
            Throwable th = this.A00;
            this.A00 = th != null ? th : null;
            this.A05.signalAll();
            reentrantLock.unlock();
        } catch (Throwable th2) {
            this.A06.unlock();
            throw th2;
        }
    }

    public void A02(Throwable th) {
        try {
            ReentrantLock reentrantLock = this.A06;
            reentrantLock.lock();
            this.A07 = true;
            Throwable th2 = this.A00;
            if (th2 != null) {
                th = th2;
            }
            this.A00 = th;
            this.A05.signalAll();
            reentrantLock.unlock();
        } catch (Throwable th3) {
            this.A06.unlock();
            throw th3;
        }
    }

    public void A03(ByteBuffer byteBuffer) {
        try {
            ReentrantLock reentrantLock = this.A06;
            reentrantLock.lock();
            if (this.A07) {
                throw AnonymousClass001.A0P("Writing to closed buffer");
            }
            if (this.A08) {
                this.A03.releaseBodyBuffer(byteBuffer);
            } else {
                AnonymousClass066.A04(byteBuffer.remaining() == byteBuffer.capacity());
                if (byteBuffer.hasRemaining()) {
                    this.A04.add(byteBuffer);
                    this.A02 += byteBuffer.remaining();
                    this.A01 = Math.max(this.A01, available());
                    this.A05.signalAll();
                }
            }
            reentrantLock.unlock();
        } catch (Throwable th) {
            this.A06.unlock();
            throw th;
        }
    }

    @Override // java.io.InputStream
    public int available() {
        try {
            ReentrantLock reentrantLock = this.A06;
            reentrantLock.lock();
            Iterator it = this.A04.iterator();
            int iRemaining = 0;
            while (it.hasNext()) {
                iRemaining += ((ByteBuffer) it.next()).remaining();
            }
            reentrantLock.unlock();
            return iRemaining;
        } catch (Throwable th) {
            this.A06.unlock();
            throw th;
        }
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            ReentrantLock reentrantLock = this.A06;
            reentrantLock.lock();
            ArrayList arrayList = this.A04;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.A03.releaseBodyBuffer((ByteBuffer) it.next());
            }
            arrayList.clear();
            Throwable th = this.A00;
            if (th != null) {
                throw new IOException(th);
            }
            this.A08 = true;
            reentrantLock.unlock();
        } catch (Throwable th2) {
            this.A08 = true;
            this.A06.unlock();
            throw th2;
        }
    }

    public void finalize() {
        int iA03 = C0DX.A03(1912152921);
        A01();
        ArrayList arrayList = this.A04;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            this.A03.releaseBodyBuffer((ByteBuffer) it.next());
        }
        arrayList.clear();
        C0DX.A09(-843910672, iA03);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        Throwable th;
        ByteBuffer byteBuffer;
        try {
            ReentrantLock reentrantLock = this.A06;
            reentrantLock.lock();
            if (j <= 0) {
                reentrantLock.unlock();
                return 0L;
            }
            long j2 = j;
            while (j2 > 0) {
                ArrayList arrayList = this.A04;
                if (arrayList.isEmpty() || (byteBuffer = (ByteBuffer) arrayList.get(0)) == null) {
                    break;
                }
                int iMin = (int) Math.min(byteBuffer.remaining(), j2);
                byteBuffer.position(byteBuffer.position() + iMin);
                j2 -= iMin;
                A00();
            }
            if (j == j2 && (th = this.A00) != null) {
                throw new IOException(th);
            }
            long j3 = j - j2;
            reentrantLock.unlock();
            return j3;
        } catch (Throwable th2) {
            this.A06.unlock();
            throw th2;
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        ByteBuffer byteBuffer;
        try {
            ReentrantLock reentrantLock = this.A06;
            reentrantLock.lock();
            while (!this.A07 && this.A04.isEmpty()) {
                this.A05.awaitUninterruptibly();
            }
            if (this.A07 && this.A04.isEmpty()) {
                Throwable th = this.A00;
                if (th == null) {
                    reentrantLock.unlock();
                    return -1;
                }
                throw new IOException(th);
            }
            int i3 = 0;
            if (i2 > 0) {
                int i4 = i2;
                do {
                    ArrayList arrayList = this.A04;
                    if (arrayList.isEmpty() || (byteBuffer = (ByteBuffer) arrayList.get(0)) == null) {
                        break;
                    }
                    int iMin = Math.min(byteBuffer.remaining(), i4);
                    byteBuffer.get(bArr, i, iMin);
                    i4 -= iMin;
                    i += iMin;
                    A00();
                } while (i4 > 0);
                i3 = i2 - i4;
            }
            reentrantLock.unlock();
            return i3;
        } catch (Throwable th2) {
            this.A06.unlock();
            throw th2;
        }
    }

    @Override // java.io.InputStream
    public int read() {
        try {
            ReentrantLock reentrantLock = this.A06;
            reentrantLock.lock();
            while (!this.A07 && this.A04.isEmpty()) {
                this.A05.awaitUninterruptibly();
            }
            if (this.A07 && this.A04.isEmpty()) {
                Throwable th = this.A00;
                if (th == null) {
                    reentrantLock.unlock();
                    return -1;
                }
                throw new IOException(th);
            }
            ArrayList arrayList = this.A04;
            AnonymousClass066.A05(!arrayList.isEmpty());
            ByteBuffer byteBuffer = (ByteBuffer) arrayList.get(0);
            AnonymousClass066.A05(byteBuffer.hasRemaining());
            byte b = byteBuffer.get();
            A00();
            reentrantLock.unlock();
            return b;
        } catch (Throwable th2) {
            this.A06.unlock();
            throw th2;
        }
    }
}
