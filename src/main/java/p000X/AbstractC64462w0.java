package p000X;

import java.io.IOException;
import java.io.OutputStream;
import java.io.Writer;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;

/* renamed from: X.2w0 */
/* loaded from: classes2.dex */
public abstract class AbstractC64462w0 {
    public int A00;
    public final C42L A01;
    public final C98954jo A02;
    public final Writer A03;
    public final /* synthetic */ AbstractC64442vy A04;

    public AbstractC64462w0(C42L c42l, AbstractC64442vy abstractC64442vy, final OutputStream outputStream) {
        this.A04 = abstractC64442vy;
        this.A01 = c42l;
        final ByteBuffer byteBuffer = abstractC64442vy.A07;
        final Writer writer = new Writer(outputStream, byteBuffer) { // from class: X.4jl
            public ByteBuffer A00;
            public CharsetEncoder A01;
            public final OutputStream A02;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(outputStream);
                Charset charsetDefaultCharset = Charset.defaultCharset();
                this.A02 = outputStream;
                this.A00 = byteBuffer;
                CharsetEncoder charsetEncoderNewEncoder = charsetDefaultCharset.newEncoder();
                this.A01 = charsetEncoderNewEncoder;
                CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
                charsetEncoderNewEncoder.onMalformedInput(codingErrorAction);
                this.A01.onUnmappableCharacter(codingErrorAction);
            }

            private void A00(CharBuffer charBuffer) throws CharacterCodingException {
                CoderResult coderResultEncode;
                if (this.A01 == null) {
                    return;
                }
                while (true) {
                    coderResultEncode = this.A01.encode(charBuffer, this.A00, false);
                    if (!coderResultEncode.isOverflow()) {
                        break;
                    } else {
                        A01(false);
                    }
                }
                if (coderResultEncode.isError()) {
                    coderResultEncode.throwException();
                }
            }

            private void A01(boolean z) {
                synchronized (((Writer) this).lock) {
                    if (this.A01 == null) {
                        throw AnonymousClass001.A0H("OutputStreamWriter is closed");
                    }
                    ByteBuffer byteBuffer2 = this.A00;
                    if (byteBuffer2 != null) {
                        int iPosition = byteBuffer2.position();
                        if (iPosition > 0) {
                            this.A00.flip();
                            this.A02.write(this.A00.array(), this.A00.arrayOffset(), iPosition);
                            this.A00.clear();
                        }
                        if (z) {
                            this.A02.flush();
                        }
                    }
                }
            }

            @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
                synchronized (((Writer) this).lock) {
                    if (this.A01 != null) {
                        CharBuffer charBufferAllocate = CharBuffer.allocate(0);
                        while (true) {
                            CoderResult coderResultEncode = this.A01.encode(charBufferAllocate, this.A00, true);
                            if (!coderResultEncode.isError()) {
                                if (!coderResultEncode.isOverflow()) {
                                    break;
                                } else {
                                    A01(false);
                                }
                            } else {
                                coderResultEncode.throwException();
                                break;
                            }
                        }
                        loop1: while (true) {
                            CoderResult coderResultFlush = this.A01.flush(this.A00);
                            while (!coderResultFlush.isUnderflow()) {
                                if (coderResultFlush.isOverflow()) {
                                    break;
                                } else {
                                    coderResultFlush.throwException();
                                }
                            }
                            A01(false);
                        }
                        A01(false);
                        this.A02.close();
                        this.A01 = null;
                        this.A00 = null;
                    }
                }
            }

            @Override // java.io.Writer, java.io.Flushable
            public void flush() {
                A01(true);
            }

            @Override // java.io.Writer
            public void write(int i) {
                synchronized (((Writer) this).lock) {
                    if (this.A01 == null) {
                        throw AnonymousClass001.A0H("OutputStreamWriter is closed");
                    }
                    A00(CharBuffer.wrap(new char[]{(char) i}));
                }
            }

            @Override // java.io.Writer
            public void write(String str, int i, int i2) {
                synchronized (((Writer) this).lock) {
                    if (i2 >= 0) {
                        if (str != null) {
                            if ((i | i2) >= 0 && i <= str.length() - i2) {
                                if (this.A01 != null) {
                                    A00(CharBuffer.wrap(str, i, i2 + i));
                                } else {
                                    throw AnonymousClass001.A0H("OutputStreamWriter is closed");
                                }
                            } else {
                                throw C42N.A00(str, i, i2);
                            }
                        } else {
                            throw AnonymousClass001.A0R("str == null");
                        }
                    } else {
                        throw C42N.A00(str, i, i2);
                    }
                }
            }

