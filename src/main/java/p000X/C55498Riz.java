package p000X;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* renamed from: X.Riz, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C55498Riz extends UploadDataProvider {
    public Object A00;
    public InterfaceC55778RpE A01;
    public volatile FileChannel A02;

    private FileChannel A00() {
        if (this.A02 == null) {
            synchronized (this.A00) {
                if (this.A02 == null) {
                    this.A02 = this.A01.AeL();
                }
            }
        }
        return this.A02;
    }

    @Override // org.chromium.net.UploadDataProvider, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        FileChannel fileChannel = this.A02;
        if (fileChannel != null) {
            fileChannel.close();
        }
    }

    @Override // org.chromium.net.UploadDataProvider
    public long getLength() {
        return A00().size();
    }

    @Override // org.chromium.net.UploadDataProvider
    public void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) throws IOException {
        if (!byteBuffer.hasRemaining()) {
            throw AnonymousClass001.A0P("Cronet passed a buffer with no bytes remaining");
        }
        FileChannel fileChannelA00 = A00();
        int i = 0;
        do {
            int i2 = fileChannelA00.read(byteBuffer);
            if (i2 == -1) {
                break;
            } else {
                i += i2;
            }
        } while (i == 0);
        throw AnonymousClass001.A0R("onReadSucceeded");
    }

    @Override // org.chromium.net.UploadDataProvider
    public void rewind(UploadDataSink uploadDataSink) throws IOException {
        A00().position(0L);
        throw AnonymousClass001.A0R("onRewindSucceeded");
    }
}
