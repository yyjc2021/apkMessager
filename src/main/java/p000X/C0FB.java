package p000X;

import com.facebook.profilo.provider.constants.ExternalProvider;
import com.facebook.profilo.provider.constants.ExternalProviders;
import java.io.IOException;
import java.io.OutputStream;

/* renamed from: X.0FB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C0FB extends OutputStream {
    public int A00;
    public OutputStream A01;

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.A01.close();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.A01.flush();
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) {
        ExternalProvider externalProvider = ExternalProviders.A07;
        ExternalProvider.MultiBufferLoggerLike multiBufferLoggerLikeA00 = externalProvider.A00();
        int i3 = this.A00;
        int iA01 = multiBufferLoggerLikeA00.A01(6, 11, i3, 0, 0L);
        try {
            this.A01.write(bArr, i, i2);
        } finally {
            externalProvider.A00().A01(6, 8, i3, iA01, 0L);
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("OutpuStreamWrapper for ");
        return AnonymousClass001.A0b(this.A01, sbA0k);
    }

    @Override // java.io.OutputStream
    public void write(int i) {
        ExternalProvider externalProvider = ExternalProviders.A07;
        ExternalProvider.MultiBufferLoggerLike multiBufferLoggerLikeA00 = externalProvider.A00();
        int i2 = this.A00;
        int iA01 = multiBufferLoggerLikeA00.A01(6, 11, i2, 0, 0L);
        try {
            this.A01.write(i);
        } finally {
            externalProvider.A00().A01(6, 8, i2, iA01, 0L);
        }
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) {
        ExternalProvider externalProvider = ExternalProviders.A07;
        ExternalProvider.MultiBufferLoggerLike multiBufferLoggerLikeA00 = externalProvider.A00();
        int i = this.A00;
        int iA01 = multiBufferLoggerLikeA00.A01(6, 11, i, 0, 0L);
        try {
            this.A01.write(bArr);
        } finally {
            externalProvider.A00().A01(6, 8, i, iA01, 0L);
        }
    }
}
