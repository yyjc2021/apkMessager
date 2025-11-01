package p000X;

import com.facebook.common.dextricks.OdexSchemeArtXdex;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes10.dex */
public final class PdC extends InputStream {
    public final /* synthetic */ C5MW A00;

    public PdC(C5MW c5mw) {
        this.A00 = c5mw;
    }

    @Override // java.io.InputStream
    public int available() throws IOException {
        C5MW c5mw = this.A00;
        if (c5mw.A00) {
            throw AnonymousClass001.A0H("closed");
        }
        return AbstractC50863Ofy.A09(c5mw.A01.A00, 2147483647L);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.A00.close();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        C5MW c5mw = this.A00;
        if (c5mw.A00) {
            throw AnonymousClass001.A0H("closed");
        }
        AbstractC111845Mb.A00(bArr.length, i, i2);
        C5MX c5mx = c5mw.A01;
        if (c5mx.A00 == 0 && c5mw.A02.Ckm(c5mx, OdexSchemeArtXdex.STATE_PGO_ATTEMPTED) == -1) {
            return -1;
        }
        return c5mx.A03(bArr, i, i2);
    }

    public String toString() {
        StringBuilder sbA0k = AnonymousClass001.A0k();
        sbA0k.append(this.A00);
        return AnonymousClass001.A0e(".inputStream()", sbA0k);
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        C5MW c5mw = this.A00;
        if (!c5mw.A00) {
            C5MX c5mx = c5mw.A01;
            if (c5mx.A00 == 0 && c5mw.A02.Ckm(c5mx, OdexSchemeArtXdex.STATE_PGO_ATTEMPTED) == -1) {
                return -1;
            }
            return c5mx.readByte() & 255;
        }
        throw AnonymousClass001.A0H("closed");
    }
}
