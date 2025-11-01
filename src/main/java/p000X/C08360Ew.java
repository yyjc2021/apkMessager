package p000X;

import dalvik.annotation.optimization.NeverInline;
import java.io.FilterWriter;
import java.io.IOException;
import java.io.Writer;

/* renamed from: X.0Ew, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C08360Ew extends FilterWriter {
    public static final byte[] A01 = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90};
    public char A00;

    @NeverInline
    private void A00(byte b) throws IOException {
        ((FilterWriter) this).out.write(37);
        Writer writer = ((FilterWriter) this).out;
        byte[] bArr = A01;
        writer.write(bArr[(b >> 4) & 15]);
        ((FilterWriter) this).out.write(bArr[b & 15]);
    }

    @Override // java.io.FilterWriter, java.io.Writer, java.io.Flushable
    public void flush() throws IOException {
        if (this.A00 != 0) {
            A00((byte) 63);
            this.A00 = (char) 0;
        }
        super.flush();
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(String str, int i, int i2) {
        synchronized (((Writer) this).lock) {
            for (int i3 = i; i3 < i + i2; i3++) {
                write(str.charAt(i3));
            }
        }
    }

    public C08360Ew(Writer writer) {
        super(writer);
        this.A00 = (char) 0;
    }

    @Override // java.io.FilterWriter, java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        flush();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x005b, code lost:
    
        if (r1 > 122) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x006b, code lost:
    
        if (r1 != 95) goto L18;
     */
    @Override // java.io.FilterWriter, java.io.Writer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void write(int i) throws IOException {
        int i2;
        byte b;
        char c = (char) i;
        char c2 = this.A00;
        if (c2 != 0) {
            if ((c & '\uf800') == 55296 && (c & '\u0400') != 0) {
                int i3 = ((c2 << '\n') + c) - 56613888;
                A00((byte) ((i3 >> 18) | 240));
                A00((byte) (((i3 >> 12) & 63) | 128));
                A00((byte) (((i3 >> 6) & 63) | 128));
                A00((byte) ((i3 & 63) | 128));
                this.A00 = (char) 0;
                return;
            }
            A00((byte) 63);
            this.A00 = (char) 0;
            write(c);
            return;
        }
        int i4 = c & '\uffff';
        if (i4 < 128) {
            byte b2 = (byte) c;
            if (b2 < 97) {
                if (b2 >= 65) {
                    b = 90;
                } else {
                    if (b2 < 48) {
                        if (b2 != 46 && b2 != 45 && b2 != 42) {
                            if (b2 == 32) {
                                ((FilterWriter) this).out.write(43);
                                return;
                            }
                            A00(b2);
                            return;
                        }
                        ((FilterWriter) this).out.write(b2);
                    }
                    b = 57;
                }
                if (b2 > b) {
                }
                ((FilterWriter) this).out.write(b2);
            }
        } else {
            if (i4 < 2048) {
                i2 = (c >> 6) | 192;
            } else {
                if ((c & '\uf800') == 55296) {
                    if ((c & '\u0400') == 0) {
                        this.A00 = c;
                        return;
                    } else {
                        A00((byte) 63);
                        return;
                    }
                }
                A00((byte) ((c >> '\f') | 224));
                i2 = ((c >> 6) & 63) | 128;
            }
            A00((byte) i2);
            A00((byte) ((c & '?') | 128));
        }
    }

    @Override // java.io.FilterWriter, java.io.Writer
    public void write(char[] cArr, int i, int i2) {
        synchronized (((Writer) this).lock) {
            for (int i3 = i; i3 < i + i2; i3++) {
                write(cArr[i3]);
            }
        }
    }
}
