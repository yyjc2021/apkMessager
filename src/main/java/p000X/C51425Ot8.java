package p000X;

import android.net.Uri;
import android.system.ErrnoException;
import android.system.OsConstants;
import android.text.TextUtils;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* renamed from: X.Ot8, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51425Ot8 extends AbstractC50940OhM {
    public long A00;
    public Uri A01;
    public RandomAccessFile A02;
    public boolean A03;

    public C51425Ot8() {
        super(false);
    }

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        return this.A01;
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public long Cf9(C6OB c6ob) throws IOException {
        Uri uri = c6ob.A06;
        this.A01 = uri;
        A04(c6ob);
        try {
            String path = uri.getPath();
            AbstractC116205dI.A01(path);
            RandomAccessFile randomAccessFile = new RandomAccessFile(path, "r");
            this.A02 = randomAccessFile;
            try {
                long j = c6ob.A04;
                randomAccessFile.seek(j);
                long length = c6ob.A03;
                if (length == -1) {
                    length = this.A02.length() - j;
                }
                this.A00 = length;
                if (length < 0) {
                    throw new C51432OtF(null, null, 2008);
                }
                this.A03 = true;
                A05(c6ob);
                return this.A00;
            } catch (IOException e) {
                throw new C51432OtF(e, 2000);
            }
        } catch (FileNotFoundException e2) {
            if (!TextUtils.isEmpty(uri.getQuery()) || !TextUtils.isEmpty(uri.getFragment())) {
                throw new C51432OtF(String.format("uri has query and/or fragment, which are not supported. Did you call Uri.parse() on a string containing '?' or '#'? Use Uri.fromFile(new File(path)) to avoid this. path=%s,query=%s,fragment=%s", uri.getPath(), uri.getQuery(), uri.getFragment()), e2, 1004);
            }
            Throwable cause = e2.getCause();
            throw new C51432OtF(e2, ((cause instanceof ErrnoException) && ((ErrnoException) cause).errno == OsConstants.EACCES) ? 2006 : 2005);
        } catch (SecurityException e3) {
            throw new C51432OtF(e3, 2006);
        } catch (RuntimeException e4) {
            throw new C51432OtF(e4, 2000);
        }
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public void close() {
        this.A01 = null;
        try {
            try {
                RandomAccessFile randomAccessFile = this.A02;
                if (randomAccessFile != null) {
                    randomAccessFile.close();
                }
            } catch (IOException e) {
                throw new C51432OtF(e, 2000);
            }
        } finally {
            this.A02 = null;
            if (this.A03) {
                this.A03 = false;
                A02();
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
            A03(i3);
            return i3;
        } catch (IOException e) {
            throw new C51432OtF(e, 2000);
        }
    }
}
