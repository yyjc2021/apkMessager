package com.facebook.proxygen.utils;

import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import org.apache.http.HttpEntityEnclosingRequest;
import p000X.AnonymousClass001;

/* loaded from: classes10.dex */
public class RequestDefragmentingOutputStream extends OutputStream {
    public static final int BODY_BUFFER_SIZE = 4096;
    public final byte[] mBuffer;
    public boolean mClosed;
    public OutputStream mFallbackOutputStream;
    public final HandlerInterface mHandlerInterface;
    public boolean mHeadersSent;
    public int mPosition;
    public final HttpEntityEnclosingRequest mRequest;
    public boolean mSkipBufferedOutputStream;
    public final int mStreamingBufferSize;

    public interface HandlerInterface {
        boolean sendBody(byte[] bArr, int i, int i2);

        boolean sendEOM();

        boolean sendHeaders(HttpEntityEnclosingRequest httpEntityEnclosingRequest);

        boolean sendRequestWithBodyAndEom(HttpEntityEnclosingRequest httpEntityEnclosingRequest, byte[] bArr, int i, int i2);
    }

    public RequestDefragmentingOutputStream(HandlerInterface handlerInterface, HttpEntityEnclosingRequest httpEntityEnclosingRequest, byte[] bArr, int i, boolean z) {
        this.mHandlerInterface = handlerInterface;
        this.mRequest = httpEntityEnclosingRequest;
        this.mBuffer = bArr;
        this.mStreamingBufferSize = i;
        this.mSkipBufferedOutputStream = z;
    }

    private boolean canBufferMoreBytes(int i) {
        return i <= this.mBuffer.length - this.mPosition;
    }

    private void checkStreamIsNotClosed() throws IOException {
        if (this.mClosed) {
            throw AnonymousClass001.A0H("writeEomIfNecessary was already called on the stream");
        }
    }

    private void fallbackToStreaming(byte[] bArr, int i, int i2) throws IOException {
        if (!this.mHandlerInterface.sendHeaders(this.mRequest)) {
            throw new IOException();
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FallbackOutputStream(), this.mStreamingBufferSize);
        this.mFallbackOutputStream = bufferedOutputStream;
        bufferedOutputStream.write(this.mBuffer, 0, this.mPosition);
        this.mFallbackOutputStream.write(bArr, i, i2);
    }

    private void flushBuffer() throws IOException {
        int i = this.mPosition;
        if (i > 0 && !this.mHandlerInterface.sendBody(this.mBuffer, 0, i)) {
            throw new IOException();
        }
    }

    private void flushBufferIfNeeded() throws IOException {
        if (this.mPosition == 4096) {
            flushBuffer();
            this.mPosition = 0;
        }
    }

    private void sendHeadersIfNotSent() throws IOException {
        if (this.mHeadersSent) {
            return;
        }
        if (!this.mHandlerInterface.sendHeaders(this.mRequest)) {
            throw new IOException();
        }
        this.mHeadersSent = true;
    }

    @Override // java.io.OutputStream
    public synchronized void write(int i) {
        checkStreamIsNotClosed();
        if (this.mSkipBufferedOutputStream) {
            write(new byte[]{(byte) i});
        } else {
            OutputStream outputStream = this.mFallbackOutputStream;
            if (outputStream != null) {
                outputStream.write(i);
            } else if (canBufferMoreBytes(1)) {
                byte[] bArr = this.mBuffer;
                int i2 = this.mPosition;
                bArr[i2] = (byte) i;
                this.mPosition = i2 + 1;
            } else {
                fallbackToStreaming(new byte[]{(byte) i}, 0, 1);
            }
        }
    }

    public synchronized void writeEomIfNecessary() {
        checkStreamIsNotClosed();
        this.mClosed = true;
        if (this.mSkipBufferedOutputStream) {
            flushBuffer();
            if (!this.mHandlerInterface.sendEOM()) {
                throw new IOException();
            }
        } else {
            OutputStream outputStream = this.mFallbackOutputStream;
            if (outputStream != null) {
                outputStream.flush();
                if (!this.mHandlerInterface.sendEOM()) {
                }
            } else if (!this.mHandlerInterface.sendRequestWithBodyAndEom(this.mRequest, this.mBuffer, 0, this.mPosition)) {
            }
        }
    }

    public class FallbackOutputStream extends OutputStream {
        public FallbackOutputStream() {
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            if (!RequestDefragmentingOutputStream.this.mHandlerInterface.sendBody(new byte[]{(byte) i}, 0, 1)) {
                throw new IOException();
            }
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            if (RequestDefragmentingOutputStream.this.mHandlerInterface.sendBody(bArr, i, i2)) {
            } else {
                throw new IOException();
            }
        }
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr, int i, int i2) {
        checkStreamIsNotClosed();
        if (this.mSkipBufferedOutputStream) {
            sendHeadersIfNotSent();
            while (i2 > 0) {
                flushBufferIfNeeded();
                int i3 = this.mPosition;
                int iMin = Math.min(4096 - i3, i2);
                System.arraycopy(bArr, i, this.mBuffer, i3, iMin);
                this.mPosition += iMin;
                i += iMin;
                i2 -= iMin;
            }
        } else {
            OutputStream outputStream = this.mFallbackOutputStream;
            if (outputStream != null) {
                outputStream.write(bArr, i, i2);
            } else if (!canBufferMoreBytes(i2)) {
                fallbackToStreaming(bArr, i, i2);
            } else {
                System.arraycopy(bArr, i, this.mBuffer, this.mPosition, i2);
                this.mPosition += i2;
            }
        }
    }

    @Override // java.io.OutputStream
    public synchronized void write(byte[] bArr) {
        checkStreamIsNotClosed();
        write(bArr, 0, bArr.length);
    }
}
