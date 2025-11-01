package p000X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.net.Uri;
import android.text.Html;
import android.util.Patterns;
import android.webkit.URLUtil;
import com.facebook.quicklog.QuickPerformanceLogger;
import com.facebook.tigon.tigonhuc.HucClient;
import com.facebook.wearable.common.comms.hera.shared.engine.consts.ConstantsKt;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import redex.C$StoreFenceHelper;

/* loaded from: classes9.dex */
public final class NQD {
    public static final Pattern A0Q;
    public static final Pattern A0R;
    public static final Pattern A0S;
    public static final Pattern A0T;
    public static final Pattern A0U;
    public static final Set A0V;
    public static final Pattern A0W;
    public static final Pattern A0X;
    public static final Pattern A0Y;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public C48077MtE A07;
    public MS3 A08;
    public String A09;
    public String A0A;
    public String A0B;
    public String A0C;
    public String A0D;
    public String A0E;
    public String A0F;
    public String A0G;
    public String A0H;
    public LinkedHashSet A0I = AbstractC165607oQ.A1B();
    public List A0J;
    public byte[] A0K;
    public byte[] A0L;
    public boolean A0M;
    public final C46972MYr A0N;
    public final QuickPerformanceLogger A0O;
    public final String A0P;

    static {
        String[] strArr = new String[31];
        System.arraycopy(new String[]{"music:preview_url:secure_url", "music:preview_url:type", "og:metaai:profile:username", "og:metaai:profile:image"}, C18O.A1X(new String[]{"og:image", "og:image:type", "og:video", "og:video:type", "og:video:url", "og:video:secure_url", "og:video:width", "og:video:height", "og:thumbnail", "og:title", "og:header_title", "og:header_subtitle", "og:description", "og:url", "og:site_name", "og:audio", "og:audio:type", "og:restrictions:country:allowed", "image", "thumbnail", "twitter:image", "title", "twitter:title", "description", "twitter:description", "twitter:url", "invite_link_type"}, strArr) ? 1 : 0, strArr, 27, 4);
        A0V = C18N.A0y(AbstractC16250gj.A1H(strArr));
        A0R = AbstractC36436HSr.A0s("<head[^>]*>(.*)</head>", 34);
        A0Y = AbstractC36436HSr.A0s("<title[^>]*>(.*)</title>", 34);
        A0X = AbstractC36436HSr.A0s("<meta([^>]+?)/?>", 34);
        A0S = AbstractC36436HSr.A0s("<link([^>]+?)/?>", 34);
        A0W = AbstractC36436HSr.A0s("\\s*([^=]+)\\s*=\\s*(?:\"([^\"]+)\"|\\'([^\\']+)\\'|([^\\s\"\\']+)\\s+)", 34);
        A0Q = AbstractC36436HSr.A0s("(?i)\\bcharset=\\s*\"?([^\\s;\"]*)", 34);
        A0U = AbstractC36436HSr.A0s("https://(www\\.)?pbs\\.twimg\\.com", 2);
        A0T = AbstractC36436HSr.A0s("https://(www\\.)?pbs\\.twimg\\.com/profile_images", 2);
    }

    public NQD(C46972MYr c46972MYr, QuickPerformanceLogger quickPerformanceLogger, String str) {
        this.A0P = str;
        this.A0O = quickPerformanceLogger;
        this.A0N = c46972MYr;
    }

