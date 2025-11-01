package p000X;

import android.content.res.AssetManager;
import android.net.Uri;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes10.dex */
public final class Pbg extends RH9 {
    public AssetManager A00;
    public long A01;
    public Uri A02;
    public InputStream A03;
    public boolean A04;

    @Override // p000X.InterfaceC56105Rw5
    public Uri BME() {
        return this.A02;
    }

    @Override // p000X.InterfaceC56105Rw5
    public long CfB(C53717QYy c53717QYy) throws IOException {
        try {
            Uri uri = c53717QYy.A05;
            this.A02 = uri;
            String path = uri.getPath();
            AbstractC116205dI.A01(path);
            if (path.startsWith("/android_asset/")) {
                path = path.substring(15);
            } else if (path.startsWith("/")) {
                path = path.substring(1);
            }
            InputStream inputStreamOpen = this.A00.open(path, 1);
            this.A03 = inputStreamOpen;
            long j = c53717QYy.A03;
            if (inputStreamOpen.skip(j) < j) {
                throw new Pbn(null, 2008);
            }
            long jAvailable = c53717QYy.A02;
            if (jAvailable != -1) {
                this.A01 = jAvailable;
            } else {
                jAvailable = this.A03.available();
                this.A01 = jAvailable;
                if (jAvailable == 2147483647L) {
                    this.A01 = -1L;
                    jAvailable = -1;
                }
            }
            this.A04 = true;
            super.A00 = c53717QYy;
            return jAvailable;
        } catch (Pbn e) {
            throw e;
        } catch (IOException e2) {
            throw new Pbn(e2, e2 instanceof FileNotFoundException ? 2005 : 2000);
        }
    }

    @Override // p000X.InterfaceC56105Rw5
    public void close() {
        this.A02 = null;
        try {
            try {
                InputStream inputStream = this.A03;
                if (inputStream != null) {
                    inputStream.close();
                }
            } catch (IOException e) {
                throw new Pbn(e, 2000);
            }
        } finally {
            this.A03 = null;
            if (this.A04) {
                this.A04 = false;
                super.A00 = null;
            }
        }
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.A01;
        if (j != 0) {
            if (j != -1) {
                try {
                    i2 = AbstractC50863Ofy.A09(j, i2);
                } catch (IOException e) {
                    throw new Pbn(e, 2000);
                }
            }
            int i3 = this.A03.read(bArr, i, i2);
            if (i3 != -1) {
                long j2 = this.A01;
                if (j2 == -1) {
                    return i3;
                }
                this.A01 = j2 - i3;
                return i3;
            }
        }
        return -1;
    }
}
