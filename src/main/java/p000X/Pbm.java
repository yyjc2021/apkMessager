package p000X;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.util.Util;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.meta.wearable.warp.core.utils.proto.snappmanager.SnAppManagerProtos;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.zip.GZIPInputStream;
import redex.C$StoreFenceHelper;

/* loaded from: classes10.dex */
public final class Pbm extends RH9 implements InterfaceC56105Rw5 {
    public int A00;
    public int A01;
    public long A02;
    public long A03;
    public QI7 A04;
    public QI7 A05;
    public InputStream A06;
    public HttpURLConnection A07;
    public int A08;
    public C53717QYy A09;
    public boolean A0A;

    private HttpURLConnection A00(URL url, Map map, byte[] bArr, int i, long j, long j2, boolean z) throws IOException {
        Map mapUnmodifiableMap;
        String string;
        String str;
        Map mapUnmodifiableMap2;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.A00);
        httpURLConnection.setReadTimeout(this.A01);
        HashMap mapA0w = AnonymousClass001.A0w();
        QI7 qi7 = this.A04;
        if (qi7 != null) {
            synchronized (qi7) {
                mapUnmodifiableMap2 = qi7.A00;
                if (mapUnmodifiableMap2 == null) {
                    mapUnmodifiableMap2 = Collections.unmodifiableMap(AbstractC50863Ofy.A12(qi7.A01));
                    qi7.A00 = mapUnmodifiableMap2;
                }
            }
            mapA0w.putAll(mapUnmodifiableMap2);
        }
        QI7 qi72 = this.A05;
        synchronized (qi72) {
            mapUnmodifiableMap = qi72.A00;
            if (mapUnmodifiableMap == null) {
                mapUnmodifiableMap = Collections.unmodifiableMap(AbstractC50863Ofy.A12(qi72.A01));
                qi72.A00 = mapUnmodifiableMap;
            }
        }
        mapA0w.putAll(mapUnmodifiableMap);
        mapA0w.putAll(map);
        Iterator itA10 = AnonymousClass001.A10(mapA0w);
        while (itA10.hasNext()) {
            Map.Entry entryA13 = AnonymousClass001.A13(itA10);
            httpURLConnection.setRequestProperty(AnonymousClass001.A0j(entryA13), AnonymousClass001.A0i(entryA13));
        }
        if (j == 0 && j2 == -1) {
            string = null;
        } else {
            StringBuilder sbA0k = AnonymousClass001.A0k();
            sbA0k.append("bytes=");
            sbA0k.append(j);
            sbA0k.append("-");
            if (j2 != -1) {
                sbA0k.append(AbstractC50864Ofz.A0M(j, j2));
            }
            string = sbA0k.toString();
        }
        if (string != null) {
            httpURLConnection.setRequestProperty("Range", string);
        }
        httpURLConnection.setRequestProperty(C18M.A00(60), z ? "gzip" : AnonymousClass000.A00(132));
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setDoOutput(AnonymousClass001.A1S(bArr));
        C53717QYy c53717QYy = C53717QYy.$redex_init_class;
        if (i == 1) {
            str = "GET";
        } else if (i == 2) {
            str = "POST";
        } else {
            if (i != 3) {
                throw AbstractC50863Ofy.A0g();
            }
            str = "HEAD";
        }
        httpURLConnection.setRequestMethod(str);
        if (bArr == null) {
            C0F9.A02(httpURLConnection, -1702480083);
            return httpURLConnection;
        }
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        C0F9.A02(httpURLConnection, -1580656582);
        C0FB c0fbA01 = C0F9.A01(httpURLConnection, -796261858);
        c0fbA01.write(bArr);
        c0fbA01.close();
        return httpURLConnection;
    }

    private void A01() {
        HttpURLConnection httpURLConnection = this.A07;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                AbstractC116545dq.A05(AbstractC93724aA.A00(639), AbstractC93724aA.A00(881), e);
            }
        }
    }

    @Override // p000X.InterfaceC56105Rw5
    public Uri BME() {
        HttpURLConnection httpURLConnection = this.A07;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        C53717QYy c53717QYy = this.A09;
        if (c53717QYy != null) {
            return c53717QYy.A05;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x010a  */
    @Override // p000X.InterfaceC56105Rw5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long CfB(C53717QYy c53717QYy) throws IOException, NumberFormatException {
        byte[] bArrA01;
        Pd1 pd1;
        Pbu pbu;
        Pbu pbu2;
        long j;
        this.A09 = c53717QYy;
        long j2 = 0;
        this.A02 = 0L;
        this.A03 = 0L;
        try {
            URL url = new URL(c53717QYy.A05.toString());
            int i = c53717QYy.A01;
            byte[] bArr = c53717QYy.A09;
            long j3 = c53717QYy.A03;
            long j4 = c53717QYy.A02;
            HttpURLConnection httpURLConnectionA00 = A00(url, c53717QYy.A08, bArr, i, j3, j4, AnonymousClass001.A1P(c53717QYy.A00 & 1, 1));
            this.A07 = httpURLConnectionA00;
            this.A08 = httpURLConnectionA00.getResponseCode();
            String responseMessage = httpURLConnectionA00.getResponseMessage();
            int i2 = this.A08;
            if (i2 < 200 || i2 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionA00.getHeaderFields();
                if (this.A08 == 416) {
                    String headerField = httpURLConnectionA00.getHeaderField("Content-Range");
                    long jA0O = -1;
                    if (!TextUtils.isEmpty(headerField)) {
                        Matcher matcher = AbstractC53342QCy.A00.matcher(headerField);
                        if (matcher.matches()) {
                            jA0O = AbstractC50864Ofz.A0O(matcher, 1);
                        }
                    }
                    if (j3 == jA0O) {
                        this.A0A = true;
                        super.A00 = c53717QYy;
                        if (j4 == -1) {
                            return 0L;
                        }
                        return j4;
                    }
                }
                InputStream errorStream = httpURLConnectionA00.getErrorStream();
                try {
                    bArrA01 = errorStream != null ? AbstractC112445Ot.A01(errorStream) : Util.A07;
                } catch (IOException unused) {
                    bArrA01 = Util.A07;
                }
                A01();
                if (this.A08 == 416) {
                    pd1 = new Pd1();
                    pd1.reason = 2008;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                } else {
                    pd1 = null;
                }
                int i3 = this.A08;
                Pbt pbt = new Pbt(AbstractC10760Rg.A0V(AbstractC93724aA.A00(834), i3), pd1);
                pbt.reason = 2004;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                pbt.dataSpec = c53717QYy;
                pbt.type = 1;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                pbt.responseCode = i3;
                pbt.responseMessage = responseMessage;
                pbt.headerFields = headerFields;
                pbt.responseBody = bArrA01;
                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                throw pbt;
            }
            httpURLConnectionA00.getContentType();
            if (this.A08 == 200 && j3 != 0) {
                j2 = j3;
            }
            boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionA00.getHeaderField(AbstractC76793hO.A00(2)));
            if (zEqualsIgnoreCase || j4 != -1) {
                this.A03 = j4;
            } else {
                String headerField2 = httpURLConnectionA00.getHeaderField("Content-Length");
                String headerField3 = httpURLConnectionA00.getHeaderField("Content-Range");
                if (TextUtils.isEmpty(headerField2)) {
                    j = -1;
                    if (!TextUtils.isEmpty(headerField3)) {
                    }
                    this.A03 = j != -1 ? j - j2 : -1L;
                } else {
                    try {
                        j = Long.parseLong(headerField2);
                    } catch (NumberFormatException unused2) {
                        AbstractC116545dq.A03("HttpUtil", AbstractC10760Rg.A0k(AbstractC93724aA.A00(877), headerField2, "]"));
                    }
                    if (!TextUtils.isEmpty(headerField3)) {
                        Matcher matcher2 = AbstractC53342QCy.A01.matcher(headerField3);
                        if (matcher2.matches()) {
                            try {
                                long jA0O2 = (AbstractC50864Ofz.A0O(matcher2, 2) - AbstractC50864Ofz.A0O(matcher2, 1)) + 1;
                                if (j < 0) {
                                    j = jA0O2;
                                } else if (j != jA0O2) {
                                    AbstractC116545dq.A04("HttpUtil", AbstractC10760Rg.A12(AbstractC93724aA.A00(730), headerField2, "] [", headerField3, "]"));
                                    jA0O2 = Math.max(j, jA0O2);
                                    j = jA0O2;
                                }
                            } catch (NumberFormatException unused3) {
                                AbstractC116545dq.A03("HttpUtil", AbstractC10760Rg.A0k(AbstractC93724aA.A00(878), headerField3, "]"));
                            }
                        }
                    }
                    this.A03 = j != -1 ? j - j2 : -1L;
                }
            }
            try {
                C0FV c0fvA00 = C0F9.A00(httpURLConnectionA00, 2082291441);
                this.A06 = c0fvA00;
                if (zEqualsIgnoreCase) {
                    this.A06 = new GZIPInputStream(c0fvA00);
                }
                this.A0A = true;
                super.A00 = c53717QYy;
                if (j2 != 0) {
                    try {
                        byte[] bArr2 = new byte[4096];
                        while (j2 > 0) {
                            int i4 = this.A06.read(bArr2, 0, AbstractC50863Ofy.A09(j2, OdexSchemeArtXdex.STATE_PGO_NEEDED));
                            if (Thread.currentThread().isInterrupted()) {
                                pbu2 = new Pbu(new InterruptedIOException(), SnAppManagerProtos.SNAPP_START_RESPONSE_MSGTYPE);
                            } else if (i4 != -1) {
                                j2 -= i4;
                            } else {
                                pbu2 = new Pbu();
                                pbu2.reason = 2008;
                                C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            }
                            pbu2.dataSpec = c53717QYy;
                            pbu2.type = 1;
                            C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                            throw pbu2;
                        }
                    } catch (IOException e) {
                        A01();
                        if (e instanceof Pbu) {
                            throw e;
                        }
                        pbu = new Pbu(e, SnAppManagerProtos.SNAPP_START_RESPONSE_MSGTYPE);
                        pbu.dataSpec = c53717QYy;
                        pbu.type = 1;
                        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                        throw pbu;
                    }
                }
                return this.A03;
            } catch (IOException e2) {
                A01();
                pbu = new Pbu(e2, SnAppManagerProtos.SNAPP_START_RESPONSE_MSGTYPE);
            }
        } catch (IOException e3) {
            A01();
            throw Pbu.A00(c53717QYy, e3, 1);
        }
    }

    @Override // p000X.InterfaceC56105Rw5
    public void close() {
        try {
            InputStream inputStream = this.A06;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    C53717QYy c53717QYy = this.A09;
                    Pbu pbu = new Pbu(e, 2000);
                    pbu.dataSpec = c53717QYy;
                    pbu.type = 3;
                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                    throw pbu;
                }
            }
        } finally {
            this.A06 = null;
            A01();
            if (this.A0A) {
                this.A0A = false;
                super.A00 = null;
            }
            this.A07 = null;
            this.A09 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0023 A[Catch: IOException -> 0x002b, TryCatch #0 {IOException -> 0x002b, blocks: (B:25:0x0004, B:27:0x000d, B:29:0x0016, B:30:0x001b, B:32:0x0023), top: B:38:0x0004 }] */
    @Override // p000X.InterfaceC55595RlI, p000X.InterfaceC165177nU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        if (i2 == 0) {
            return 0;
        }
        try {
            long j = this.A03;
            if (j != -1) {
                long j2 = j - this.A02;
                if (j2 != 0) {
                    i2 = AbstractC50863Ofy.A09(i2, j2);
                    i3 = this.A06.read(bArr, i, i2);
                    if (i3 != -1) {
                        this.A02 += i3;
                        return i3;
                    }
                }
            } else {
                i3 = this.A06.read(bArr, i, i2);
                if (i3 != -1) {
                }
            }
            return -1;
        } catch (IOException e) {
            throw Pbu.A00(this.A09, e, 2);
        }
    }
}
