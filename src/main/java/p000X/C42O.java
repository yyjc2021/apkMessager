package p000X;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.InvocationTargetException;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.message.BasicHeader;

/* renamed from: X.42O, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C42O implements HttpEntity {
    public final int A00;
    public final int A01;
    public final int A02;
    public final InterfaceC93314Yr A03;
    public final File A04;

    public C42O(InterfaceC93314Yr interfaceC93314Yr, File file, int i, int i2) {
        this(interfaceC93314Yr, file, i, i2, 4096);
    }

    @Override // org.apache.http.HttpEntity
    public void consumeContent() {
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() {
        throw AnonymousClass001.A0q("Unsupported");
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentEncoding() {
        return null;
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return this.A00;
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentType() {
        return new BasicHeader("Content-Type", "application/octet-stream");
    }

    @Override // org.apache.http.HttpEntity
    public boolean isChunked() {
        return false;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return true;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isStreaming() {
        return true;
    }

    @Override // org.apache.http.HttpEntity
    public void writeTo(OutputStream outputStream) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(this.A04, "r");
            try {
                randomAccessFile.seek(this.A01);
                int i = this.A02;
                byte[] bArr = new byte[i];
                int i2 = this.A00;
                while (true) {
                    int i3 = randomAccessFile.read(bArr, 0, Math.min(i2, i));
                    if (i3 == -1 || i2 <= 0) {
                        break;
                    }
                    outputStream.write(bArr, 0, i3);
                    i2 -= i3;
                    InterfaceC93314Yr interfaceC93314Yr = this.A03;
                    if (interfaceC93314Yr != null) {
                        interfaceC93314Yr.CMs(i2 - i2);
                    }
                }
                outputStream.flush();
                randomAccessFile.close();
            } finally {
            }
        } catch (FileNotFoundException e) {
            throw new IOException("Cannot find source file", e);
        }
    }

    public C42O(InterfaceC93314Yr interfaceC93314Yr, File file, int i, int i2, int i3) {
        this.A04 = file;
        this.A01 = i;
        this.A00 = i2;
        this.A02 = Math.max(i3, 4096);
        this.A03 = interfaceC93314Yr;
    }
}
