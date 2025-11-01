package p000X;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.util.Util;
import com.facebook.common.dextricks.OdexSchemeArtXdex;
import com.google.common.collect.RegularImmutableMap;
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

/* renamed from: X.6Nl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C133106Nl extends AbstractC50940OhM implements InterfaceC165177nU {
    public long A00;
    public long A01;
    public InputStream A02;
    public int A03;
    public C6OB A04;
    public HttpURLConnection A05;
    public boolean A06;
    public final int A07;
    public final int A08;
    public final C133096Nk A09;
    public final C133096Nk A0A;
    public final String A0B;

    public C133106Nl(C133096Nk c133096Nk, String str, int i, int i2) {
        super(true);
        this.A0B = str;
        this.A07 = i;
        this.A08 = i2;
        this.A09 = c133096Nk;
        this.A0A = new C133096Nk();
    }

    private HttpURLConnection A00(URL url, Map map, byte[] bArr, int i, long j, long j2, boolean z) throws IOException {
        Map mapUnmodifiableMap;
        Map mapUnmodifiableMap2;
        String string;
        String str;
        HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
        httpURLConnection.setConnectTimeout(this.A07);
        httpURLConnection.setReadTimeout(this.A08);
        HashMap mapA0w = AnonymousClass001.A0w();
        C133096Nk c133096Nk = this.A09;
        synchronized (c133096Nk) {
            mapUnmodifiableMap = c133096Nk.A00;
            if (mapUnmodifiableMap == null) {
                mapUnmodifiableMap = Collections.unmodifiableMap(new HashMap(c133096Nk.A01));
                c133096Nk.A00 = mapUnmodifiableMap;
            }
        }
        mapA0w.putAll(mapUnmodifiableMap);
        C133096Nk c133096Nk2 = this.A0A;
        synchronized (c133096Nk2) {
            mapUnmodifiableMap2 = c133096Nk2.A00;
            if (mapUnmodifiableMap2 == null) {
                mapUnmodifiableMap2 = Collections.unmodifiableMap(new HashMap(c133096Nk2.A01));
                c133096Nk2.A00 = mapUnmodifiableMap2;
            }
        }
        mapA0w.putAll(mapUnmodifiableMap2);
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
                sbA0k.append((j + j2) - 1);
            }
            string = sbA0k.toString();
        }
        if (string != null) {
            httpURLConnection.setRequestProperty("Range", string);
        }
        String str2 = this.A0B;
        if (str2 != null) {
            httpURLConnection.setRequestProperty("User-Agent", str2);
        }
        httpURLConnection.setRequestProperty(C18M.A00(60), z ? "gzip" : AnonymousClass000.A00(132));
        httpURLConnection.setInstanceFollowRedirects(true);
        httpURLConnection.setDoOutput(AnonymousClass001.A1S(bArr));
        C6OB c6ob = C6OB.$redex_init_class;
        if (i == 1) {
            str = "GET";
        } else if (i == 2) {
            str = "POST";
        } else {
            if (i != 3) {
                throw new IllegalStateException();
            }
            str = "HEAD";
        }
        httpURLConnection.setRequestMethod(str);
        if (bArr == null) {
            C0F9.A02(httpURLConnection, 419728071);
            return httpURLConnection;
        }
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        C0F9.A02(httpURLConnection, -1353030482);
        C0FB c0fbA01 = C0F9.A01(httpURLConnection, -422839416);
        c0fbA01.write(bArr);
        c0fbA01.close();
        return httpURLConnection;
    }

    private void A01() {
        HttpURLConnection httpURLConnection = this.A05;
        if (httpURLConnection != null) {
            try {
                httpURLConnection.disconnect();
            } catch (Exception e) {
                AbstractC116545dq.A05("DefaultHttpDataSource", "Unexpected error while disconnecting", e);
            }
        }
    }

    @Override // p000X.AbstractC50940OhM, p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public Map BAo() {
        HttpURLConnection httpURLConnection = this.A05;
        if (httpURLConnection == null) {
            return RegularImmutableMap.A03;
        }
        Map<String, List<String>> headerFields = httpURLConnection.getHeaderFields();
        C51923PNu c51923PNu = new C51923PNu();
        c51923PNu.A00 = headerFields;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return c51923PNu;
    }

    @Override // p000X.InterfaceC56106Rw6
    public Uri BME() {
        HttpURLConnection httpURLConnection = this.A05;
        if (httpURLConnection != null) {
            return Uri.parse(httpURLConnection.getURL().toString());
        }
        C6OB c6ob = this.A04;
        if (c6ob != null) {
            return c6ob.A06;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0110  */
    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long Cf9(C6OB c6ob) throws IOException, NumberFormatException {
        byte[] bArrA01;
        long j;
        this.A04 = c6ob;
        long j2 = 0;
        this.A00 = 0L;
        this.A01 = 0L;
        A04(c6ob);
        try {
            URL url = new URL(c6ob.A06.toString());
            int i = c6ob.A01;
            byte[] bArr = c6ob.A0A;
            long j3 = c6ob.A04;
            long j4 = c6ob.A03;
            HttpURLConnection httpURLConnectionA00 = A00(url, c6ob.A09, bArr, i, j3, j4, AnonymousClass001.A1P(c6ob.A00 & 1, 1));
            this.A05 = httpURLConnectionA00;
            this.A03 = httpURLConnectionA00.getResponseCode();
            String responseMessage = httpURLConnectionA00.getResponseMessage();
            int i2 = this.A03;
            if (i2 < 200 || i2 > 299) {
                Map<String, List<String>> headerFields = httpURLConnectionA00.getHeaderFields();
                if (this.A03 == 416) {
                    String headerField = httpURLConnectionA00.getHeaderField("Content-Range");
                    long j5 = -1;
                    if (!TextUtils.isEmpty(headerField)) {
                        Matcher matcher = C7WN.A00.matcher(headerField);
                        if (matcher.matches()) {
                            String strGroup = matcher.group(1);
                            AbstractC116205dI.A01(strGroup);
                            j5 = Long.parseLong(strGroup);
                        }
                    }
                    if (j3 == j5) {
                        this.A06 = true;
                        A05(c6ob);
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
                throw new C127345zI(c6ob, this.A03 == 416 ? new OlK() : null, responseMessage, headerFields, bArrA01, this.A03);
            }
            httpURLConnectionA00.getContentType();
            if (this.A03 == 200 && j3 != 0) {
                j2 = j3;
            }
            boolean zEqualsIgnoreCase = "gzip".equalsIgnoreCase(httpURLConnectionA00.getHeaderField(AbstractC76793hO.A00(2)));
            if (zEqualsIgnoreCase || j4 != -1) {
                this.A01 = j4;
            } else {
                String headerField2 = httpURLConnectionA00.getHeaderField("Content-Length");
                String headerField3 = httpURLConnectionA00.getHeaderField("Content-Range");
                if (TextUtils.isEmpty(headerField2)) {
                    j = -1;
                    if (!TextUtils.isEmpty(headerField3)) {
                    }
                    this.A01 = j != -1 ? j - j2 : -1L;
                } else {
                    try {
                        j = Long.parseLong(headerField2);
                    } catch (NumberFormatException unused2) {
                        AbstractC116545dq.A03("HttpUtil", AbstractC10760Rg.A0k("Unexpected Content-Length [", headerField2, "]"));
                    }
                    if (!TextUtils.isEmpty(headerField3)) {
                        Matcher matcher2 = C7WN.A01.matcher(headerField3);
                        if (matcher2.matches()) {
                            try {
                                String strGroup2 = matcher2.group(2);
                                AbstractC116205dI.A01(strGroup2);
                                long j6 = Long.parseLong(strGroup2);
                                String strGroup3 = matcher2.group(1);
                                AbstractC116205dI.A01(strGroup3);
                                long jMax = (j6 - Long.parseLong(strGroup3)) + 1;
                                if (j < 0) {
                                    j = jMax;
                                } else if (j != jMax) {
                                    AbstractC116545dq.A04("HttpUtil", AbstractC10760Rg.A12("Inconsistent headers [", headerField2, "] [", headerField3, "]"));
                                    jMax = Math.max(j, jMax);
                                    j = jMax;
                                }
                            } catch (NumberFormatException unused3) {
                                AbstractC116545dq.A03("HttpUtil", AbstractC10760Rg.A0k("Unexpected Content-Range [", headerField3, "]"));
                            }
                        }
                    }
                    this.A01 = j != -1 ? j - j2 : -1L;
                }
            }
            try {
                C0FV c0fvA00 = C0F9.A00(httpURLConnectionA00, -1271092724);
                this.A02 = c0fvA00;
                if (zEqualsIgnoreCase) {
                    this.A02 = new GZIPInputStream(c0fvA00);
                }
                this.A06 = true;
                A05(c6ob);
                if (j2 != 0) {
                    try {
                        byte[] bArr2 = new byte[4096];
                        while (j2 > 0) {
                            int i3 = this.A02.read(bArr2, 0, (int) Math.min(j2, OdexSchemeArtXdex.STATE_PGO_NEEDED));
                            if (Thread.currentThread().isInterrupted()) {
                                throw new OlL(c6ob, new InterruptedIOException(), 2000, 1);
                            }
                            if (i3 == -1) {
                                throw new OlL(c6ob);
                            }
                            j2 -= i3;
                            A03(i3);
                        }
                    } catch (IOException e) {
                        A01();
                        if (e instanceof OlL) {
                            throw e;
                        }
                        throw new OlL(c6ob, e, 2000, 1);
                    }
                }
                return this.A01;
            } catch (IOException e2) {
                A01();
                throw new OlL(c6ob, e2, 2000, 1);
            }
        } catch (IOException e3) {
            A01();
            throw OlL.A00(c6ob, e3, 1);
        }
    }

    @Override // p000X.InterfaceC56106Rw6, p000X.InterfaceC165177nU
    public void close() {
        try {
            InputStream inputStream = this.A02;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException e) {
                    throw new OlL(this.A04, e, 2000, 3);
                }
            }
        } finally {
            this.A02 = null;
            A01();
            if (this.A06) {
                this.A06 = false;
                A02();
            }
            this.A05 = null;
            this.A04 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0024 A[Catch: IOException -> 0x002f, TryCatch #0 {IOException -> 0x002f, blocks: (B:5:0x0004, B:7:0x000d, B:9:0x0016, B:10:0x001c, B:12:0x0024), top: B:18:0x0004 }] */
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
            long j = this.A01;
            if (j != -1) {
                long j2 = j - this.A00;
                if (j2 != 0) {
                    i2 = (int) Math.min(i2, j2);
                    i3 = this.A02.read(bArr, i, i2);
                    if (i3 != -1) {
                        this.A00 += i3;
                        A03(i3);
                        return i3;
                    }
                }
            } else {
                i3 = this.A02.read(bArr, i, i2);
                if (i3 != -1) {
                }
            }
            return -1;
        } catch (IOException e) {
            throw OlL.A00(this.A04, e, 2);
        }
    }
}