    private final MS3 A00(String str, String str2, int i) {
        HttpURLConnection httpURLConnectionA04 = null;
        if (!"image/gif".equals(str2) || i == -1) {
            return null;
        }
        if (AbstractC44810L6p.A1a("giphy.gif", str)) {
            try {
                String host = new URI(str).getHost();
                if (host == null) {
                    throw AnonymousClass001.A0O();
                }
                if (AbstractC18130li.A0V(host, "giphy.com", false)) {
                    str = AbstractC10760Rg.A0Z(C24750yX.A05(str, 0, str.length() - 9), "200.mp4");
                    try {
                        try {
                            httpURLConnectionA04 = A04(null, new URL(str));
                            if (httpURLConnectionA04 != null) {
                                String headerField = httpURLConnectionA04.getHeaderField("Content-Type");
                                if (C24750yX.areEqual(headerField, "video/mp4")) {
                                    int contentLength = httpURLConnectionA04.getContentLength();
                                    C18O.A1L(str, 1, headerField);
                                    MS3 ms3 = new MS3();
                                    ms3.A02 = str;
                                    ms3.A00 = contentLength;
                                    ms3.A01 = headerField;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                    A08(httpURLConnectionA04);
                                    return ms3;
                                }
                            }
                        } catch (IOException e) {
                            C18960nH.A0I("WebPageInfo", "WebPageInfo/checkForMp4 Cannot connect.", e);
                        }
                        A08(httpURLConnectionA04);
                    } catch (Throwable th) {
                        A08(httpURLConnectionA04);
                        throw th;
                    }
                }
            } catch (URISyntaxException e2) {
                C18960nH.A0I("WebPageInfo", "WebPageInfo/getGifInfo Cannot connect.", e2);
            }
        }
        C18O.A1L(str, 1, str2);
        MS3 ms32 = new MS3();
        ms32.A02 = str;
        ms32.A00 = i;
        ms32.A01 = str2;
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        return ms32;
    }

