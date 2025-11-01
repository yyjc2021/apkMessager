package p000X;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* renamed from: X.00V, reason: invalid class name */
/* loaded from: classes.dex */
public final class C00V implements InterfaceC09360Ki {
    public File A00;
    public FileInputStream A01;
    public FileChannel A02;

    @Override // p000X.InterfaceC09360Ki
    public int Cki(ByteBuffer byteBuffer, long j) {
        return this.A02.read(byteBuffer, j);
    }

    @Override // java.nio.channels.Channel, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.A01.close();
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return this.A02.isOpen();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer byteBuffer) {
        return this.A02.read(byteBuffer);
    }

    @Override // p000X.InterfaceC09360Ki
    public long size() {
        return this.A02.size();
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer byteBuffer) {
        return this.A02.write(byteBuffer);
    }
}
