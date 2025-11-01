package com.facebook.proxygen;

import com.facebook.proxygen.utils.RequestDefragmentingOutputStream;
import java.io.BufferedOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.ArrayList;
import org.apache.http.HttpEntity;
import org.apache.http.HttpEntityEnclosingRequest;
import org.apache.http.client.methods.HttpUriRequest;
import p000X.AnonymousClass001;
import p000X.C18M;
import p000X.ECF;

/* loaded from: classes10.dex */
public class HTTPRequestHandler {
    public static final byte[] EMPTY_BYTE_ARRAY = new byte[0];
    public static final int MAX_BUFFER_COUNT = 20;
    public static final int SMALL_REQUESTS_BODY_BUFFER_SIZE = 4096;
    public static final int STREAMING_BUFFER_SIZE = 8096;
    public ArrayList mBodyBuffersPool;
    public JniHandler mDelegate;
    public HandlerInterface mHandlerInterface;
    public boolean mIsCanceled;
    public boolean mSkipBufferedOutputStream;
    public int mStreamingBufferSize;

    public class HandlerInterface implements RequestDefragmentingOutputStream.HandlerInterface {
        public HandlerInterface() {
        }

        @Override // com.facebook.proxygen.utils.RequestDefragmentingOutputStream.HandlerInterface
        public boolean sendBody(byte[] bArr, int i, int i2) {
            return HTTPRequestHandler.this.sendBody(bArr, i, i2);
        }

        @Override // com.facebook.proxygen.utils.RequestDefragmentingOutputStream.HandlerInterface
        public boolean sendEOM() {
            return HTTPRequestHandler.this.sendEOM();
        }

        @Override // com.facebook.proxygen.utils.RequestDefragmentingOutputStream.HandlerInterface
        public boolean sendHeaders(HttpEntityEnclosingRequest httpEntityEnclosingRequest) {
            return HTTPRequestHandler.this.sendHeaders((HttpUriRequest) httpEntityEnclosingRequest);
        }

        @Override // com.facebook.proxygen.utils.RequestDefragmentingOutputStream.HandlerInterface
        public boolean sendRequestWithBodyAndEom(HttpEntityEnclosingRequest httpEntityEnclosingRequest, byte[] bArr, int i, int i2) {
            return HTTPRequestHandler.this.sendHeadersWithBodyAndEom((HttpUriRequest) httpEntityEnclosingRequest, bArr, i, i2);
        }
    }

    public HTTPRequestHandler(int i, boolean z) {
        this.mHandlerInterface = new HandlerInterface();
        this.mBodyBuffersPool = AnonymousClass001.A0u(20);
        this.mStreamingBufferSize = i;
        this.mSkipBufferedOutputStream = z;
    }

    private synchronized byte[] acquireBodyBuffer() {
        ArrayList arrayList;
        arrayList = this.mBodyBuffersPool;
        return arrayList.isEmpty() ? new byte[4096] : (byte[]) arrayList.remove(ECF.A06(arrayList));
    }

    private void processEntityRequest(HttpEntityEnclosingRequest httpEntityEnclosingRequest) throws IOException {
        HttpEntity entity = httpEntityEnclosingRequest.getEntity();
        if (entity != null) {
            CloseSuppressingOutputStream closeSuppressingOutputStream = new CloseSuppressingOutputStream(new AndroidBufferedOutputStream(new LigerBodyOutputStream()));
            try {
                entity.writeTo(closeSuppressingOutputStream);
                closeSuppressingOutputStream.flush();
            } finally {
                closeSuppressingOutputStream.reallyClose();
            }
        }
    }

