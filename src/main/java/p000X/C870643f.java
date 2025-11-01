package p000X;

import androidx.core.view.inputmethod.EditorInfoCompat;
import com.google.common.base.Preconditions;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.StringWriter;
import java.io.Writer;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.message.BasicHeader;

/* renamed from: X.43f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C870643f implements HttpEntity, InterfaceC93324Ys {
    public static final BasicHeader A02 = new BasicHeader("Content-Type", "application/x-www-form-urlencoded");
    public InterfaceC93314Yr A00;
    public final C06T A01;

    public C870643f(C06T c06t) {
        this.A01 = c06t;
    }

    @Deprecated
    public static String A00(C06T c06t) {
        StringWriter stringWriter = new StringWriter();
        try {
            C0JL.A00().AQq(c06t, stringWriter);
            return stringWriter.toString();
        } catch (IOException e) {
            throw new RuntimeException("Platform error", e);
        }
    }

    public void A01(InterfaceC93314Yr interfaceC93314Yr) {
        this.A00 = interfaceC93314Yr;
    }

    @Override // org.apache.http.HttpEntity
    public void consumeContent() {
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        writeTo(byteArrayOutputStream);
        return new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentEncoding() {
        return null;
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        return -1L;
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentType() {
        return A02;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isChunked() {
        return false;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isRepeatable() {
        return true;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isStreaming() {
        return false;
    }

    @Override // p000X.InterfaceC93324Ys
    public void release() {
        this.A01.A02();
    }

    @Override // org.apache.http.HttpEntity
    public void writeTo(OutputStream outputStream) throws IOException {
        OutputStream outputStream2;
        final OutputStream bufferedOutputStream;
        if (outputStream == null) {
            Preconditions.checkNotNull(outputStream);
            throw C0RU.createAndThrow();
        }
        C871343n c871343n = new C871343n(outputStream);
        if ((outputStream instanceof ByteArrayOutputStream) || (outputStream instanceof BufferedOutputStream)) {
            outputStream2 = null;
            bufferedOutputStream = c871343n;
        } else {
            bufferedOutputStream = new BufferedOutputStream(c871343n, EditorInfoCompat.MEMORY_EFFICIENT_TEXT_LENGTH);
            outputStream2 = bufferedOutputStream;
        }
        C0JL.A00().AQq(this.A01, new Writer(bufferedOutputStream) { // from class: X.43o
            public final OutputStream A00;
            public final String A01;
            public final boolean A02;

            {
                super(bufferedOutputStream);
                this.A00 = bufferedOutputStream;
                this.A02 = true;
                this.A01 = "UTF-8";
            }

            private boolean A00(char c) throws IOException {
                if (c <= '\u007f') {
                    this.A00.write((byte) c);
                    return true;
                }
                if (this.A02) {
                    throw AnonymousClass001.A0L(AbstractC10760Rg.A0M("Non-ASCII character detected: ", c));
                }
                this.A00.write(new String(new char[]{c}).getBytes(this.A01));
                return false;
            }

            @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws IOException {
                this.A00.close();
            }

            @Override // java.io.Writer, java.io.Flushable
            public void flush() throws IOException {
                this.A00.flush();
            }

            @Override // java.io.Writer
            public void write(char[] cArr) throws IOException {
                for (char c : cArr) {
                    A00(c);
                }
            }

            @Override // java.io.Writer
            public void write(String str, int i, int i2) throws IOException {
                int i3 = i;
                if ((i | i2) >= 0 && i <= str.length() - i2) {
                    int i4 = 0;
                    while (i4 < i2) {
                        int i5 = i3 + 1;
                        if (!A00(str.charAt(i3)) && i2 - i4 > 0) {
                            this.A00.write(str.substring(i5).getBytes(this.A01));
                            return;
                        } else {
                            i4++;
                            i3 = i5;
                        }
                    }
                    return;
                }
                throw new StringIndexOutOfBoundsException(AbstractC10760Rg.A0s("length=", "; offset=", "; count=", str.length(), i3, i2));
            }

            @Override // java.io.Writer
            public void write(char[] cArr, int i, int i2) throws IOException {
                int i3 = i;
                if ((i | i2) < 0 || i > cArr.length - i2) {
                    throw new ArrayIndexOutOfBoundsException(AbstractC10760Rg.A0s("length=", "; offset=", "; count=", cArr.length, i3, i2));
                }
                int i4 = 0;
                while (i4 < i2) {
                    int i5 = i3 + 1;
                    if (!A00(cArr[i3]) && i2 - i4 > 0) {
                        this.A00.write(AbstractC76803hP.A0J(cArr, i5, i2).getBytes(this.A01));
                        return;
                    } else {
                        i4++;
                        i3 = i5;
                    }
                }
            }

            @Override // java.io.Writer
            public void write(String str) throws IOException {
                write(str, 0, str.length());
            }

            @Override // java.io.Writer
            public void write(int i) throws IOException {
                A00((char) i);
            }
        });
        if (outputStream2 != null) {
            outputStream2.flush();
        }
        InterfaceC93314Yr interfaceC93314Yr = this.A00;
        if (interfaceC93314Yr != null) {
            interfaceC93314Yr.CMs(c871343n.A00);
        }
    }
}