            @Override // java.io.Writer
            public void write(char[] cArr, int i, int i2) {
                synchronized (((Writer) this).lock) {
                    if (this.A01 != null) {
                        C42N.A01(cArr.length, i, i2);
                        A00(CharBuffer.wrap(cArr, i, i2));
                    } else {
                        throw AnonymousClass001.A0H("OutputStreamWriter is closed");
                    }
                }
            }
        };
        final char[] cArr = abstractC64442vy.A0A;
        Writer writer2 = new Writer(writer, cArr) { // from class: X.4jn
            public int A00;
            public Writer A01;
            public char[] A02;

            {
                super(writer);
                this.A01 = writer;
                this.A02 = cArr;
            }

            @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
            public void close() throws Throwable {
                Writer writer3 = this.A01;
                if (writer3 != null) {
                    try {
                        int i = this.A00;
                        if (i > 0) {
                            writer3.write(this.A02, 0, i);
                        }
                        this.A00 = 0;
                        th = null;
                    } catch (Throwable th) {
                        th = th;
                    }
                    this.A02 = null;
                    try {
                        writer3.close();
                    } catch (Throwable th2) {
                        if (th == null) {
                            th = th2;
                        }
                    }
                    this.A01 = null;
                    if (th != null) {
                        throw th;
                    }
                }
            }

            @Override // java.io.Writer, java.io.Flushable
            public void flush() throws IOException {
                Writer writer3 = this.A01;
                if (writer3 == null) {
                    throw AnonymousClass001.A0H("BufferedWriter is closed");
                }
                int i = this.A00;
                if (i > 0) {
                    writer3.write(this.A02, 0, i);
                }
                this.A00 = 0;
                writer3.flush();
            }

            @Override // java.io.Writer
            public void write(int i) throws IOException {
                Writer writer3 = this.A01;
                if (writer3 == null) {
                    throw AnonymousClass001.A0H("BufferedWriter is closed");
                }
                char[] cArr2 = this.A02;
                int i2 = this.A00;
                int length = cArr2.length;
                if (i2 >= length) {
                    writer3.write(cArr2, 0, length);
                    this.A00 = 0;
                    i2 = 0;
                }
                this.A00 = i2 + 1;
                cArr2[i2] = (char) i;
            }

            /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
            /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
            @Override // java.io.Writer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public void write(String str, int i, int i2) throws IOException {
                Writer writer3 = this.A01;
                if (writer3 != null) {
                    if (i2 > 0) {
                        if (i >= 0 && i <= str.length() - i2) {
                            char[] cArr2 = this.A02;
                            int i3 = this.A00;
                            if (i3 == 0 && i2 >= cArr2.length) {
                                char[] cArr3 = new char[i2];
                                str.getChars(i, i + i2, cArr3, 0);
                                writer3.write(cArr3, 0, i2);
                                return;
                            }
                            int length = cArr2.length;
                            int i4 = length - i3;
                            if (i2 < i4) {
                                i4 = i2;
                            } else {
                                if (i4 > 0) {
                                }
                                if (i3 == length) {
                                    return;
                                }
                                char[] cArr4 = this.A02;
                                writer3.write(cArr4, 0, cArr4.length);
                                this.A00 = 0;
                                if (i2 <= i4) {
                                    return;
                                }
                                int i5 = i + i4;
                                int i6 = i2 - i4;
                                if (i6 >= length) {
                                    char[] cArr5 = new char[i2];
                                    str.getChars(i5, i5 + i6, cArr5, 0);
                                    writer3.write(cArr5, 0, i6);
                                    return;
                                } else {
                                    str.getChars(i5, i5 + i6, cArr2, 0);
                                    this.A00 += i6;
                                    return;
                                }
                            }
                            str.getChars(i, i + i4, cArr2, i3);
                            i3 = this.A00 + i4;
                            this.A00 = i3;
                            if (i3 == length) {
                            }
                        } else {
                            throw C42N.A00(str, i, i2);
                        }
                    }
                } else {
                    throw AnonymousClass001.A0H("BufferedWriter is closed");
                }
            }

            @Override // java.io.Writer
            public void write(char[] cArr2, int i, int i2) throws IOException {
                Writer writer3 = this.A01;
                if (writer3 != null) {
                    if (cArr2 != null) {
                        C42N.A01(cArr2.length, i, i2);
                        char[] cArr3 = this.A02;
                        int i3 = this.A00;
                        if (i3 != 0 || i2 < cArr3.length) {
                            int length = cArr3.length - i3;
                            if (i2 < length) {
                                length = i2;
                            }
                            if (length > 0) {
                                System.arraycopy(cArr2, i, cArr3, i3, length);
                                i3 = this.A00 + length;
                                this.A00 = i3;
                            }
                            char[] cArr4 = this.A02;
                            int length2 = cArr4.length;
                            if (i3 != length2) {
                                return;
                            }
                            writer3.write(cArr4, 0, length2);
                            this.A00 = 0;
                            if (i2 <= length) {
                                return;
                            }
                            i += length;
                            i2 -= length;
                            char[] cArr5 = this.A02;
                            if (i2 < cArr5.length) {
                                System.arraycopy(cArr2, i, cArr5, 0, i2);
                                this.A00 += i2;
                                return;
                            }
                        }
                        writer3.write(cArr2, i, i2);
                        return;
                    }
                    throw AnonymousClass001.A0R("buffer == null");
                }
                throw AnonymousClass001.A0H("BufferedWriter is closed");
            }
        };
        this.A03 = writer2;
        this.A02 = new C98954jo(writer2);
    }
}
