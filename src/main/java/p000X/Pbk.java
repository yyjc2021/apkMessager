package p000X;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Pbk extends RH9 {
    public long A00;
    public Uri A01;
    public RandomAccessFile A02;
    public boolean A03;

    @Override // p000X.InterfaceC56105Rw5
    public Uri BME() {
        return this.A01;
    }

    @Override // p000X.InterfaceC56105Rw5
    public long CfB(C53717QYy c53717QYy) throws IOException {
        int i;
        Pbp pbp;
        RandomAccessFile randomAccessFile;
        Uri uri = c53717QYy.A05;
        this.A01 = uri;
        try {
            String path = uri.getPath();
            AbstractC116205dI.A01(path);
            randomAccessFile = new RandomAccessFile(path, "r");
            this.A02 = randomAccessFile;
        } catch (FileNotFoundException e) {
            if (TextUtils.isEmpty(uri.getQuery()) && TextUtils.isEmpty(uri.getFragment())) {
                throw new Pbp(e, ((e.getCause() instanceof ErrnoException) && ((ErrnoException) e.getCause()).errno == OsConstants.EACCES) ? 2006 : 2005);
            }
            i = 1004;
            pbp = new Pbp(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e);
        } catch (SecurityException e2) {
            throw new Pbp(e2, 2006);
        } catch (RuntimeException e3) {
            throw new Pbp(e3, 2000);
        }
        try {
            long j = c53717QYy.A03;
            randomAccessFile.seek(j);
            long length = c53717QYy.A02;
            if (length == -1) {
                length = this.A02.length() - j;
            }
            this.A00 = length;
            if (length >= 0) {
                this.A03 = true;
                super.A00 = c53717QYy;
                return length;
            }
            i = 2008;
            pbp = new Pbp(null, null);
            pbp.reason = i;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            throw pbp;
        } catch (IOException e4) {
            throw new Pbp(e4, 2000);
        }
    }

    @Override // p000X.InterfaceC56105Rw5
    public void close() {
        this.A01 = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.A02;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e) {
                throw new Pbp(e, 2000);
            }
        } finally {
            this.A02 = null;
            if (this.A03) {
                this.A03 = false;
                super.A00 = null;
            }
        }
    }

    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    public int read(byte[] bArr, int i, int i2) throws IOException {
        if (i2 == 0) {
            return 0;
        }
        long j = this.A00;
        if (j == 0) {
            return -1;
        }
        try {
            int i3 = this.A02.read(bArr, i, AbstractC50863Ofy.A09(j, i2));
            if (i3 <= 0) {
                return i3;
            }
            this.A00 -= i3;
            return i3;
        } catch (IOException e) {
            throw new Pbp(e, 2000);
        }
    }
}
