package p000X;

import android.media.MediaDataSource;
import java.io.DataInputStream;
import java.io.IOException;

/* renamed from: X.OrB */
/* loaded from: classes10.dex */
public final class C51347OrB extends MediaDataSource {
    public long A00;
    public final /* synthetic */ C51406Osd A01;
    public final /* synthetic */ C54098Qox A02;

    public C51347OrB(C51406Osd c51406Osd, C54098Qox c54098Qox) {
        this.A02 = c54098Qox;
        this.A01 = c51406Osd;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // android.media.MediaDataSource
    public long getSize() {
        return -1L;
    }

    @Override // android.media.MediaDataSource
    public int readAt(long j, byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        if (j < 0) {
            return -1;
        }
        try {
            long j2 = this.A00;
            if (j2 != j) {
                if (j2 >= 0 && j >= j2 + this.A01.A04.available()) {
                    return -1;
                }
                this.A01.A01(j);
                this.A00 = j;
            }
            C51406Osd c51406Osd = this.A01;
            DataInputStream dataInputStream = c51406Osd.A04;
            if (i2 > dataInputStream.available()) {
                i2 = dataInputStream.available();
            }
            int i3 = c51406Osd.read(bArr, i, i2);
            if (i3 >= 0) {
                this.A00 += i3;
                return i3;
            }
        } catch (IOException unused) {
        }
        this.A00 = -1L;
        return -1;
    }
}
