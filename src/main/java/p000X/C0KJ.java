package p000X;

import com.facebook.common.dextricks.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CodingErrorAction;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import redex.C$StoreFenceHelper;

/* renamed from: X.0KJ */
/* loaded from: classes.dex */
public abstract class C0KJ extends C16K {
    public static final void A01(File file, String str, Charset charset) throws IOException {
        int i;
        C24750yX.A0G(file, 0);
        C24750yX.A0G(str, 1);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            int length = str.length();
            if (length < 16384) {
                byte[] bytes = str.getBytes(charset);
                C24750yX.A0C(bytes);
                fileOutputStream.write(bytes);
            } else {
                CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
                CodingErrorAction codingErrorAction = CodingErrorAction.REPLACE;
                CharsetEncoder charsetEncoderOnUnmappableCharacter = charsetEncoderNewEncoder.onMalformedInput(codingErrorAction).onUnmappableCharacter(codingErrorAction);
                CharBuffer charBufferAllocate = CharBuffer.allocate(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED);
                C24750yX.A0F(charsetEncoderOnUnmappableCharacter);
                C24750yX.A0G(charsetEncoderOnUnmappableCharacter, 1);
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(Constants.LOAD_RESULT_MIXED_MODE_ATTEMPTED * ((int) Math.ceil(charsetEncoderOnUnmappableCharacter.maxBytesPerChar())));
                C24750yX.A0C(byteBufferAllocate);
                int i2 = 0;
                int i3 = 0;
                do {
                    int iMin = Math.min(8192 - i3, length - i2);
                    i = i2 + iMin;
                    char[] cArrArray = charBufferAllocate.array();
                    C24750yX.A0C(cArrArray);
                    str.getChars(i2, i, cArrArray, i3);
                    charBufferAllocate.limit(iMin + i3);
                    i3 = 1;
                    if (!charsetEncoderOnUnmappableCharacter.encode(charBufferAllocate, byteBufferAllocate, AnonymousClass001.A1P(i, length)).isUnderflow()) {
                        throw AnonymousClass001.A0P("Check failed.");
                    }
                    fileOutputStream.write(byteBufferAllocate.array(), 0, byteBufferAllocate.position());
                    if (charBufferAllocate.position() != charBufferAllocate.limit()) {
                        charBufferAllocate.put(0, charBufferAllocate.get());
                    } else {
                        i3 = 0;
                    }
                    charBufferAllocate.clear();
                    byteBufferAllocate.clear();
                    i2 = i;
                } while (i < length);
            }
            fileOutputStream.close();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public static final String A00(File file, Charset charset) throws IOException {
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            String strA00 = AnonymousClass063.A00(inputStreamReader);
            inputStreamReader.close();
            return strA00;
        } finally {
        }
    }

    public static final void A02(File file, Charset charset, Function1 function1) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), charset));
        try {
            C15Y c15y = new C15Y();
            c15y.A00 = bufferedReader;
            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
            Iterator it = new C07990De(c15y).iterator();
            while (it.hasNext()) {
                function1.invoke(it.next());
            }
            bufferedReader.close();
        } finally {
        }
    }

    public static final byte[] A03(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            long length = file.length();
            if (length > 2147483647L) {
                StringBuilder sbA0n = AnonymousClass001.A0n("File ");
                sbA0n.append(file);
                sbA0n.append(" is too big (");
                sbA0n.append(length);
                throw new OutOfMemoryError(AnonymousClass001.A0e(" bytes) to fit in memory.", sbA0n));
            }
            int i = (int) length;
            byte[] bArrCopyOf = new byte[i];
            int i2 = 0;
            while (i > 0) {
                int i3 = fileInputStream.read(bArrCopyOf, i2, i);
                if (i3 < 0) {
                    break;
                }
                i -= i3;
                i2 += i3;
            }
            if (i > 0) {
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i2);
                C24750yX.A0C(bArrCopyOf);
            } else {
                int i4 = fileInputStream.read();
                if (i4 != -1) {
                    C267616l c267616l = new C267616l(8193);
                    c267616l.write(i4);
                    AbstractC267816n.A00(fileInputStream, c267616l);
                    int size = c267616l.size() + i;
                    if (size < 0) {
                        StringBuilder sbA0n2 = AnonymousClass001.A0n("File ");
                        sbA0n2.append(file);
                        throw new OutOfMemoryError(AnonymousClass001.A0e(" is too big to fit in memory.", sbA0n2));
                    }
                    byte[] bArrA00 = c267616l.A00();
                    bArrCopyOf = Arrays.copyOf(bArrCopyOf, size);
                    C24750yX.A0C(bArrCopyOf);
                    System.arraycopy(bArrA00, 0, bArrCopyOf, i, c267616l.size());
                }
            }
            fileInputStream.close();
            return bArrCopyOf;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                C0GM.A00(fileInputStream, th);
                throw th2;
            }
        }
    }
}
