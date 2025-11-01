package p000X;

import java.io.InputStream;
import java.util.Queue;

/* renamed from: X.Oio, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51030Oio extends InputStream {
    public int A00;
    public int A01;
    public Queue A02;
    public boolean A03;

    public C51030Oio(int i) {
    }

    @Override // java.io.InputStream
    public synchronized int available() {
        return this.A00;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        int i3;
        C24750yX.A0G(bArr, 0);
        if (i2 == 0) {
            return 0;
        }
        synchronized (this) {
            i3 = -1;
            if (!this.A03 || this.A00 != 0) {
                while (!this.A03 && this.A02.isEmpty()) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        C18960nH.A0Q("[MP] ResponseBodyStream", e, "Interrupted while waiting for response body");
                    }
                }
                if (!this.A03 || this.A00 != 0) {
                    int iMin = (int) Math.min(i2, this.A00);
                    i3 = 0;
                    while (iMin > 0) {
                        Queue queue = this.A02;
                        byte[] bArr2 = (byte[]) queue.peek();
                        if (bArr2 == null) {
                            throw AnonymousClass001.A0T("Response body stream is in an invalid state: available bytes > 0, but no buffers remain");
                        }
                        int length = bArr2.length;
                        int i4 = this.A01;
                        int iMin2 = (int) Math.min(iMin, length - i4);
                        System.arraycopy(bArr2, i4, bArr, i, iMin2);
                        i3 += iMin2;
                        int i5 = this.A01 + iMin2;
                        this.A01 = i5;
                        i += iMin2;
                        iMin -= iMin2;
                        this.A00 -= iMin2;
                        if (i5 == length) {
                            queue.remove();
                            this.A01 = 0;
                        }
                    }
                }
            }
        }
        return i3;
    }

    public C51030Oio() {
        this.A02 = C18N.A11();
    }

    @Override // java.io.InputStream
    public int read() {
        byte[] bArr = new byte[1];
        if (read(bArr, 0, 1) == 1) {
            return bArr[0];
        }
        return -1;
    }
}
