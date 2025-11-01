package com.facebook.proxygen;

import java.io.IOException;
import java.io.InputStream;
import p000X.AnonymousClass001;
import p000X.C18O;

/* loaded from: classes2.dex */
public class ReadBufferInputStream extends InputStream {
    public static final long WAIT_FOR_BODY_TIMEOUT = 1000;
    public final ReadBuffer mBuffer;
    public boolean mClosed;
    public HttpNetworkException mNetworkException;

    public ReadBufferInputStream(ReadBuffer readBuffer) {
        this.mBuffer = readBuffer;
    }

    private void checkNotClosed() throws IOException {
        if (this.mClosed) {
            throw AnonymousClass001.A0H("Buffer is Closed");
        }
    }

    @Override // java.io.InputStream
    public synchronized int available() {
        return this.mBuffer.size();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (!this.mClosed) {
            this.mBuffer.close();
            this.mClosed = true;
        }
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    public synchronized void onBody() {
        notifyAll();
    }

    public synchronized void onEOM() {
        notifyAll();
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public void reset() {
        throw AnonymousClass001.A0p();
    }

    public synchronized void setError(HttpNetworkException httpNetworkException) {
        this.mNetworkException = httpNetworkException;
        notifyAll();
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        throw AnonymousClass001.A0p();
    }

    @Override // java.io.InputStream
    public synchronized int read(byte[] bArr, int i, int i2) {
        int i3;
        checkNotClosed();
        HttpNetworkException httpNetworkException = this.mNetworkException;
        if (httpNetworkException == null) {
            i3 = this.mBuffer.read(bArr, i, i2);
            while (i3 == 0) {
                try {
                    wait(1000L);
                } catch (InterruptedException unused) {
                }
                HttpNetworkException httpNetworkException2 = this.mNetworkException;
                if (httpNetworkException2 == null) {
                    i3 = this.mBuffer.read(bArr, i, i2);
                } else {
                    throw httpNetworkException2;
                }
            }
        } else {
            throw httpNetworkException;
        }
        return i3;
    }

    @Override // java.io.InputStream
    public synchronized int read() {
        byte b;
        byte[] bArr = new byte[1];
        int i = read(bArr, 0, 1);
        b = -1;
        if (i != -1) {
            if (i == 1) {
                b = bArr[0];
            } else {
                throw C18O.A0V("n=", i);
            }
        }
        return b;
    }
}
