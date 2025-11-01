package p000X;

import java.io.Closeable;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes10.dex */
public final class RJN implements Closeable {
    public OutputStream A00;
    public boolean A01;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.A01) {
            this.A00.close();
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImageSink{mOutputStream=");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0f(sbA0k);
    }
}
