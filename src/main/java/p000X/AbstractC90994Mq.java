package p000X;

import com.facebook.mobileconfig.factory.MobileConfigUnsafeContext;
import com.facebook.zstd.ZstdOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.zip.GZIPOutputStream;

/* renamed from: X.4Mq */
/* loaded from: classes3.dex */
public abstract class AbstractC90994Mq {
    public final String A00;

    public AbstractC90994Mq(String str) {
        if (str == null) {
            throw new IllegalArgumentException("MIME type may not be null");
        }
        this.A00 = str;
        int iIndexOf = str.indexOf(47);
        if (iIndexOf != -1) {
            str.substring(0, iIndexOf);
            str.substring(iIndexOf + 1);
        }
    }

    public long A00() {
        if (this instanceof C864440q) {
            return ((C864440q) this).A01.length;
        }
        return -1L;
    }

    public String A01() {
        Charset charset;
        if (this instanceof C864440q) {
            charset = ((C864440q) this).A00;
        } else {
            if ((this instanceof C864540r) || (this instanceof C864140n)) {
                return null;
            }
            charset = ((C4Q5) this).A01;
        }
        return charset.name();
    }

    public String A02() {
        if (this instanceof C864440q) {
            return null;
        }
        if (this instanceof C864540r) {
            return ((C864540r) this).A01;
        }
        if (this instanceof C864140n) {
            return "message";
        }
        return null;
    }

    public String A03() {
        return !(this instanceof C864440q) ? ((this instanceof C864540r) || (this instanceof C864140n)) ? "binary" : "8bit" : "8bit";
    }

    public void A04(OutputStream outputStream) throws IOException {
        if (this instanceof C864440q) {
            C864440q c864440q = (C864440q) this;
            if (outputStream == null) {
                throw AnonymousClass001.A0L("Output stream may not be null");
            }
            byte[] bArr = c864440q.A01;
            int length = bArr.length;
            for (int i = 0; i < length; i += 4096) {
                outputStream.write(bArr, i, Math.min(length - i, 4096));
            }
            outputStream.flush();
            return;
        }
        if (!(this instanceof C864540r)) {
            if (!(this instanceof C864140n)) {
                OutputStreamWriter outputStreamWriter = new OutputStreamWriter(outputStream);
                ((C4Q5) this).A00.A0B(outputStreamWriter);
                outputStreamWriter.flush();
                return;
            } else {
                C864140n c864140n = (C864140n) this;
                MobileConfigUnsafeContext mobileConfigUnsafeContext = (MobileConfigUnsafeContext) C1CO.A08();
                OutputStreamWriter outputStreamWriter2 = new OutputStreamWriter(mobileConfigUnsafeContext.Ac4(36314476769059295L) ? new ZstdOutputStream(outputStream, 4096, (int) mobileConfigUnsafeContext.AxI(36595951745698673L)) : new GZIPOutputStream(outputStream));
                c864140n.A00.DMV(outputStreamWriter2);
                outputStreamWriter2.close();
                return;
            }
        }
        C864540r c864540r = (C864540r) this;
        if (outputStream == null) {
            throw AnonymousClass001.A0L("Output stream may not be null");
        }
        try {
            byte[] bArr2 = new byte[4096];
            while (true) {
                InputStream inputStream = c864540r.A00;
                int i2 = inputStream.read(bArr2);
                if (i2 == -1) {
                    outputStream.flush();
                    inputStream.close();
                    return;
                }
                outputStream.write(bArr2, 0, i2);
            }
        } catch (Throwable th) {
            c864540r.A00.close();
            throw th;
        }
    }
}