    private synchronized void releaseBodyBuffer(byte[] bArr) {
        ArrayList arrayList = this.mBodyBuffersPool;
        if (arrayList.size() != 20) {
            arrayList.add(bArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sendBody(byte[] bArr, int i, int i2) {
        JniHandler jniHandler = this.mDelegate;
        return jniHandler != null ? jniHandler.sendBody(bArr, i, i2) : this.mIsCanceled;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean sendEOM() {
        JniHandler jniHandler = this.mDelegate;
        return jniHandler != null ? jniHandler.sendEOM() : this.mIsCanceled;
    }

    public void cancel() {
        JniHandler jniHandler = this.mDelegate;
        if (jniHandler != null) {
            jniHandler.cancel();
            this.mIsCanceled = true;
            this.mDelegate = null;
        }
    }

    public void changePriority(byte b, boolean z) {
        JniHandler jniHandler = this.mDelegate;
        if (jniHandler != null) {
            jniHandler.changePriority(b, z);
        }
    }

    public void executeWithDefragmentation(HttpUriRequest httpUriRequest) {
        if (httpUriRequest instanceof HttpEntityEnclosingRequest) {
            HttpEntityEnclosingRequest httpEntityEnclosingRequest = (HttpEntityEnclosingRequest) httpUriRequest;
            if (httpEntityEnclosingRequest.getEntity() != null) {
                HttpEntity entity = httpEntityEnclosingRequest.getEntity();
                byte[] bArrAcquireBodyBuffer = acquireBodyBuffer();
                try {
                    RequestDefragmentingOutputStream requestDefragmentingOutputStream = new RequestDefragmentingOutputStream(this.mHandlerInterface, httpEntityEnclosingRequest, bArrAcquireBodyBuffer, this.mStreamingBufferSize, this.mSkipBufferedOutputStream);
                    entity.writeTo(requestDefragmentingOutputStream);
                    requestDefragmentingOutputStream.writeEomIfNecessary();
                    return;
                } finally {
                    releaseBodyBuffer(bArrAcquireBodyBuffer);
                }
            }
        }
        sendHeadersWithBodyAndEom(httpUriRequest, EMPTY_BYTE_ARRAY, 0, 0);
    }

    public boolean sendHeaders(HttpUriRequest httpUriRequest) {
        JniHandler jniHandler = this.mDelegate;
        return jniHandler != null ? jniHandler.sendHeaders(httpUriRequest) : this.mIsCanceled;
    }

    public boolean sendHeadersWithBodyAndEom(HttpUriRequest httpUriRequest, byte[] bArr, int i, int i2) {
        JniHandler jniHandler = this.mDelegate;
        return jniHandler != null ? jniHandler.sendRequestWithBodyAndEom(httpUriRequest, bArr, i, i2) : this.mIsCanceled;
    }

    public void sendRequestBody(HttpUriRequest httpUriRequest) throws IOException {
        if (httpUriRequest instanceof HttpEntityEnclosingRequest) {
            try {
                processEntityRequest((HttpEntityEnclosingRequest) httpUriRequest);
            } catch (LigerNetworkException unused) {
            } catch (IOException e) {
                cancel();
                throw e;
            }
        }
    }

    public void setDelegate(JniHandler jniHandler) {
        this.mDelegate = jniHandler;
    }

    public class AndroidBufferedOutputStream extends BufferedOutputStream {
        public boolean mClosed;

        public AndroidBufferedOutputStream(OutputStream outputStream) {
            super(outputStream);
        }

        private void checkNotClosed() throws IOException {
            if (this.mClosed) {
                throw AnonymousClass001.A0H(C18M.A00(2143));
            }
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.mClosed) {
                return;
            }
            try {
                super.close();
            } finally {
                this.mClosed = true;
            }
        }

        @Override // java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            checkNotClosed();
            super.flush();
        }

        @Override // java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i) throws IOException {
            checkNotClosed();
            super.write(i);
        }

        @Override // java.io.BufferedOutputStream, java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            checkNotClosed();
            super.write(bArr, i, i2);
        }
    }

    public class CloseSuppressingOutputStream extends FilterOutputStream {
        public CloseSuppressingOutputStream(OutputStream outputStream) {
            super(outputStream);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        public void reallyClose() throws IOException {
            ((FilterOutputStream) this).out.close();
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(int i) throws IOException {
            ((FilterOutputStream) this).out.write(i);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            ((FilterOutputStream) this).out.write(bArr, i, i2);
        }

        @Override // java.io.FilterOutputStream, java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            ((FilterOutputStream) this).out.write(bArr);
        }
    }

    public class LigerBodyOutputStream extends OutputStream {
        public LigerBodyOutputStream() {
        }

        @Override // java.io.OutputStream
        public void write(int i) throws LigerNetworkException {
            if (!HTTPRequestHandler.this.sendBody(new byte[]{(byte) i}, 0, 1)) {
                throw new LigerNetworkException();
            }
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws LigerNetworkException {
            if (HTTPRequestHandler.this.sendBody(bArr, i, i2)) {
            } else {
                throw new LigerNetworkException();
            }
        }
    }

    public class LigerNetworkException extends IOException {
        public /* synthetic */ LigerNetworkException(AbstractC02411 abstractC02411) {
        }

        public LigerNetworkException() {
        }
    }

    public HTTPRequestHandler() {
        this.mHandlerInterface = new HandlerInterface();
        this.mBodyBuffersPool = AnonymousClass001.A0u(20);
        this.mStreamingBufferSize = STREAMING_BUFFER_SIZE;
    }
}
