package p000X;

import com.facebook.common.dextricks.Constants;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* loaded from: classes10.dex */
public final class RJR implements Closeable {
    public int A00;
    public int A01;
    public byte[] A02;
    public final InputStream A03;
    public final Charset A04;
    public final /* synthetic */ RJZ A05;

    public RJR(RJZ rjz, InputStream inputStream, Charset charset) {
        this.A05 = rjz;
        if (charset == null) {
            throw new NullPointerException();
        }
        if (!charset.equals(RJZ.A0F)) {
            throw AnonymousClass001.A0L("Unsupported encoding");
        }
        this.A03 = inputStream;
        this.A04 = charset;
        this.A02 = new byte[Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED];
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String A00() throws IOException {
        String string;
        InputStream inputStream = this.A03;
        synchronized (inputStream) {
            byte[] bArr = this.A02;
            if (bArr == null) {
                throw AnonymousClass001.A0H("LineReader is closed");
            }
            int i = this.A01;
            int i2 = this.A00;
            if (i >= i2) {
                i2 = inputStream.read(bArr, 0, bArr.length);
                if (i2 == -1) {
                    throw AbstractC50863Ofy.A0c();
                }
                this.A01 = 0;
                i = 0;
                this.A00 = i2;
            }
            int i3 = i;
            while (true) {
                if (i3 != i2) {
                    byte[] bArr2 = this.A02;
                    if (bArr2[i3] != 10) {
                        i3++;
                    } else if (i3 != i) {
                        int i4 = i3 - 1;
                        if (bArr2[i4] != 13) {
                            i4 = i3;
                        }
                        string = new String(bArr2, i, i4 - i, this.A04.name());
                        this.A01 = i3 + 1;
                    }
                } else {
                    PcU pcU = new PcU(this, (i2 - i) + 80);
                    while (true) {
                        byte[] bArr3 = this.A02;
                        int i5 = this.A01;
                        pcU.write(bArr3, i5, this.A00 - i5);
                        this.A00 = -1;
                        byte[] bArr4 = this.A02;
                        int i6 = inputStream.read(bArr4, 0, bArr4.length);
                        if (i6 == -1) {
                            throw AbstractC50863Ofy.A0c();
                        }
                        this.A01 = 0;
                        this.A00 = i6;
                        for (int i7 = 0; i7 != i6; i7++) {
                            byte[] bArr5 = this.A02;
                            if (bArr5[i7] == 10) {
                                if (i7 != 0) {
                                    pcU.write(bArr5, 0, i7);
                                }
                                this.A01 = i7 + 1;
                                string = pcU.toString();
                            }
                        }
                    }
                }
            }
        }
        return string;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InputStream inputStream = this.A03;
        synchronized (inputStream) {
            if (this.A02 != null) {
                this.A02 = null;
                inputStream.close();
            }
        }
    }
}