    private final MS3 A01(Map map, String... strArr) throws Throwable {
        HttpURLConnection httpURLConnectionA04;
        HttpURLConnection httpURLConnection = null;
        for (String str : strArr) {
            String strA0c = AnonymousClass001.A0c(str, map);
            if (strA0c != null && C18O.A1V(strA0c, Patterns.WEB_URL)) {
                try {
                    httpURLConnectionA04 = A04(null, new URL(strA0c));
                    if (httpURLConnectionA04 != null) {
                        try {
                            try {
                                MS3 ms3A00 = A00(strA0c, httpURLConnectionA04.getHeaderField("Content-Type"), httpURLConnectionA04.getContentLength());
                                if (ms3A00 != null) {
                                    A08(httpURLConnectionA04);
                                    return ms3A00;
                                }
                            } catch (IOException e) {
                                e = e;
                                C18960nH.A0I("WebPageInfo", "WebPageInfo/getGifOnPage Cannot connect.", e);
                                A08(httpURLConnectionA04);
                            }
                        } catch (Throwable th) {
                            th = th;
                            httpURLConnection = httpURLConnectionA04;
                            A08(httpURLConnection);
                            throw th;
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                    httpURLConnectionA04 = null;
                } catch (Throwable th2) {
                    th = th2;
                }
                A08(httpURLConnectionA04);
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:703:0x0552, code lost:
    
        if (r4.getQueryParameter("code") == null) goto L704;
     */
    /* JADX WARN: Removed duplicated region for block: B:509:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:546:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:564:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:568:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:585:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:614:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:615:0x03dc  */
    /* JADX WARN: Removed duplicated region for block: B:623:0x03fb  */
    /* JADX WARN: Removed duplicated region for block: B:664:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:667:0x04d1  */
    /* JADX WARN: Removed duplicated region for block: B:700:0x0548  */
    /* JADX WARN: Removed duplicated region for block: B:706:0x0558  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final String A02(NQD nqd, String str, String str2, String str3, URL url, int i) throws Throwable {
        CharSequence charSequence;
        String strA03;
        Iterator itA0z;
        String str4;
        Matcher matcher;
        String str5;
        String str6;
        String string;
        Uri uri;
        String strA17;
        int i2;
        String strA032;
        C48077MtE c48077MtE;
        int i3;
        int i4;
        String host;
        String queryParameter;
        String str7;
        String strA172;
        String strA173;
        String strGroup = str;
        Matcher matcher2 = A0R.matcher(strGroup);
        if (matcher2.find()) {
            strGroup = matcher2.group(1);
        }
        HashMap mapA0w = AnonymousClass001.A0w();
        ArrayList arrayListA0t = AnonymousClass001.A0t();
        Matcher matcher3 = A0X.matcher(strGroup);
        String strA0t = null;
        while (true) {
            if (matcher3.find()) {
                HashMap mapA05 = A05(matcher3.group(1));
                if (str2.length() == 0) {
                    String strA174 = AbstractC93734aB.A17("charset", mapA05);
                    if (strA174 != null && strA174.length() != 0) {
                        if (!AbstractC47564MkU.A00.equalsIgnoreCase(strA174)) {
                            A06(nqd);
                            return strA174;
                        }
                        strA0t = strA174;
                    } else if ("Content-Type".equalsIgnoreCase(AbstractC93734aB.A17("http-equiv", mapA05)) && (strA173 = AbstractC93734aB.A17("content", mapA05)) != null && strA173.length() != 0) {
                        Matcher matcher4 = A0Q.matcher(strA173);
                        if (matcher4.find()) {
                            String strGroup2 = matcher4.group(1);
                            if (strGroup2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            int iA03 = AbstractC44810L6p.A03(strGroup2, 1);
                            int i5 = 0;
                            boolean z = false;
                            while (i5 <= iA03) {
                                int i6 = iA03;
                                if (!z) {
                                    i6 = i5;
                                }
                                boolean zA1J = AbstractC93764aE.A1J(strGroup2, i6);
                                if (z) {
                                    if (!zA1J) {
                                        break;
                                    }
                                    iA03--;
                                } else if (zA1J) {
                                    i5++;
                                } else {
                                    z = true;
                                }
                            }
                            strA0t = AbstractC93754aD.A0t(AbstractC93754aD.A0o(iA03, i5, strGroup2));
                            if (strA0t.length() != 0 && !AbstractC47564MkU.A00.equalsIgnoreCase(strA0t)) {
                                A06(nqd);
                                break;
                            }
                        }
                    }
                }
                String strA175 = AbstractC93734aB.A17("property", mapA05);
                if ((strA175 != null && strA175.length() != 0) || (((strA175 = AbstractC93734aB.A17("name", mapA05)) != null && strA175.length() != 0) || (strA175 = AbstractC93734aB.A17("itemprop", mapA05)) != null)) {
                    if (strA175.length() != 0 && A0V.contains(strA175) && (strA172 = AbstractC93734aB.A17("content", mapA05)) != null) {
                        if ("og:restrictions:country:allowed".equals(strA175)) {
                            arrayListA0t.add(C24750yX.A03(Html.fromHtml(strA172)));
                        }
                        AbstractC93744aC.A1M(Html.fromHtml(strA172), strA175, mapA0w);
                    }
                }
            } else {
                nqd.A0J = Collections.unmodifiableList(arrayListA0t);
                MS3 ms3A00 = nqd.A00(C24750yX.A03(url), str3, i);
                if (ms3A00 == null && (ms3A00 = nqd.A01(mapA0w, "og:url", "twitter:url", "og:video")) == null && "image/gif".equals(mapA0w.get("og:image:type"))) {
                    ms3A00 = nqd.A01(mapA0w, "og:image");
                }
                nqd.A08 = ms3A00;
                if (nqd.A0N.A03) {
                    String[] strArr = (String[]) Arrays.copyOf(new String[]{"og:image", "twitter:image", "image", "og:thumbnail", "thumbnail"}, 5);
                    LinkedHashSet linkedHashSetA1B = AbstractC165607oQ.A1B();
                    for (String str8 : strArr) {
                        String strA176 = AbstractC93734aB.A17(str8, mapA0w);
                        if (strA176 != null) {
                            int iA032 = AbstractC44810L6p.A03(strA176, 1);
                            int i7 = 0;
                            boolean z2 = false;
                            while (i7 <= iA032) {
                                int i8 = iA032;
                                if (!z2) {
                                    i8 = i7;
                                }
                                boolean zA1J2 = AbstractC93764aE.A1J(strA176, i8);
                                if (z2) {
                                    if (!zA1J2) {
                                        break;
                                    }
                                    iA032--;
                                } else if (zA1J2) {
                                    i7++;
                                } else {
                                    z2 = true;
                                }
                            }
                            linkedHashSetA1B.add(AbstractC93754aD.A0o(iA032, i7, strA176));
                        }
                    }
                    nqd.A0I = linkedHashSetA1B;
                }
                nqd.A0H = A03(mapA0w, "og:title", "twitter:title", "title");
                nqd.A0C = AbstractC93734aB.A17("og:header_title", mapA0w);
                nqd.A0B = AbstractC93734aB.A17("og:header_subtitle", mapA0w);
                String str9 = nqd.A0C;
                if ((str9 == null || str9.length() == 0) && (charSequence = (CharSequence) mapA0w.get("og:metaai:profile:username")) != null && charSequence.length() != 0) {
                    nqd.A0C = AbstractC93734aB.A17("og:metaai:profile:username", mapA0w);
                }
                nqd.A0D = AbstractC93734aB.A17("og:metaai:profile:image", mapA0w);
                nqd.A0G = A03(mapA0w, "og:description", "twitter:description", "description");
                nqd.A0A = A03(mapA0w, "og:url", "twitter:url");
                Uri uriA0F = AbstractC93734aB.A0F(C24750yX.A03(url));
                boolean z3 = false;
                if (C53A.A02(uriA0F)) {
                    List<String> pathSegments = uriA0F.getPathSegments();
                    if (pathSegments.size() > 1 && C24750yX.areEqual(pathSegments.get(0), "share")) {
                        z3 = true;
                    }
                }
                if (z3) {
                    nqd.A0A = url.toString();
                }
                nqd.A0F = AbstractC93734aB.A17("og:site_name", mapA0w);
                if (mapA0w.containsKey("og:video")) {
                    boolean z4 = "video/mp4".equalsIgnoreCase(AbstractC93734aB.A17("og:video:type", mapA0w));
                    nqd.A0M = z4;
                    if (z4 && "Facebook Watch".equalsIgnoreCase(AbstractC93734aB.A17("og:site_name", mapA0w)) && (str7 = nqd.A0A) != null && str7.length() != 0) {
                        nqd.A0A = AbstractC22356AkH.A0A(Uri.parse(str7).buildUpon(), "fw", ConstantsKt.CAMERA_ID_BACK).toString();
                    }
                    String strA033 = nqd.A0A;
                    if (strA033 == null) {
                        strA033 = C24750yX.A03(url);
                    }
                    int i9 = 0;
                    String[] strArr2 = C52L.A02;
                    Uri uri2 = Uri.parse(C52L.A02(strA033, strArr2));
                    if (!A09(uri2, C48077MtE.A04)) {
                        String[] strArr3 = C48077MtE.A03;
                        if (A09(uri2, strArr3)) {
                            if (uri2 == null) {
                                throw AnonymousClass001.A0P("Required value was null.");
                            }
                            if (ConstantsKt.CAMERA_ID_BACK.equalsIgnoreCase(uri2.getQueryParameter("fw"))) {
                                i9 = 5;
                            }
                            nqd.A06 = i9;
                            strA03 = A03(mapA0w, "og:video", "og:video:url", "og:video:secure_url");
                            mapA0w.get("og:video:type");
                            int i10 = nqd.A06;
                            if (strA03 != null && i10 != 0 && URLUtil.isHttpsUrl(url.toString()) && i10 == 4) {
                                AbstractC18130li.A0V(strA03, "embed", false);
                            }
                            if (nqd.A0M && (i2 = nqd.A06) != 0 && i2 != 4) {
                                strA032 = A03(mapA0w, "og:video", "og:video:url", "og:video:secure_url");
                                if (strA032 == null) {
                                    String strA177 = AbstractC93734aB.A17("og:video:width", mapA0w);
                                    String strA178 = AbstractC93734aB.A17("og:video:height", mapA0w);
                                    if (strA177 == null || strA177.length() == 0 || strA178 == null || strA178.length() == 0) {
                                        i3 = -1;
                                        i4 = -1;
                                    } else {
                                        i3 = Integer.parseInt(strA177);
                                        i4 = Integer.parseInt(strA178);
                                    }
                                    c48077MtE = new C48077MtE();
                                    c48077MtE.A02 = strA032;
                                    c48077MtE.A01 = i3;
                                    c48077MtE.A00 = i4;
                                    C$StoreFenceHelper.DUMMY_VOLATILE = 0;
                                } else {
                                    c48077MtE = null;
                                }
                                nqd.A07 = c48077MtE;
                            }
                            if (mapA0w.containsKey("og:audio") && ("audio/mpeg".equalsIgnoreCase(AbstractC93734aB.A17("music:preview_url:type", mapA0w)) || "audio/mpeg".equalsIgnoreCase(AbstractC93734aB.A17("og:audio:type", mapA0w)))) {
                                strA17 = AbstractC93734aB.A17("music:preview_url:secure_url", mapA0w);
                                nqd.A09 = strA17;
                                if (strA17 == null) {
                                    nqd.A09 = AbstractC93734aB.A17("og:audio", mapA0w);
                                }
                            }
                            LinkedHashSet linkedHashSet = new LinkedHashSet(nqd.A0I);
                            nqd.A0I.clear();
                            itA0z = C18N.A0z(linkedHashSet);
                            while (itA0z.hasNext()) {
                                String str10 = (String) C18N.A0o(itA0z);
                                if (str10 != null && str10.length() != 0) {
                                    if (AbstractC44811L6q.A1Y(C52L.A02(str10, strArr2), A0U)) {
                                        if (AbstractC44810L6p.A1a(":large", str10)) {
                                            nqd.A07(str10, ":large", ":medium", ":small", ":thumb");
                                        } else if (AbstractC44810L6p.A1a(":medium", str10)) {
                                            nqd.A07(str10, ":medium", ":medium", ":small", ":thumb");
                                        } else if (AbstractC44810L6p.A1a(":small", str10)) {
                                            nqd.A07(str10, ":small", ":small", ":thumb");
                                        }
                                    }
                                }
                                nqd.A0I.add(str10);
                            }
                            if (nqd.A0I.isEmpty()) {
                                if (strGroup == null) {
                                    throw AnonymousClass001.A0P("Required value was null.");
                                }
                                Matcher matcher5 = A0S.matcher(strGroup);
                                Object obj = null;
                                while (matcher5.find()) {
                                    HashMap mapA052 = A05(matcher5.group(1));
                                    String strA179 = AbstractC93734aB.A17("rel", mapA052);
                                    if (strA179 != null && strA179.length() != 0 && ("icon".equals(strA179) || "image_src".equals(strA179) || "apple-touch-icon-precomposed".equals(strA179) || "apple-touch-icon".equals(strA179))) {
                                        obj = mapA052.get("href");
                                    }
                                }
                                if (obj != null) {
                                    nqd.A0I.add(obj);
                                }
                                LinkedHashSet linkedHashSet2 = nqd.A0I;
                                LinkedHashSet linkedHashSetA1B2 = AbstractC165607oQ.A1B();
                                Iterator itA0z2 = C18N.A0z(linkedHashSet2);
                                while (itA0z2.hasNext()) {
                                    String string2 = (String) C18N.A0o(itA0z2);
                                    if (string2 != null && string2.length() != 0 && !C24750yX.A0W("http", 1, string2)) {
                                        if (C24750yX.A0W("//", 1, string2)) {
                                            string2 = AbstractC10760Rg.A0b(url.getProtocol(), string2, ':');
                                        } else {
                                            try {
                                                string2 = new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), string2, null, null).toURL().toString();
                                            } catch (MalformedURLException | URISyntaxException e) {
                                                C18960nH.A0I("WebPageInfo", "WebPageInfo/ensureThumbUrl Bad URL", e);
                                            }
                                        }
                                    }
                                    if (string2 != null) {
                                        linkedHashSetA1B2.add(string2);
                                    }
                                }
                                nqd.A0I = linkedHashSetA1B2;
                            }
                            str4 = nqd.A0H;
                            if (str4 != null || str4.length() == 0) {
                                matcher = A0Y.matcher(strGroup);
                                while (matcher.find()) {
                                    String strGroup3 = matcher.group(1);
                                    if (strGroup3 == null) {
                                        throw AnonymousClass001.A0P("Required value was null.");
                                    }
                                    int iA033 = AbstractC44810L6p.A03(strGroup3, 1);
                                    int i11 = 0;
                                    boolean z5 = false;
                                    while (i11 <= iA033) {
                                        int i12 = iA033;
                                        if (!z5) {
                                            i12 = i11;
                                        }
                                        boolean zA1J3 = AbstractC93764aE.A1J(strGroup3, i12);
                                        if (z5) {
                                            if (zA1J3) {
                                                iA033--;
                                            }
                                        } else if (zA1J3) {
                                            i11++;
                                        } else {
                                            z5 = true;
                                        }
                                    }
                                    nqd.A0H = AbstractC93754aD.A0o(iA033, i11, strGroup3);
                                }
                            }
                            str5 = nqd.A0H;
                            if (str5 != null && str5.length() != 0) {
                                nqd.A0H = Html.fromHtml(str5).toString();
                            }
                            str6 = nqd.A0G;
                            if (str6 != null && str6.length() != 0) {
                                nqd.A0G = Html.fromHtml(str6).toString();
                            }
                            mapA0w.get("invite_link_type");
                            string = url.toString();
                            if (string != null && string.length() != 0 && (uri = Uri.parse(string)) != null) {
                                if (AnonymousClass001.A1Q(uri, "whatsapp")) {
                                    if (AnonymousClass001.A1Q(uri, "http") || AnonymousClass001.A1Q(uri, "https")) {
                                        if (!AbstractC44811L6q.A1U(uri, "chat.whatsapp.com")) {
                                            if (AbstractC44811L6q.A1U(uri, "whatsapp.com") && "chat".equals(uri.getLastPathSegment())) {
                                                uri.getQueryParameter("code");
                                                return strA0t;
                                            }
                                        }
                                        uri.getLastPathSegment();
                                        return strA0t;
                                    }
                                } else if (AbstractC44811L6q.A1U(uri, "chat")) {
                                }
                            }
                        }
                        if (A09(uri2, strArr3)) {
                            i9 = 2;
                        } else if (A09(uri2, C48077MtE.A05)) {
                            i9 = 3;
                        } else if (A09(uri2, C48077MtE.A09)) {
                            i9 = 1;
                        } else if (uri2 != null && (host = uri2.getHost()) != null) {
                            if ("m.youtube.com".equalsIgnoreCase(host) || AbstractC93724aA.A00(498).equalsIgnoreCase(host) || AbstractC93724aA.A00(219).equalsIgnoreCase(host)) {
                                queryParameter = uri2.getQueryParameter("v");
                            } else {
                                if (AbstractC93724aA.A00(218).equalsIgnoreCase(host)) {
                                    queryParameter = uri2.getLastPathSegment();
                                }
                                if (!A09(uri2, C48077MtE.A06)) {
                                }
                            }
                            if (queryParameter != null && queryParameter.length() != 0) {
                                i9 = 4;
                            }
                        } else if (!A09(uri2, C48077MtE.A06)) {
                            i9 = 6;
                        } else if (A09(uri2, C48077MtE.A07)) {
                            i9 = 7;
                        } else if (A09(uri2, C48077MtE.A08)) {
                            i9 = 8;
                        }
                        nqd.A06 = i9;
                        strA03 = A03(mapA0w, "og:video", "og:video:url", "og:video:secure_url");
                        mapA0w.get("og:video:type");
                        int i102 = nqd.A06;
                        if (strA03 != null) {
                            AbstractC18130li.A0V(strA03, "embed", false);
                        }
                        if (nqd.A0M) {
                            strA032 = A03(mapA0w, "og:video", "og:video:url", "og:video:secure_url");
                            if (strA032 == null) {
                            }
                            nqd.A07 = c48077MtE;
                        }
                        if (mapA0w.containsKey("og:audio")) {
                            strA17 = AbstractC93734aB.A17("music:preview_url:secure_url", mapA0w);
                            nqd.A09 = strA17;
                            if (strA17 == null) {
                            }
                        }
                        LinkedHashSet linkedHashSet3 = new LinkedHashSet(nqd.A0I);
                        nqd.A0I.clear();
                        itA0z = C18N.A0z(linkedHashSet3);
                        while (itA0z.hasNext()) {
                        }
                        if (nqd.A0I.isEmpty()) {
                        }
                        str4 = nqd.A0H;
                        if (str4 != null) {
                            matcher = A0Y.matcher(strGroup);
                            while (matcher.find()) {
                            }
                            str5 = nqd.A0H;
                            if (str5 != null) {
                                nqd.A0H = Html.fromHtml(str5).toString();
                            }
                            str6 = nqd.A0G;
                            if (str6 != null) {
                                nqd.A0G = Html.fromHtml(str6).toString();
                            }
                            mapA0w.get("invite_link_type");
                            string = url.toString();
                            if (string != null) {
                                if (AnonymousClass001.A1Q(uri, "whatsapp")) {
                                }
                            }
                        }
                    }
                }
            }
        }
        return strA0t;
    }

    public static final String A03(HashMap map, String... strArr) {
        for (String str : strArr) {
            String strA17 = AbstractC93734aB.A17(str, map);
            if (strA17 != null) {
                int iA01 = ECH.A01(strA17);
                int i = 0;
                boolean z = false;
                while (i <= iA01) {
                    int i2 = iA01;
                    if (!z) {
                        i2 = i;
                    }
                    boolean zA1K = AbstractC93764aE.A1K(strA17, i2);
                    if (z) {
                        if (!zA1K) {
                            break;
                        }
                        iA01--;
                    } else if (zA1K) {
                        i++;
                    } else {
                        z = true;
                    }
                }
                return AbstractC93754aD.A0o(iA01, i, strA17);
            }
        }
        return null;
    }

    public static final HttpURLConnection A04(String str, URL url) throws IOException {
        URL url2;
        HttpURLConnection httpURLConnection = null;
        try {
            url2 = new URL(new URI(url.toString()).toASCIIString());
        } catch (MalformedURLException | URISyntaxException unused) {
            url2 = null;
        }
        if (url2 != null) {
            URLConnection uRLConnectionOpenConnection = url2.openConnection();
            C24750yX.A0C(uRLConnectionOpenConnection);
            if (uRLConnectionOpenConnection instanceof HttpURLConnection) {
                httpURLConnection = (HttpURLConnection) uRLConnectionOpenConnection;
                httpURLConnection.setConnectTimeout(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
                httpURLConnection.setReadTimeout(HucClient.DEFAULT_CONNECT_TIMEOUT_MILLISECONDS);
                if (str != null) {
                    uRLConnectionOpenConnection.setRequestProperty("Accept-Language", str);
                }
                uRLConnectionOpenConnection.setRequestProperty("User-Agent", "WhatsApp/3.0.0.0 A");
            }
        }
        return httpURLConnection;
    }

    public static final HashMap A05(String str) {
        HashMap mapA0w = AnonymousClass001.A0w();
        Pattern pattern = A0W;
        C24750yX.A0F(str);
        Matcher matcher = pattern.matcher(str);
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            String strGroup2 = matcher.group(2);
            if (strGroup2 == null && (strGroup2 = matcher.group(3)) == null) {
                strGroup2 = matcher.group(4);
            }
            if (strGroup != null) {
                strGroup = C24750yX.A04(strGroup);
            }
            mapA0w.put(strGroup, strGroup2);
        }
        return mapA0w;
    }

    public static final void A06(NQD nqd) {
        nqd.A0H = null;
        nqd.A0C = null;
        nqd.A0B = null;
        nqd.A0G = null;
        nqd.A0A = null;
        nqd.A0I.clear();
        nqd.A0M = false;
    }

    private final void A07(String str, String str2, String... strArr) {
        String strA05 = C24750yX.A05(str, 0, str.length() - str2.length());
        for (String str3 : strArr) {
            this.A0I.add(AbstractC10760Rg.A0Z(strA05, str3));
        }
    }

    public static final void A08(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null) {
            return;
        }
        try {
            try {
                C0F9.A00(httpURLConnection, 1951228165).close();
            } catch (Throwable th) {
                th.getMessage();
            }
        } catch (IOException unused) {
        }
        httpURLConnection.disconnect();
    }

    public static final boolean A09(Uri uri, String[] strArr) {
        String host;
        if (uri == null || (host = uri.getHost()) == null) {
            return false;
        }
        for (String str : strArr) {
            if (host.equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public static final byte[] A0A(Bitmap bitmap, Rect rect, int i, int i2, int i3) {
        Bitmap.Config config = bitmap.getConfig();
        if (config == null) {
            config = Bitmap.Config.ARGB_8888;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, config);
        C24750yX.A0C(bitmapCreateBitmap);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        canvas.drawColor(-1);
        canvas.drawBitmap(bitmap, rect, new Rect(0, 0, i, i2), paint);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.JPEG, i3, byteArrayOutputStream);
        bitmapCreateBitmap.recycle();
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        C24750yX.A0C(byteArray);
        return byteArray;
    }

    public static final byte[] A0B(NQD nqd, byte[] bArr, int i, int i2, int i3, int i4, boolean z) {
        int i5;
        int i6;
        byte[] bArrA0A;
        C24750yX.A0G(bArr, 0);
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        int length = bArr.length;
        BitmapFactory.decodeByteArray(bArr, 0, length, options);
        int i7 = options.outWidth;
        nqd.A01 = i7;
        int i8 = options.outHeight;
        nqd.A00 = i8;
        if (i7 < i || i8 < i2) {
            return null;
        }
        options.inDither = true;
        options.inScaled = false;
        options.inPreferQualityOverSpeed = true;
        boolean z2 = !z;
        Bitmap bitmapDecodeByteArray = null;
        if (i3 < 2 || i4 < 2 || (z2 && i3 != i4)) {
            i5 = Integer.MAX_VALUE;
            i6 = Integer.MAX_VALUE;
            z2 = false;
        } else {
            i5 = i3;
            i6 = i4;
        }
        if (!options.inJustDecodeBounds) {
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeByteArray(bArr, 0, length, options);
        }
        int iMax = options.outWidth;
        int i9 = options.outHeight;
        if (iMax <= 0 || i9 <= 0) {
            C18960nH.A0E("BitmapUtils", "bitmaputils/decode bad image");
        } else {
            int i10 = options.inSampleSize;
            if (z2) {
                iMax = (int) Math.max(iMax, i9);
                i9 = iMax;
            }
            int iMax2 = (int) Math.max(i10, 1.0d);
            int i11 = ((iMax - 1) / iMax2) + 1;
            int i12 = ((i9 - 1) / iMax2) + 1;
            while (((i11 - 1) / 2) + 1 >= i5 && ((i12 - 1) / 2) + 1 >= i6) {
                i11 = ((i11 - 1) / 2) + 1;
                i12 = ((i12 - 1) / 2) + 1;
                iMax2 *= 2;
            }
            options.inSampleSize = iMax2;
            options.inJustDecodeBounds = false;
            options.inPurgeable = true;
            options.inInputShareable = true;
            bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, length, options);
        }
        C$StoreFenceHelper.DUMMY_VOLATILE = 0;
        if (bitmapDecodeByteArray == null) {
            return null;
        }
        if (z) {
            Rect rect = new Rect(0, 0, bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
            nqd.A03 = i3;
            nqd.A02 = i4;
            bArrA0A = A0A(bitmapDecodeByteArray, rect, i3, i4, 50);
        } else {
            int iMin = (int) Math.min(140.0d, Math.min(bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight()));
            int iMin2 = (int) Math.min(bitmapDecodeByteArray.getWidth(), bitmapDecodeByteArray.getHeight());
            Rect rect2 = new Rect((bitmapDecodeByteArray.getWidth() - iMin2) / 2, (bitmapDecodeByteArray.getHeight() - iMin2) / 2, (bitmapDecodeByteArray.getWidth() + iMin2) / 2, (bitmapDecodeByteArray.getHeight() + iMin2) / 2);
            nqd.A05 = iMin;
            nqd.A04 = iMin;
            bArrA0A = A0A(bitmapDecodeByteArray, rect2, iMin, iMin, 80);
        }
        bitmapDecodeByteArray.recycle();
        return bArrA0A;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x000c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean A0C() {
        boolean z;
        boolean z2;
        boolean z3;
        String str = this.A0H;
        if (str != null) {
            z = str.length() == 0;
        }
        String str2 = this.A0G;
        if (str2 != null) {
            z2 = str2.length() == 0;
        }
        MS3 ms3 = this.A08;
        if (ms3 != null) {
            String str3 = ms3.A01;
            z3 = "image/gif".equals(str3) || "video/mp4".equals(str3);
        }
        return (z && z2 && !z3) ? false : true;
    }
}
