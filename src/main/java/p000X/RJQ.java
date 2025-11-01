package p000X;

import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class RJQ implements Closeable {
    public InputStream A00;
    public boolean A01;

    public static RJQ A00(String str) {
        FileInputStream fileInputStream = new FileInputStream(AnonymousClass001.A0G(str));
        RJQ rjq = new RJQ();
        rjq.A00 = fileInputStream;
        rjq.A01 = true;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return rjq;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.A01) {
            this.A00.close();
        }
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append("ImageSource{mInputStream=");
        sbA0k.append(this.A00);
        return AnonymousClass001.A0f(sbA0k);
    }
}
