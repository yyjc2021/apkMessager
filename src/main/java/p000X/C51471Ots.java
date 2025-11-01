package p000X;

import com.google.common.base.Ascii;
import java.nio.ByteBuffer;
import java.nio.charset.CharacterCodingException;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* renamed from: X.Ots, reason: case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C51471Ots extends AbstractC158377bj {
    public static final Pattern A02 = Pattern.compile("(.+?)='(.*?)';", 32);
    public final CharsetDecoder A01 = StandardCharsets.UTF_8.newDecoder();
    public final CharsetDecoder A00 = StandardCharsets.ISO_8859_1.newDecoder();

    @Override // p000X.AbstractC158377bj
    public C6OY A07(C6L2 c6l2, ByteBuffer byteBuffer) throws Throwable {
        CharsetDecoder charsetDecoder;
        String string;
        CharsetDecoder charsetDecoder2;
        InterfaceC164057lV[] interfaceC164057lVArr;
        C54201QyF c54201QyF;
        try {
            charsetDecoder2 = this.A01;
            string = charsetDecoder2.decode(byteBuffer).toString();
        } catch (CharacterCodingException unused) {
            this.A01.reset();
            byteBuffer.rewind();
            try {
                charsetDecoder2 = this.A00;
                string = charsetDecoder2.decode(byteBuffer).toString();
            } catch (CharacterCodingException unused2) {
                this.A00.reset();
                byteBuffer.rewind();
                string = null;
            } catch (Throwable th) {
                th = th;
                charsetDecoder = this.A00;
                charsetDecoder.reset();
                byteBuffer.rewind();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            charsetDecoder = this.A01;
            charsetDecoder.reset();
            byteBuffer.rewind();
            throw th;
        }
        charsetDecoder2.reset();
        byteBuffer.rewind();
        byte[] bArr = new byte[byteBuffer.limit()];
        byteBuffer.get(bArr);
        String str = null;
        if (string == null) {
            interfaceC164057lVArr = new InterfaceC164057lV[1];
            c54201QyF = new C54201QyF();
            c54201QyF.A02 = bArr;
            c54201QyF.A00 = null;
            c54201QyF.A01 = null;
        } else {
            Matcher matcher = A02.matcher(string);
            String str2 = null;
            for (int iEnd = 0; matcher.find(iEnd); iEnd = matcher.end()) {
                String strGroup = matcher.group(1);
                String strGroup2 = matcher.group(2);
                if (strGroup != null) {
                    String lowerCase = Ascii.toLowerCase(strGroup);
                    if (lowerCase.equals("streamurl")) {
                        str2 = strGroup2;
                    } else if (lowerCase.equals("streamtitle")) {
                        str = strGroup2;
                    }
                }
            }
            interfaceC164057lVArr = new InterfaceC164057lV[1];
            c54201QyF = new C54201QyF();
            c54201QyF.A02 = bArr;
            c54201QyF.A00 = str;
            c54201QyF.A01 = str2;
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        interfaceC164057lVArr[0] = c54201QyF;
        return new C6OY(interfaceC164057lVArr);
    }
}
