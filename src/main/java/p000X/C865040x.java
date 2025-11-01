package p000X;

import com.google.common.base.Charsets;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;
import org.apache.http.Header;
import org.apache.http.HttpEntity;
import org.apache.http.message.BasicHeader;

/* renamed from: X.40x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C865040x implements HttpEntity, InterfaceC93324Ys {
    public static final char[] A06 = "-_1234567890abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ".toCharArray();
    public InterfaceC93314Yr A00;
    public long A01;
    public final AnonymousClass419 A02;
    public final Header A03;
    public final ArrayList A04;
    public volatile boolean A05;

    public C865040x(int i) {
        Integer num = C0RG.A00;
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        int iNextInt = random.nextInt(11) + 30;
        for (int i2 = 0; i2 < iNextInt; i2++) {
            char[] cArr = A06;
            sb.append(cArr[random.nextInt(cArr.length)]);
        }
        String string = sb.toString();
        this.A02 = new AnonymousClass419(num, string);
        this.A03 = new BasicHeader("Content-Type", AbstractC10760Rg.A0Z("multipart/form-data; boundary=", string));
        this.A05 = true;
    }

    public void A00(C06T c06t) {
        AbstractC90994Mq c864440q;
        int i = c06t.A00;
        for (int i2 = 0; i2 < i; i2++) {
            String strA0G = c06t.A0G(i2);
            Object objA0E = c06t.A0E(i2);
            if (objA0E == null) {
                throw AbstractC10760Rg.A04("null values are not allowed for key ", strA0G);
            }
            if ((objA0E instanceof String) || (objA0E instanceof Number) || (objA0E instanceof Boolean)) {
                c864440q = new C864440q(objA0E.toString(), Charsets.UTF_8);
            } else {
                if (!(objA0E instanceof C0n4)) {
                    throw AnonymousClass001.A0L(AbstractC10760Rg.A0x("Unsupported params type ", AnonymousClass001.A0Y(objA0E), " at key ", strA0G));
                }
                c864440q = new C4Q5((C0n4) objA0E, Charsets.UTF_8);
            }
            A02(c864440q, strA0G);
        }
        synchronized (this) {
            this.A04.add(c06t);
        }
    }

    public void A01(InterfaceC93314Yr interfaceC93314Yr) {
        this.A00 = interfaceC93314Yr;
    }

    public void A02(AbstractC90994Mq abstractC90994Mq, String str) {
        this.A02.A02.add(new C864240o(abstractC90994Mq, str));
        this.A05 = true;
    }

    @Override // org.apache.http.HttpEntity
    public void consumeContent() {
        if (isStreaming()) {
            throw AnonymousClass001.A0q("Streaming entity does not implement #consumeContent()");
        }
    }

    @Override // org.apache.http.HttpEntity
    public InputStream getContent() {
        throw AnonymousClass001.A0q("Multipart form entity does not implement #getContent()");
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentEncoding() {
        return null;
    }

    @Override // org.apache.http.HttpEntity
    public long getContentLength() {
        long j;
        if (this.A05) {
            AnonymousClass419 anonymousClass419 = this.A02;
            Iterator it = anonymousClass419.A02.iterator();
            long j2 = 0;
            while (true) {
                if (it.hasNext()) {
                    long jA00 = ((C864240o) it.next()).A01.A00();
                    if (jA00 < 0) {
                        j = -1;
                        break;
                    }
                    j2 += jA00;
                } else {
                    try {
                        AnonymousClass419.A01(anonymousClass419, new C4SA(), anonymousClass419.A00, false);
                        j = j2 + r4.A00;
                        break;
                    } catch (IOException unused) {
                        j = -1;
                    }
                }
            }
            this.A01 = j;
            this.A05 = false;
        }
        return this.A01;
    }

    @Override // org.apache.http.HttpEntity
    public Header getContentType() {
        return this.A03;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isChunked() {
        return !isRepeatable();
    }

    @Override // org.apache.http.HttpEntity
    public boolean isRepeatable() {
        Iterator it = this.A02.A02.iterator();
        while (it.hasNext()) {
            if (((C864240o) it.next()).A01.A00() < 0) {
                return false;
            }
        }
        return true;
    }

    @Override // org.apache.http.HttpEntity
    public boolean isStreaming() {
        return !isRepeatable();
    }

    @Override // p000X.InterfaceC93324Ys
    public synchronized void release() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.A04;
            if (i < arrayList.size()) {
                ((C0n4) arrayList.get(i)).A02();
                i++;
            }
        }
    }

    @Override // org.apache.http.HttpEntity
    public void writeTo(final OutputStream outputStream) throws IOException {
        final InterfaceC93314Yr interfaceC93314Yr = this.A00;
        if (interfaceC93314Yr != null) {
            outputStream = new FilterOutputStream(interfaceC93314Yr, outputStream) { // from class: X.4S6
                public long A00;
                public final InterfaceC93314Yr A01;

                {
                    super(outputStream);
                    this.A00 = 0L;
                    this.A01 = interfaceC93314Yr;
                }

                @Override // java.io.FilterOutputStream, java.io.OutputStream
                public void write(int i) throws IOException {
                    ((FilterOutputStream) this).out.write(i);
                    long j = this.A00 + 1;
                    this.A00 = j;
                    InterfaceC93314Yr interfaceC93314Yr2 = this.A01;
                    if (interfaceC93314Yr2 != null) {
                        interfaceC93314Yr2.CMs(j);
                    }
                }

                @Override // java.io.FilterOutputStream, java.io.OutputStream
                public void write(byte[] bArr, int i, int i2) throws IOException {
                    ((FilterOutputStream) this).out.write(bArr, i, i2);
                    long j = this.A00 + i2;
                    this.A00 = j;
                    InterfaceC93314Yr interfaceC93314Yr2 = this.A01;
                    if (interfaceC93314Yr2 != null) {
                        interfaceC93314Yr2.CMs(j);
                    }
                }

                @Override // java.io.FilterOutputStream, java.io.OutputStream
                public void write(byte[] bArr) throws IOException {
                    ((FilterOutputStream) this).out.write(bArr);
                    long length = this.A00 + bArr.length;
                    this.A00 = length;
                    InterfaceC93314Yr interfaceC93314Yr2 = this.A01;
                    if (interfaceC93314Yr2 != null) {
                        interfaceC93314Yr2.CMs(length);
                    }
                }
            };
        }
        AnonymousClass419 anonymousClass419 = this.A02;
        AnonymousClass419.A01(anonymousClass419, outputStream, anonymousClass419.A00, true);
    }

    public C865040x() {
        this(0);
        this.A00 = null;
        this.A04 = new ArrayList();
    }
}
