package p000X;

import com.google.common.base.Preconditions;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.apache.http.util.ByteArrayBuffer;

/* renamed from: X.419, reason: invalid class name */
/* loaded from: classes3.dex */
public final class AnonymousClass419 {
    public static final ByteArrayBuffer A04;
    public static final ByteArrayBuffer A05;
    public static final ByteArrayBuffer A06;
    public final Integer A00;
    public final String A01;
    public final List A02;
    public final Charset A03;

    static {
        Charset charset = C41A.A00;
        A05 = A00(": ", charset);
        A04 = A00("\r\n", charset);
        A06 = A00("--", charset);
    }

    public AnonymousClass419(Integer num, String str) {
        if (str == null) {
            throw AnonymousClass001.A0L("Multipart boundary may not be null");
        }
        this.A03 = C41A.A00;
        this.A01 = str;
        this.A02 = new ArrayList();
        this.A00 = num;
    }

    public static ByteArrayBuffer A00(String str, Charset charset) {
        ByteBuffer byteBufferEncode = charset.encode(CharBuffer.wrap(str));
        ByteArrayBuffer byteArrayBuffer = new ByteArrayBuffer(byteBufferEncode.remaining());
        byteArrayBuffer.append(byteBufferEncode.array(), byteBufferEncode.position(), byteBufferEncode.remaining());
        return byteArrayBuffer;
    }

    public static void A01(AnonymousClass419 anonymousClass419, OutputStream outputStream, Integer num, boolean z) throws IOException {
        Charset charset = anonymousClass419.A03;
        ByteArrayBuffer byteArrayBufferA00 = A00(anonymousClass419.A01, charset);
        for (C864240o c864240o : anonymousClass419.A02) {
            A02(outputStream, A06);
            A02(outputStream, byteArrayBufferA00);
            ByteArrayBuffer byteArrayBuffer = A04;
            A02(outputStream, byteArrayBuffer);
            C864340p c864340p = c864240o.A00;
            int iIntValue = num.intValue();
            if (iIntValue == 0) {
                Iterator it = c864340p.iterator();
                while (it.hasNext()) {
                    C40s c40s = (C40s) it.next();
                    String str = c40s.A00;
                    Charset charset2 = C41A.A00;
                    A02(outputStream, A00(str, charset2));
                    A02(outputStream, A05);
                    A02(outputStream, A00(c40s.A01, charset2));
                    A02(outputStream, byteArrayBuffer);
                }
            } else if (iIntValue == 1) {
                C40s c40s2 = null;
                Locale locale = Locale.US;
                String lowerCase = "Content-Disposition".toLowerCase(locale);
                Map map = c864340p.A01;
                List list = (List) map.get(lowerCase);
                if (list != null && !list.isEmpty()) {
                    c40s2 = (C40s) C18N.A0p(list);
                }
                Preconditions.checkNotNull(c40s2);
                A02(outputStream, A00(c40s2.A00, charset));
                ByteArrayBuffer byteArrayBuffer2 = A05;
                A02(outputStream, byteArrayBuffer2);
                A02(outputStream, A00(c40s2.A01, charset));
                A02(outputStream, byteArrayBuffer);
                if (c864240o.A01.A02() != null) {
                    C40s c40s3 = null;
                    List list2 = (List) map.get("Content-Type".toLowerCase(locale));
                    if (list2 != null && !list2.isEmpty()) {
                        c40s3 = (C40s) C18N.A0p(list2);
                    }
                    Preconditions.checkNotNull(c40s3);
                    A02(outputStream, A00(c40s3.A00, charset));
                    A02(outputStream, byteArrayBuffer2);
                    A02(outputStream, A00(c40s3.A01, charset));
                    A02(outputStream, byteArrayBuffer);
                }
            }
            A02(outputStream, byteArrayBuffer);
            if (z) {
                c864240o.A01.A04(outputStream);
            }
            A02(outputStream, byteArrayBuffer);
        }
        ByteArrayBuffer byteArrayBuffer3 = A06;
        A02(outputStream, byteArrayBuffer3);
        A02(outputStream, byteArrayBufferA00);
        A02(outputStream, byteArrayBuffer3);
        A02(outputStream, A04);
    }

    public static void A02(OutputStream outputStream, ByteArrayBuffer byteArrayBuffer) throws IOException {
        outputStream.write(byteArrayBuffer.buffer(), 0, byteArrayBuffer.length());
    }
}
